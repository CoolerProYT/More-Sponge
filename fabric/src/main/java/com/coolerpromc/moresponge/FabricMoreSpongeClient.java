package com.coolerpromc.moresponge;

import com.coolerpromc.moresponge.entity.MSEntities;
import com.coolerpromc.moresponge.entity.renderer.SpongeTraderRenderer;
import com.coolerpromc.moresponge.screen.MSMenus;
import com.coolerpromc.moresponge.screen.custom.FreezerScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.recipe.v1.sync.ClientRecipeSynchronizedEvent;
import net.fabricmc.fabric.api.recipe.v1.sync.SynchronizedRecipes;
import net.fabricmc.fabric.impl.recipe.sync.SynchronizedRecipesImpl;
import net.minecraft.client.Minecraft;
import com.coolerpromc.moresponge.screen.custom.FreezerMenu;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeMap;

public class FabricMoreSpongeClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MoreSpongeClient.init();
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(MSMenus.FREEZER.get()),
                (MenuScreens.ScreenConstructor<FreezerMenu, FreezerScreen>) FreezerScreen::new);
        ClientRecipeSynchronizedEvent.EVENT.register(this::onRecipesReceived);

        registerEntityRenderer(MSEntities.WATER_SPONGE_TRADER.get(), SpongeTraderRenderer.provider());
        registerEntityRenderer(MSEntities.LAVA_SPONGE_TRADER.get(), SpongeTraderRenderer.provider());
        registerEntityRenderer(MSEntities.FIRE_SPONGE_TRADER.get(), SpongeTraderRenderer.provider());
        registerEntityRenderer(MSEntities.SNOW_SPONGE_TRADER.get(), SpongeTraderRenderer.provider());
    }

    private static <T extends net.minecraft.world.entity.Entity> void registerEntityRenderer(EntityType<T> type, EntityRendererProvider<T> provider) {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(type), provider);
    }

    private void onRecipesReceived(Minecraft minecraft, SynchronizedRecipes synchronizedRecipes) {
        SynchronizedRecipesImpl impl = (SynchronizedRecipesImpl) synchronizedRecipes;
        MoreSpongeClient.syncedRecipes = new RecipeMap(impl.byType(), impl.byKey());
    }
}
