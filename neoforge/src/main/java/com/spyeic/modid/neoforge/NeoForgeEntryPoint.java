package com.spyeic.modid.neoforge;

import com.spyeic.modid.ModId;
import net.neoforged.fml.common.Mod;

@Mod(ModId.MOD_ID)
public class NeoForgeEntryPoint {
    public NeoForgeEntryPoint() {
        ModId.init();
    }
}
