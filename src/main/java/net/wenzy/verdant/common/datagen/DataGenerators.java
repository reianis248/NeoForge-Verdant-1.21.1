package net.wenzy.verdant.common.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.wenzy.verdant.Verdant;
import net.wenzy.verdant.common.datagen.provider.VRDBlockStateProvider;
import net.wenzy.verdant.common.datagen.provider.VRDItemModelProvider;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = Verdant.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

//        generator.addProvider(event.includeServer(), new LootTableProvider(packOutput, Collections.emptySet(),
//                List.of(new LootTableProvider.SubProviderEntry(VRDBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
//        BlockTagsProvider blockTagsProvider = new VRDBlockTagProvider(packOutput, lookupProvider, existingFileHelper);
//        generator.addProvider(event.includeServer(), blockTagsProvider);
//        generator.addProvider(event.includeServer(), new VRDItemTagProvider(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));

//        generator.addProvider(event.includeServer(), new VRDDataMapProvider(packOutput, lookupProvider));

        generator.addProvider(event.includeClient(), new VRDItemModelProvider(packOutput, existingFileHelper));
        generator.addProvider(event.includeClient(), new VRDBlockStateProvider(packOutput, existingFileHelper));

//        generator.addProvider(event.includeServer(), new VRDDatapackProvider(packOutput, lookupProvider));
    }
}
