package me.awakepastdawn.dawnsspeedsters.datagen;

import me.awakepastdawn.dawnsspeedsters.DawnsSpeedsters;
import me.awakepastdawn.dawnsspeedsters.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, DawnsSpeedsters.MODID);
    }

    @Override protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.VELOCITY_X.get(), ModelTemplates.FLAT_ITEM);
    }
}
