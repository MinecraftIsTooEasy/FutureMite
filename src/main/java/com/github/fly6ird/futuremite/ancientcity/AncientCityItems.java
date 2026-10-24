package com.github.fly6ird.futuremite.ancientcity;

import com.github.fly6ird.futuremite.ancientcity.item.AncientCityItem;
import com.github.fly6ird.futuremite.ancientcity.item.OthersideRecordItem;
import net.minecraft.Item;
import net.xiaoyu233.fml.reload.event.ItemRegistryEvent;
import net.xiaoyu233.fml.reload.utils.IdUtil;
import com.github.fly6ird.futuremite.FutureMITEStart;

/** Items introduced by the Ancient City loot table. */
public final class AncientCityItems {

    public static Item ECHO_SHARD;
    public static Item DISC_FRAGMENT_5;
    public static Item MUSIC_DISC_OTHERSIDE;

    public static void register(ItemRegistryEvent event) {
        ECHO_SHARD = register(event, "echo_shard", new AncientCityItem(IdUtil.getNextItemID()));
        DISC_FRAGMENT_5 = register(event, "disc_fragment_5", new AncientCityItem(IdUtil.getNextItemID()));
        MUSIC_DISC_OTHERSIDE = register(event, "music_disc_otherside", new OthersideRecordItem(IdUtil.getNextItemID()));
    }

    private static Item register(ItemRegistryEvent event, String name, Item item) {
        event.register("FutureMITE", FutureMITEStart.MOD_ID + ":" + name, name, item);
        return item;
    }
}
