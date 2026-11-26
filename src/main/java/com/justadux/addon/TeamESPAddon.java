package com.justadux.addon;

import com.justadux.addon.modules.TeamESPModule;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;

public class TeamESPAddon extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        LOG.info("Initializing MeteorTeamESP");

        Modules.get().add(new TeamESPModule());
    }

    @Override
    public String getPackage() {
        return "com.justadux.addon";
    }
}
