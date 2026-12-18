package com.synergy.justtieredgens;

import com.synergy.justtieredgens.init.builders.fluid_gen.blazegold.BlazeGoldFluidGenScreen;
import com.synergy.justtieredgens.init.builders.fluid_gen.celestigem.CelestigemFluidGenScreen;
import com.synergy.justtieredgens.init.builders.fluid_gen.eclipse_alloy.EclipseAlloyFluidGenScreen;
import com.synergy.justtieredgens.init.builders.pocket_generators.blazegold.BlazeGoldPocketGenScreen;
import com.synergy.justtieredgens.init.builders.pocket_generators.celestigem.CelestigemPocketGenScreen;
import com.synergy.justtieredgens.init.builders.pocket_generators.eclipse_alloy.EclipseAlloyPocketGenScreen;
import com.synergy.justtieredgens.init.builders.solid_gen.blazegold.BlazeGoldCoalGenScreen;
import com.synergy.justtieredgens.init.builders.solid_gen.celestigem.CelestigemCoalGenScreen;
import com.synergy.justtieredgens.init.builders.solid_gen.eclipse_alloy.EclipseAlloyCoalGenScreen;
import com.synergy.justtieredgens.init.types.zContainers;

import net.minecraft.world.item.crafting.RecipeMap;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RecipesReceivedEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Main.MODULE_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = Main.MODULE_ID, value = Dist.CLIENT)
public class Client {

    public Client(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    public static void render(EntityRenderersEvent.RegisterRenderers event) {

    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event) {
        event.register(zContainers.BLAZEGOLD_COAL.get(), BlazeGoldCoalGenScreen::new);
        event.register(zContainers.CELESTIGEM_COAL.get(), CelestigemCoalGenScreen::new);
        event.register(zContainers.ECLIPSE_ALLOY_COAL.get(), EclipseAlloyCoalGenScreen::new);

        event.register(zContainers.BLAZEGOLD_FLUID.get(), BlazeGoldFluidGenScreen::new);
        event.register(zContainers.CELESTIGEM_FLUID.get(), CelestigemFluidGenScreen::new);
        event.register(zContainers.ECLIPSE_ALLOY_FLUID.get(), EclipseAlloyFluidGenScreen::new);
       
        event.register(zContainers.BLAZEGOLD_POCKET_GEN.get(), BlazeGoldPocketGenScreen::new);
        event.register(zContainers.CELESTIGEM_POCKET_GEN.get(), CelestigemPocketGenScreen::new);
        event.register(zContainers.ECLIPSE_ALLOY_POCKET_GEN.get(), EclipseAlloyPocketGenScreen::new);
    }

     // Recipe collector client-side

    private static RecipeMap recipeCollector = RecipeMap.EMPTY;

    @SubscribeEvent
    public static void onRecipesSynced(RecipesReceivedEvent event) {
        if (ModList.get().isLoaded("jei"))
            recipeCollector = event.getRecipeMap();
    }

    @SubscribeEvent
    public static void onClientLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        recipeCollector = RecipeMap.EMPTY;
    }

    public static RecipeMap getRecipeCollector() {
        return recipeCollector;
    }

}
