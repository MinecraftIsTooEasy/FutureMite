package com.github.fly6ird.futuremite.ancientcity.compat.ohmycommands;

import com.github.fly6ird.futuremite.ancientcity.world.AncientCityStructure;
import moddedmite.ohmycommands.structure.Structure;
import moddedmite.ohmycommands.structure.Structures;
import moddedmite.rustedironcore.api.world.Dimension;
import net.minecraft.ChunkPosition;
import net.minecraft.World;

/** Optional Oh My Commands adapter for the Ancient City structure. */
public final class OhMyCommandsStructureAdapter extends Structure {

    private final AncientCityStructure structure;

    private OhMyCommandsStructureAdapter(AncientCityStructure structure) {
        super("ancientCity");
        this.structure = structure;
    }

    public static void register(AncientCityStructure structure) {
        Structures.register(new OhMyCommandsStructureAdapter(structure));
    }

    @Override
    public ChunkPosition locateAt(World world, int x, int y, int z) {
        return Dimension.UNDERWORLD.isOf(world) ? this.structure.locateAt(world, x, y, z) : null;
    }

    @Override
    public int getRadiusFeedback() {
        return this.structure.getLocateRadius();
    }
}
