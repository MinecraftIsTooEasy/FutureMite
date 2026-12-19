package com.github.fly6ird.futuremite.world.gen;

import net.minecraft.World;

import java.util.ArrayList;
import java.util.List;

final class BeeNestTreeCapture {
    final World world;
    final List<int[]> logs = new ArrayList<>();
    final List<int[]> leaves = new ArrayList<>();

    BeeNestTreeCapture(World world) {
        this.world = world;
    }
}
