package net.wenzy.verdant.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.wenzy.verdant.Verdant;
import net.wenzy.verdant.block.noted.VRDFlammableRotatedPillarBlock;
import net.wenzy.verdant.item.SeedTypeItem;

import java.util.function.Supplier;

public class VRDNaturalBlocks {
    public static final DeferredRegister.Blocks NATURALBLOCK = DeferredRegister.createBlocks(Verdant.MOD_ID);

    public static final DeferredBlock<Block> CHALK = registerNaturalBlock("chalk",
            () -> new Block(BlockBehaviour.Properties.of()));
    public static final DeferredBlock<Block> SLATE = registerNaturalBlock("slate",
            () -> new Block(BlockBehaviour.Properties.of()));


    public static final DeferredBlock<Block> BEANLUMBER = registerNaturalBlock("beanlumber",
            () -> new VRDFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG)));
    public static final DeferredBlock<Block> STRIPPED_BEANLUMBER = registerNaturalBlock("stripped_beanlumber",
            () -> new VRDFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.STRIPPED_OAK_LOG)));

    public static final DeferredBlock<Block> BEANPLANKS = registerNaturalBlock("beanplanks",
            () -> new VRDFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS)));
    public static final DeferredBlock<Block> BEAN_TRAPDOOR = registerNaturalBlock("bean_trapdoor",
            () -> new VRDFlammableRotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_TRAPDOOR)));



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