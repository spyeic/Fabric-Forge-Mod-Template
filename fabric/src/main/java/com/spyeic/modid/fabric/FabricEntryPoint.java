package com.spyeic.modid.fabric;

import com.spyeic.modid.ModId;
import net.fabricmc.api.ModInitializer;

public class FabricEntryPoint implements ModInitializer {
    @Override
    public void onInitialize() {
        ModId.init();
    }
}
