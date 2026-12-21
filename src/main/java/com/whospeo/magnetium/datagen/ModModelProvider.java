package com.whospeo.magnetium.datagen;

import com.whospeo.magnetium.Magnetium;
import com.whospeo.magnetium.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, Magnetium.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.NORTH_POLE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SOUTH_POLE.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.IRON_STICK.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.MAGNET_TIER_1.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MAGNET_TIER_2.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.MAGNET_TIER_3.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ModItems.MAGNETIC_HAMMER.get(), ModelTemplates.FLAT_ITEM);
    }
}
