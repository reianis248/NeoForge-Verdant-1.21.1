package net.wenzy.verdant.common.item;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.wenzy.verdant.Verdant;

public class ModItems {
    public static final DeferredRegister.Items ITEM = DeferredRegister.createItems(Verdant.MOD_ID);

    public static void register(IEventBus eventBus) {
        ITEM.register(eventBus);
    }
}
