package net.wenzy.verdant.common.utils;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.wenzy.verdant.Verdant;
import net.wenzy.verdant.common.block.VRDBuildingBlocks;
import net.wenzy.verdant.common.block.VRDNaturalBlocks;
import net.wenzy.verdant.common.item.SeedTypeItem;

import java.util.function.Supplier;


public class VerdantCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Verdant.MOD_ID);

    public static final Supplier<CreativeModeTab> VERDANT = CREATIVE_MODE_TABS.register("verdant",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("creative.verdant.verdant"))
                    .icon(() -> new ItemStack(SeedTypeItem.BEANSTALK.get()))
                    .displayItems(((parameters, output) -> {
                        //ITEMS
                        output.accept(SeedTypeItem.BEANSTALK.get());

                        //BLOCKS
                        output.accept(VRDNaturalBlocks.BEANLUMBER.get());
                        output.accept(VRDNaturalBlocks.STRIPPED_BEANLUMBER.get());
                        output.accept(VRDBuildingBlocks.BEANPLANKS.get());
                        output.accept(VRDNaturalBlocks.SLATE.get());
                        output.accept(VRDNaturalBlocks.CHALK.get());
                        output.accept(VRDBuildingBlocks.COBBLED_CHALK.get());
                        output.accept(VRDBuildingBlocks.CHALK_BRICKS.get());
                        output.accept(VRDBuildingBlocks.POLISHED_CHALK.get());
                        output.accept(VRDBuildingBlocks.POLISHED_COBBLED_CHALK.get());
                    })).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
