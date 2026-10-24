package com.github.fly6ird.futuremite.ancientcity;

import com.google.common.eventbus.Subscribe;
import com.github.fly6ird.futuremite.FutureMITEStart;
import com.github.fly6ird.futuremite.ancientcity.entity.EntityWarden;
import net.xiaoyu233.fml.reload.event.EntityRegisterEvent;
import net.xiaoyu233.fml.reload.event.ItemRegistryEvent;
import net.xiaoyu233.fml.reload.event.SoundsRegisterEvent;
import net.xiaoyu233.fml.reload.utils.IdUtil;

/** FishModLoader event bridge for the legacy registries. */
public final class AncientCityEvents {

    @Subscribe
    public void onItemRegister(ItemRegistryEvent event) {
        AncientCityItems.register(event);
    }

    @Subscribe
    public void onEntityRegister(EntityRegisterEvent event) {
        event.register(EntityWarden.class, FutureMITEStart.MOD_ID, "Warden", IdUtil.getNextEntityID(), 0, 0);
    }

    @Subscribe
    public void onSoundRegister(SoundsRegisterEvent event) {
        AncientCitySounds.register(event);
    }
}
