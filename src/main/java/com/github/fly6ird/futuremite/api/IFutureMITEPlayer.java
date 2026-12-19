package com.github.fly6ird.futuremite.api;


import com.github.fly6ird.futuremite.gui.grindstone.GrindStoneSlots;
import com.github.fly6ird.futuremite.tileentities.TileEntitySmithingTable;
import com.github.fly6ird.futuremite.tileentities.TileEntityShulkerBox;

public interface IFutureMITEPlayer {
    void futureMITE$displayGUIGrindstone(int paramInt1, int paramInt2, int paramInt3, GrindStoneSlots paramBarrelSlots);

    void futureMITE$displayGUISmithing(TileEntitySmithingTable tileEntity);

    void futureMITE$displayGUIShulkerBox(TileEntityShulkerBox tileEntity);
}
