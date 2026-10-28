package net.wenzy.verdant.common.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.wenzy.verdant.Verdant;
import net.wenzy.verdant.common.block.noted.VRDFlammableBlock;
import net.wenzy.verdant.common.item.SeedTypeItem;

import java.util.function.Supplier;

public class VRDBuildingBlocks {
    public static final DeferredRegister.Blocks BUILDINGBLOCK = DeferredRegister.createBlocks(Verdant.MOD_ID);

    public static final DeferredBlock<Block> COBBLED_CHALK = registerBuildingBlock(
            "cobbled_chalk",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.CALCITE)
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8f)
            ));
    public static final DeferredBlock<Block> CHALK_BRICKS = registerBuildingBlock(
            "chalk_bricks",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.CALCITE)
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.82f)));
    public static final DeferredBlock<Block> POLISHED_CHALK = registerBuildingBlock(
            "polished_chalk",
            () -> new  Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.CALCITE)
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.82f)));
    public static final DeferredBlock<Block> POLISHED_COBBLED_CHALK = registerBuildingBlock(
            "polished_cobbled_chalk",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.CALCITE)
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.82f)));

    public static final DeferredBlock<Block> BEANPLANKS = registerBuildingBlock("beanplanks",
            () -> new VRDFlammableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final DeferredBlock<Block> BEAN_TRAPDOOR = registerBuildingBlock("bean_trapdoor",
            () -> new VRDFlammableBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR)));


    private static <T extends Block> DeferredBlock<T> registerBuildingBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BUILDINGBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }
    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        SeedTypeItem.SEEDTYPE.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BUILDINGBLOCK.register(eventBus);
    }
}
