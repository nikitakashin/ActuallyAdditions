/*
 * This file ("SpecialRenderInit.java") is part of the Actually Additions mod for Minecraft.
 * It is created and owned by Ellpeck and distributed
 * under the Actually Additions License to be found at
 * http://ellpeck.de/actaddlicense
 * View the source code at https://github.com/Ellpeck/ActuallyAdditions
 *
 * © 2015-2017 Ellpeck
 */

package de.ellpeck.actuallyadditions.mod.misc.special;

import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;

import java.util.concurrent.ConcurrentHashMap;
import de.ellpeck.actuallyadditions.mod.ActuallyAdditions;
import de.ellpeck.actuallyadditions.mod.blocks.render.MachineRenderState;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.entity.Avatar;
import net.neoforged.neoforge.client.renderstate.AvatarRenderStateModifier;
import net.neoforged.neoforge.client.renderstate.RegisterRenderStateModifiersEvent;
import java.util.Locale;
import java.util.Properties;

public class SpecialRenderInit {

    public static final ConcurrentHashMap<String, RenderSpecial> SPECIAL_LIST = new ConcurrentHashMap<>();

    public SpecialRenderInit() {
        new ThreadSpecialFetcher();
    }

    public static void parse(Properties properties) {
        for (String key : properties.stringPropertyNames()) {
            Identifier id = Identifier.tryParse(properties.getProperty(key));
            if (id != null) {
                SPECIAL_LIST.put(key.toLowerCase(Locale.ROOT), new RenderSpecial(id));
            }
        }
    }

    private static final ContextKey<MachineRenderState> SPECIAL = new ContextKey<>(ActuallyAdditions.modLoc("player_special"));

    public static void registerModifiers(RegisterRenderStateModifiersEvent event) {
        event.registerAvatarEntityModifier(new AvatarRenderStateModifier() {
            @Override public <T extends Avatar & ClientAvatarEntity> void accept(T avatar, AvatarRenderState state) {
                if (!state.isInvisible && state.showCape && !state.isFallFlying) {
                    RenderSpecial special = SPECIAL_LIST.get(avatar.getName().getString().toLowerCase(Locale.ROOT));
                    if (special != null) state.setRenderData(SPECIAL, special.extract(state));
                }
            }
        });
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onPlayerRender(RenderPlayerEvent.Pre<?> event) {
        MachineRenderState state = event.getRenderState().getRenderData(SPECIAL);
        if (state != null) state.submit(event.getPoseStack(), event.getSubmitNodeCollector());
    }
}
