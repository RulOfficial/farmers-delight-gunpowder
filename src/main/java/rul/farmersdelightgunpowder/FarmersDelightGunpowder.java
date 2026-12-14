package rul.farmersdelightgunpowder;

import net.fabricmc.api.ModInitializer;

public class FarmersDelightGunpowder implements ModInitializer {
    public static final String MOD_ID = "farmersdelightgunpowder";

    @Override
    public void onInitialize() {
        ModItems.registerModItems();
        ModRecipes.register();
    }
}
