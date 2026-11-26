package com.justadux.addon.modules

import meteordevelopment.meteorclient.events.entity.player.AttackEntityEvent
import meteordevelopment.meteorclient.events.render.Render3DEvent
import meteordevelopment.meteorclient.renderer.ShapeMode
import meteordevelopment.meteorclient.settings.ColorSetting
import meteordevelopment.meteorclient.settings.StringListSetting
import meteordevelopment.meteorclient.systems.modules.Categories
import meteordevelopment.meteorclient.systems.modules.Module
import meteordevelopment.meteorclient.utils.render.color.SettingColor
import meteordevelopment.orbit.EventHandler
import net.minecraft.util.Mth
import net.minecraft.world.entity.player.Player

class TeamESPModule : Module(Categories.Render, "team-esp", "Highlights teammates through walls and prevents friendly fire.") {
    private val sgGeneral = settings.defaultGroup

    private val teammates = sgGeneral.add(
        StringListSetting.Builder()
            .name("teammates")
            .description("List of teammate usernames.")
            .defaultValue()
            .build()
    )

    private val boxColor = sgGeneral.add(
        ColorSetting.Builder()
            .name("box-color")
            .description("The color of the ESP box.")
            .defaultValue(SettingColor(0, 255, 0, 100))
            .build()
    )

    @EventHandler
    private fun onRender(event: Render3DEvent) {
        val level = mc.level ?: return

        for (player in level.players()) {
            // Skip ourselves and players not in the teammates list
            if (player == mc.player) continue
            if (!isTeammate(player)) continue

            // Interpolate player position between ticks for smooth rendering
            val x = Mth.lerp(event.tickDelta.toDouble(), player.xOld, player.x) - player.x
            val y = Mth.lerp(event.tickDelta.toDouble(), player.yOld, player.y) - player.y
            val z = Mth.lerp(event.tickDelta.toDouble(), player.zOld, player.z) - player.z

            val box = player.boundingBox
            val color = boxColor.get()

            // Render the 3D bounding box around the teammate
            event.renderer.box(
                x + box.minX, y + box.minY, z + box.minZ,
                x + box.maxX, y + box.maxY, z + box.maxZ,
                color, color, ShapeMode.Both, 0
            )
        }
    }

    @EventHandler
    private fun onAttack(event: AttackEntityEvent) {
        val target = event.entity
        if (target !is Player) return

        // Cancel outgoing attacks against teammates
        if (isTeammate(target)) {
            event.cancel()
        }
    }

    /**
     * Checks if the given player's username matches any entry in the teammates list (case-insensitive).
     */
    private fun isTeammate(player: Player): Boolean {
        return teammates.get().any { it.equals(player.name.string, ignoreCase = true) }
    }
}
