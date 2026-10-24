package com.github.fly6ird.futuremite.blocks;

import net.minecraft.BlockPressurePlate;
import net.minecraft.EnumMobType;
import net.minecraft.Material;

public class BlockConfigurablePressurePlate extends BlockPressurePlate {
    public BlockConfigurablePressurePlate(int id, String textureName, Material material, EnumMobType triggerMobType) {
        super(id, textureName, material, triggerMobType);
    }
}
