package com.coolerpromc.moresponge;

import com.coolerpromc.moresponge.entity.renderer.SpongeTraderRenderer;
import com.coolerpromc.moresponge.screen.custom.FreezerScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import com.coolerpromc.moresponge.screen.custom.FreezerMenu;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = Constants.MODID, dist = Dist.CLIENT)
public class NeoForgeMoreSpongeClient {
    public NeoForgeMoreSpongeClient(IEventBus eventBus) {
        MoreSpongeClient.init();

        eventBus.addListener(this::onRegister);
        NeoForge.EVENT_BUS.addListener(this::onRecipesReceived);
    }

    public void onRecipesReceived(RecipesReceivedEvent event) {
        MoreSpongeClient.syncedRecipes = event.getRecipeMap();
    }

    public void onRegister(RegisterEvent event) {
        event.register(ClientRegistries.MENU_SCREEN, helper -> helper.register(Constants.id("freezer"),
                (MenuScreens.ScreenConstructor<FreezerMenu, FreezerScreen>) FreezerScreen::new));

        event.register(ClientRegistries.ENTITY_RENDERER, helper -> {
            for (String id : new String[]{"water_sponge_trader", "lava_sponge_trader", "fire_sponge_trader", "snow_sponge_trader"}) {
                helper.register(Constants.id(id), SpongeTraderRenderer.provider());
            }
        });
    }
}
