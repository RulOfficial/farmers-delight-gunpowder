package rul.farmersdelightgunpowder;

import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialRecipeSerializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModRecipes {
    private static RecipeSerializer<GunpowderRecipe> gunpowderSerializer;

    private ModRecipes() {
    }

    public static void register() {
        gunpowderSerializer = Registry.register(
                Registries.RECIPE_SERIALIZER,
                Identifier.of(FarmersDelightGunpowder.MOD_ID, "gunpowder"),
                new SpecialRecipeSerializer<>(GunpowderRecipe::new)
        );
    }

    static RecipeSerializer<GunpowderRecipe> gunpowderSerializer() {
        return gunpowderSerializer;
    }
}
