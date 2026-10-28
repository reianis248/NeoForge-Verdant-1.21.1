package net.wenzy.verdant.common.datagen.provider;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.wenzy.verdant.Verdant;
import net.wenzy.verdant.common.block.VRDBuildingBlocks;
import net.wenzy.verdant.common.item.SeedTypeItem;

public class VRDItemModelProvider extends ItemModelProvider {
    public VRDItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Verdant.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(SeedTypeItem.BEANSTALK.get());
    }
    private ItemModelBuilder saplingItem(DeferredBlock<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(Verdant.MOD_ID,"block/" + item.getId().getPath()));
    }

    public void customSimpleBlockItem(DeferredBlock<?> block) {
        this.withExistingParent(block.getId().getPath(),
                ResourceLocation.fromNamespaceAndPath(Verdant.MOD_ID, "block/" + block.getId().getPath()));
    }
}
