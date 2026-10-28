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
import net.wenzy.verdant.common.block.noted.VRDFlammableRotatedPillarBlock;
import net.wenzy.verdant.common.item.SeedTypeItem;

import java.util.function.Supplier;

public class VRDNaturalBlocks {
    public static final DeferredRegister.Blocks NATURALBLOCK = DeferredRegister.createBlocks(Verdant.MOD_ID);

    public static final DeferredBlock<Block> CHALK = registerNaturalBlock("chalk",
            () -> new Block(BlockBehaviour.Properties.of()
                    .sound(SoundType.CALCITE)
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(0.8f)
            ));
    public static final DeferredBlock<Block> SLATE = registerNaturalBlock("slate",
            () -> new Block(BlockBehaviour.Properties.of()));


    public static final DeferredBlock<Block> BEANLUMBER = registerNaturalBlock("beanlumber",
            () -> new VRDFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_BEANLUMBER = registerNaturalBlock("stripped_beanlumber",
            () -> new VRDFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));



    private static <T extends Block> DeferredBlock<T> registerNaturalBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = NATURALBLOCK.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        SeedTypeItem.SEEDTYPE.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        NATURALBLOCK.register(eventBus);
    }
}