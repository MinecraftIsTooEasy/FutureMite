package com.github.fly6ird.futuremite.ancientcity;

import com.github.fly6ird.futuremite.FutureMITEStart;
import moddedmite.rustedironcore.api.sound.BlockSoundSet;
import net.minecraft.ResourceLocation;
import net.xiaoyu233.fml.reload.event.SoundsRegisterEvent;

/** Original Deep Dark sound events registered through FishModLoader. */
public final class AncientCitySounds {
    private static final ResourceLocation DEEPSLATE_BREAK = sound("block.deepslate.break");
    private static final ResourceLocation DEEPSLATE_PLACE = sound("block.deepslate.place");
    private static final ResourceLocation DEEPSLATE_STEP = sound("block.deepslate.step");
    private static final ResourceLocation DEEPSLATE_BRICKS_PLACE = sound("block.deepslate_bricks.place");
    private static final ResourceLocation DEEPSLATE_BRICKS_STEP = sound("block.deepslate_bricks.step");

    public static final BlockSoundSet DEEPSLATE_BLOCK_SOUNDS = new BlockSoundSet(
            1.0F, 1.0F,
            DEEPSLATE_BREAK, DEEPSLATE_STEP, DEEPSLATE_PLACE, DEEPSLATE_STEP, DEEPSLATE_STEP);
    public static final BlockSoundSet DEEPSLATE_BRICK_BLOCK_SOUNDS = new BlockSoundSet(
            1.0F, 1.0F,
            DEEPSLATE_BRICKS_PLACE, DEEPSLATE_BRICKS_STEP, DEEPSLATE_BRICKS_PLACE,
            DEEPSLATE_BRICKS_STEP, DEEPSLATE_BRICKS_STEP);
    public static final BlockSoundSet DEEPSLATE_TILE_BLOCK_SOUNDS = new BlockSoundSet(
            1.0F, 1.0F,
            DEEPSLATE_BRICKS_PLACE, DEEPSLATE_BRICKS_STEP, DEEPSLATE_BRICKS_PLACE,
            DEEPSLATE_BRICKS_STEP, DEEPSLATE_BRICKS_STEP);

    public static final ResourceLocation CANDLE_AMBIENT = sound("block.candle.ambient");
    public static final ResourceLocation CANDLE_EXTINGUISH = sound("block.candle.extinguish");
    public static final ResourceLocation CANDLE_PLACE = sound("block.candle.place");
    public static final ResourceLocation OTHERSIDE = sound("otherside");
    public static final ResourceLocation SCULK_SENSOR_CLICKING = sound("block.sculk_sensor.clicking");
    public static final ResourceLocation SCULK_SENSOR_CLICKING_STOP = sound("block.sculk_sensor.clicking_stop");
    public static final ResourceLocation SCULK_CATALYST_BLOOM = sound("block.sculk_catalyst.bloom");
    public static final ResourceLocation SCULK_SHRIEKER_SHRIEK = sound("block.sculk_shrieker.shriek");
    public static final ResourceLocation WARDEN_AGITATED = sound("entity.warden.agitated");
    public static final ResourceLocation WARDEN_AMBIENT = sound("entity.warden.ambient");
    public static final ResourceLocation WARDEN_ANGRY = sound("entity.warden.angry");
    public static final ResourceLocation WARDEN_ATTACK_IMPACT = sound("entity.warden.attack_impact");
    public static final ResourceLocation WARDEN_DEATH = sound("entity.warden.death");
    public static final ResourceLocation WARDEN_DIG = sound("entity.warden.dig");
    public static final ResourceLocation WARDEN_EMERGE = sound("entity.warden.emerge");
    public static final ResourceLocation WARDEN_HEARTBEAT = sound("entity.warden.heartbeat");
    public static final ResourceLocation WARDEN_HURT = sound("entity.warden.hurt");
    public static final ResourceLocation WARDEN_LISTENING = sound("entity.warden.listening");
    public static final ResourceLocation WARDEN_LISTENING_ANGRY = sound("entity.warden.listening_angry");
    public static final ResourceLocation WARDEN_NEARBY_CLOSE = sound("entity.warden.nearby_close");
    public static final ResourceLocation WARDEN_NEARBY_CLOSER = sound("entity.warden.nearby_closer");
    public static final ResourceLocation WARDEN_NEARBY_CLOSEST = sound("entity.warden.nearby_closest");
    public static final ResourceLocation WARDEN_ROAR = sound("entity.warden.roar");
    public static final ResourceLocation WARDEN_SNIFF = sound("entity.warden.sniff");
    public static final ResourceLocation WARDEN_SONIC_BOOM = sound("entity.warden.sonic_boom");
    public static final ResourceLocation WARDEN_SONIC_CHARGE = sound("entity.warden.sonic_charge");
    public static final ResourceLocation WARDEN_STEP = sound("entity.warden.step");
    public static final ResourceLocation WARDEN_TENDRIL_CLICKS = sound("entity.warden.tendril_clicks");

    public static void register(SoundsRegisterEvent event) {
        event.registerSound(DEEPSLATE_BREAK, 4);
        event.registerSound(DEEPSLATE_PLACE, 6);
        event.registerSound(DEEPSLATE_STEP, 6);
        event.registerSound(DEEPSLATE_BRICKS_PLACE, 6);
        event.registerSound(DEEPSLATE_BRICKS_STEP, 5);
        event.registerSound(CANDLE_AMBIENT, 9);
        event.registerSound(CANDLE_EXTINGUISH, 3);
        event.registerSound(CANDLE_PLACE, 5);
        event.registerStreaming(OTHERSIDE);
        event.registerSound(SCULK_SENSOR_CLICKING, 6);
        event.registerSound(SCULK_SENSOR_CLICKING_STOP, 5);
        event.registerSound(SCULK_CATALYST_BLOOM, 13);
        event.registerSound(SCULK_SHRIEKER_SHRIEK, 5);
        event.registerSound(WARDEN_AGITATED, 6);
        event.registerSound(WARDEN_AMBIENT, 12);
        event.registerSound(WARDEN_ANGRY, 6);
        event.registerSound(WARDEN_ATTACK_IMPACT, 2);
        event.registerSound(WARDEN_DEATH, 2);
        event.registerSound(WARDEN_DIG);
        event.registerSound(WARDEN_EMERGE);
        event.registerSound(WARDEN_HEARTBEAT, 4);
        event.registerSound(WARDEN_HURT, 4);
        event.registerSound(WARDEN_LISTENING, 5);
        event.registerSound(WARDEN_LISTENING_ANGRY, 5);
        event.registerSound(WARDEN_NEARBY_CLOSE, 4);
        event.registerSound(WARDEN_NEARBY_CLOSER, 3);
        event.registerSound(WARDEN_NEARBY_CLOSEST, 3);
        event.registerSound(WARDEN_ROAR, 5);
        event.registerSound(WARDEN_SNIFF, 4);
        event.registerSound(WARDEN_SONIC_BOOM, 4);
        event.registerSound(WARDEN_SONIC_CHARGE, 4);
        event.registerSound(WARDEN_STEP, 4);
        event.registerSound(WARDEN_TENDRIL_CLICKS, 6);
    }

    private static ResourceLocation sound(String path) {
        return new ResourceLocation(FutureMITEStart.MOD_ID, path);
    }
}
