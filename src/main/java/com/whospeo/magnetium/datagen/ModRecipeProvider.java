package com.whospeo.magnetium.datagen;

import com.whospeo.magnetium.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "Magnetium Recipes";
        }
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.MISC, ModItems.MAGNET_TIER_1)
                .pattern("N S")
                .pattern("III")
                .pattern("   ")
                .define('N', ModItems.NORTH_POLE)
                .define('S', ModItems.SOUTH_POLE)
                .define('I', net.minecraft.world.item.Items.IRON_INGOT)
                .unlockedBy(getHasName(ModItems.NORTH_POLE), has(ModItems.NORTH_POLE))
                .unlockedBy(getHasName(ModItems.SOUTH_POLE), has(ModItems.SOUTH_POLE))
                .save(output);

        shaped(RecipeCategory.MISC, ModItems.MAGNET_TIER_2)
                .pattern("GGG")
                .pattern("GMG")
                .pattern("GGG")
                .define('G', net.minecraft.world.item.Items.GOLD_INGOT)
                .define('M', ModItems.MAGNET_TIER_1)
                .unlockedBy(getHasName(ModItems.MAGNET_TIER_1), has(ModItems.MAGNET_TIER_1))
                .save(output);

        shaped(RecipeCategory.MISC, ModItems.MAGNET_TIER_3)
                .pattern("DDD")
                .pattern("DMD")
                .pattern("DDD")
                .define('D', net.minecraft.world.item.Items.DIAMOND)
                .define('M', ModItems.MAGNET_TIER_2)
                .unlockedBy(getHasName(ModItems.MAGNET_TIER_2), has(ModItems.MAGNET_TIER_2))
                .save(output);

        shaped(RecipeCategory.MISC, ModItems.MAGNETIC_HAMMER)
                .pattern("NIS")
                .pattern(" I ")
                .pattern(" I ")
                .define('N', ModItems.NORTH_POLE)
                .define('S', ModItems.SOUTH_POLE)
                .define('I', ModItems.IRON_STICK)
                .unlockedBy(getHasName(ModItems.NORTH_POLE), has(ModItems.NORTH_POLE))
                .unlockedBy(getHasName(ModItems.SOUTH_POLE), has(ModItems.SOUTH_POLE))
                .save(output);

        shaped(RecipeCategory.MISC, ModItems.IRON_STICK)
                .pattern(" I ")
                .pattern(" I ")
                .pattern("   ")
                .define('I', net.minecraft.world.item.Items.IRON_INGOT)
                .unlockedBy(getHasName(net.minecraft.world.item.Items.IRON_INGOT), has(net.minecraft.world.item.Items.IRON_INGOT))
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.NORTH_POLE)
                .requires(net.minecraft.world.item.Items.RED_DYE)
                .requires(net.minecraft.world.item.Items.IRON_INGOT)
                .unlockedBy(getHasName(net.minecraft.world.item.Items.IRON_INGOT), has(net.minecraft.world.item.Items.IRON_INGOT))
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.SOUTH_POLE)
                .requires(net.minecraft.world.item.Items.BLUE_DYE)
                .requires(net.minecraft.world.item.Items.IRON_INGOT)
                .unlockedBy(getHasName(net.minecraft.world.item.Items.IRON_INGOT), has(net.minecraft.world.item.Items.IRON_INGOT))
                .save(output);
    }
}
