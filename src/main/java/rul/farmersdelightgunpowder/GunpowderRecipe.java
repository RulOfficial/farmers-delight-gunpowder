package rul.farmersdelightgunpowder;

import java.util.List;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SpecialCraftingRecipe;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

public class GunpowderRecipe extends SpecialCraftingRecipe {
    private static final List<Ingredient> INGREDIENTS = List.of(
            Ingredient.ofItems(ModItems.SALTPETER),
            Ingredient.ofItems(ModItems.SALTPETER),
            Ingredient.ofItems(Items.REDSTONE),
            Ingredient.ofItems(Items.SUGAR),
            Ingredient.fromTag(ItemTags.COALS),
            Ingredient.ofItems(Items.WATER_BUCKET)
    );

    public GunpowderRecipe(CraftingRecipeCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingRecipeInput input, World world) {
        return input.getStackCount() == INGREDIENTS.size()
                && input.getRecipeMatcher().match(this, null);
    }

    @Override
    public ItemStack craft(CraftingRecipeInput input, RegistryWrapper.WrapperLookup registries) {
        return getResult(registries);
    }

    @Override
    public ItemStack getResult(RegistryWrapper.WrapperLookup registries) {
        return new ItemStack(Items.GUNPOWDER, 2);
    }

    @Override
    public boolean fits(int width, int height) {
        return width * height >= INGREDIENTS.size();
    }

    @Override
    public DefaultedList<ItemStack> getRemainder(CraftingRecipeInput input) {
        DefaultedList<ItemStack> remainders = DefaultedList.ofSize(input.getSize(), ItemStack.EMPTY);
        for (int slot = 0; slot < input.getSize(); slot++) {
            ItemStack stack = input.getStackInSlot(slot);
            if (stack.isOf(Items.WATER_BUCKET)) {
                remainders.set(slot, stack.copy());
            }
        }
        return remainders;
    }

    @Override
    public DefaultedList<Ingredient> getIngredients() {
        return DefaultedList.copyOf(Ingredient.EMPTY, INGREDIENTS.toArray(Ingredient[]::new));
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.gunpowderSerializer();
    }

    @Override
    public boolean isIgnoredInRecipeBook() {
        return false;
    }
}
