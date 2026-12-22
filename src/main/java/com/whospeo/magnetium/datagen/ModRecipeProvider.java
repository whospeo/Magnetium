package com.whospeo.magnetium.datagen;

import com.whospeo.magnetium.item.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
        super(recipeContext, advancementContext);
    }

    public static MultiRegistryBootstrap create() {
        return RecipeProvider.asBootstrap(ModRecipeProvider::new);
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.MISC, ModItems.MAGNET_TIER_1)
                .pattern("N S")
                .pattern("III")
                .pattern("   ")
                .define('N', ModItems.NORTH_POLE)
                .define('S', ModItems.SOUTH_POLE)
                .define('I', Items.IRON_INGOT)
                .unlockedBy(getHasName(ModItems.NORTH_POLE), has((Holder<Item>) ModItems.NORTH_POLE))
                .unlockedBy(getHasName(ModItems.SOUTH_POLE), has((Holder<Item>) ModItems.SOUTH_POLE))
                .save(output);

        shaped(RecipeCategory.MISC, ModItems.MAGNET_TIER_2)
                .pattern("GGG")
                .pattern("GMG")
                .pattern("GGG")
                .define('G', Items.GOLD_INGOT)
                .define('M', ModItems.MAGNET_TIER_1)
                .unlockedBy(getHasName(ModItems.MAGNET_TIER_1), has((Holder<Item>) ModItems.MAGNET_TIER_1))
                .save(output);

        shaped(RecipeCategory.MISC, ModItems.MAGNET_TIER_3)
                .pattern("DDD")
                .pattern("DMD")
                .pattern("DDD")
                .define('D', Items.DIAMOND)
                .define('M', ModItems.MAGNET_TIER_2)
                .unlockedBy(getHasName(ModItems.MAGNET_TIER_2), has((Holder<Item>) ModItems.MAGNET_TIER_2))
                .save(output);

        shaped(RecipeCategory.MISC, ModItems.MAGNETIC_HAMMER)
                .pattern("NIS")
                .pattern(" I ")
                .pattern(" I ")
                .define('N', ModItems.NORTH_POLE)
                .define('S', ModItems.SOUTH_POLE)
                .define('I', ModItems.IRON_STICK)
                .unlockedBy(getHasName(ModItems.NORTH_POLE), has((Holder<Item>) ModItems.NORTH_POLE))
                .unlockedBy(getHasName(ModItems.SOUTH_POLE), has((Holder<Item>) ModItems.SOUTH_POLE))
                .save(output);

        shaped(RecipeCategory.MISC, ModItems.IRON_STICK)
                .pattern(" I ")
                .pattern(" I ")
                .pattern("   ")
                .define('I', Items.IRON_INGOT)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.NORTH_POLE)
                .requires(Items.DYE.red())
                .requires(Items.IRON_INGOT)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.SOUTH_POLE)
                .requires(Items.DYE.blue())
                .requires(Items.IRON_INGOT)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(output);
    }
}
