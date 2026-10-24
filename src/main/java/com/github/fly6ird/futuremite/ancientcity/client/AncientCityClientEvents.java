package com.github.fly6ird.futuremite.ancientcity.client;

import com.google.common.eventbus.Subscribe;
import com.github.fly6ird.futuremite.ancientcity.entity.EntityWarden;
import net.xiaoyu233.fml.reload.event.EntityRendererRegistryEvent;

/** Client-only renderer registration kept out of the common entrypoint. */
public final class AncientCityClientEvents {

    @Subscribe
    public void onEntityRendererRegister(EntityRendererRegistryEvent event) {
        event.register(EntityWarden.class, new RenderWardenCompat());
    }
}
