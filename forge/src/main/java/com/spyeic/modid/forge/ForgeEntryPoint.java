package com.spyeic.modid.forge;

import com.spyeic.modid.ModId;
import net.minecraftforge.fml.common.Mod;

@Mod(ModId.MOD_ID)
public class ForgeEntryPoint {
    public ForgeEntryPoint() {
        ModId.init();
    }
}
