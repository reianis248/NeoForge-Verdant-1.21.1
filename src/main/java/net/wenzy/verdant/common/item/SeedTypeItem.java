package net.wenzy.verdant.common.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.wenzy.verdant.Verdant;

public class SeedTypeItem {
    public static final DeferredRegister.Items SEEDTYPE = DeferredRegister.createItems(Verdant.MOD_ID);

    public static final DeferredItem<Item> BEANSTALK = SEEDTYPE.register("beanstalk",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        SEEDTYPE.register(eventBus);
    }
}
