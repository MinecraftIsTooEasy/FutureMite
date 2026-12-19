package com.github.fly6ird.futuremite;

import com.github.fly6ird.futuremite.ancientcity.AncientCityEvents;
import com.github.fly6ird.futuremite.ancientcity.compat.ohmycommands.OhMyCommandsStructureAdapter;
import com.github.fly6ird.futuremite.ancientcity.world.AncientCityStructure;
import com.github.fly6ird.futuremite.blocks.SculkCatalystBlock;
import com.github.fly6ird.futuremite.blocks.PlantCapabilities;
import com.github.fly6ird.futuremite.events.FutureMITEEventRIC;
import com.github.fly6ird.futuremite.network.FutureMITENetWork;
import com.github.fly6ird.futuremite.tileentities.TileEntitySculkCatalyst;
import com.github.fly6ird.futuremite.tileentities.TileEntitySculkSensor;
import com.github.fly6ird.futuremite.tileentities.TileEntitySculkShrieker;
import moddedmite.rustedironcore.api.RicRegistry;
import moddedmite.rustedironcore.api.event.Handlers;
import moddedmite.rustedironcore.api.event.listener.IEntityEventListener;
import moddedmite.rustedironcore.api.world.Dimension;
import net.minecraft.DamageSource;
import net.minecraft.EntityLivingBase;
import net.minecraft.ResourceLocation;

import net.fabricmc.api.ModInitializer;

import net.xiaoyu233.fml.ModResourceManager;
import net.xiaoyu233.fml.FishModLoader;
import net.xiaoyu233.fml.reload.event.MITEEvents;

public class FutureMITEStart implements ModInitializer {
    public static final String NameSpaceCompact = "FutureMITE";
    public static final String MOD_ID = "futuremite";

    @Override
    public void onInitialize() {   //相当于main函数，万物起源
        FutureMITEEventRIC.register();
        Handlers.PropertiesRegistry.register(PlantCapabilities::register);
        FutureMITENetWork.init();
        ModResourceManager.addResourcePackDomain(MOD_ID);
        ModResourceManager.addResourcePackDomain("minecraft");

        MITEEvents.MITE_EVENT_BUS.register(new AncientCityEvents());
        RicRegistry.getInstance().registerTileEntity(
                TileEntitySculkShrieker.class, new ResourceLocation(MOD_ID, "sculk_shrieker"));
        RicRegistry.getInstance().registerTileEntity(
                TileEntitySculkCatalyst.class, new ResourceLocation(MOD_ID, "sculk_catalyst"));
        RicRegistry.getInstance().registerTileEntity(
                TileEntitySculkSensor.class, new ResourceLocation(MOD_ID, "sculk_sensor"));
        Handlers.EntityEvent.register(new IEntityEventListener() {
            @Override
            public void onDeath(EntityLivingBase entity, DamageSource damageSource) {
                SculkCatalystBlock.handleEntityDeath(entity, damageSource);
            }
        });

        AncientCityStructure ancientCityStructure = new AncientCityStructure();
        Handlers.StructureNBT.register(event -> {
            event.registerStructureStart(AncientCityStructure.Start.class, AncientCityStructure.STRUCTURE_ID);
            event.registerStructureComponent(
                    AncientCityStructure.TemplatePiece.class, AncientCityStructure.TEMPLATE_PIECE_ID);
            event.registerStructureComponent(
                    AncientCityStructure.FeaturePiece.class, AncientCityStructure.FEATURE_PIECE_ID);
        });
        Handlers.MapGen.register(event ->
                event.registerStructure(Dimension.UNDERWORLD, ancientCityStructure));
        if (FishModLoader.hasMod("ohmycommands")) {
            OhMyCommandsStructureAdapter.register(ancientCityStructure);
        }
        //GameRegistry.registerWorldGenerator(new FutureMITEWorldGenerator(), 0);

        MITEEvents.MITE_EVENT_BUS.register(new EventListener());//注册一个事件监听类
    }
}
