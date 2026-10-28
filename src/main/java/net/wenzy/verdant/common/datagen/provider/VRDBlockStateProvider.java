package net.wenzy.verdant.common.datagen.provider;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.wenzy.verdant.Verdant;
import net.wenzy.verdant.common.block.VRDBuildingBlocks;

public class VRDBlockStateProvider extends BlockStateProvider {
    public VRDBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Verdant.MOD_ID, exFileHelper);
    }

    @Override
    public void registerStatesAndModels() {
        chalkBlockWithItem(VRDBuildingBlocks.COBBLED_CHALK);
        chalkBlockWithItem(VRDBuildingBlocks.CHALK_BRICKS);
        chalkBlockWithItem(VRDBuildingBlocks.POLISHED_CHALK);
        chalkBlockWithItem(VRDBuildingBlocks.POLISHED_COBBLED_CHALK);
        blockWithItem(VRDBuildingBlocks.BEANPLANKS);
    }

    private void saplingBlock(DeferredBlock<Block> blockRegistryObject) {
        simpleBlock(blockRegistryObject.get(),
                models().cross(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void leavesBlock(DeferredBlock<LeavesBlock> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(),
                models().singleTexture(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), ResourceLocation.parse("minecraft:block/leaves"),
                        "all", blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    private void chalkBlockWithItem(DeferredBlock<?> deferredBlock) {
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
                Verdant.MOD_ID, "block/chalk/" + deferredBlock.getId().getPath()
        );
        simpleBlockWithItem(deferredBlock.get(), models().cubeAll(deferredBlock.getId().getPath(), texture));
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        itemModels().withExistingParent(deferredBlock.getId().getPath(), modLoc("block/" + deferredBlock.getId().getPath()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock, String appendix) {
        itemModels().withExistingParent(deferredBlock.getId().getPath(), modLoc("block/" + deferredBlock.getId().getPath() + appendix));
    }
}
