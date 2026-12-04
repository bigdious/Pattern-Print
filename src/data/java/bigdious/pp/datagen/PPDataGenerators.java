package bigdious.pp.datagen;

import bigdious.pp.datagen.assets.PPModels;
import bigdious.pp.datagen.data.PPCraftingRunner;
import com.bigdious.pp.PP;
import bigdious.pp.datagen.helpers.PPLangGenerator;
import bigdious.pp.datagen.data.PPRegistryDataGenerator;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = PP.MODID)
public class PPDataGenerators {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		DataGenerator generator = event.getGenerator();
		PackOutput packOutput = generator.getPackOutput();
		DatapackBuiltinEntriesProvider datapackProvider = new PPRegistryDataGenerator(packOutput, event.getLookupProvider());
		generator.addProvider(true, datapackProvider);

		generator.addProvider(true, new PPModels(packOutput));
		generator.addProvider(true, new PPLangGenerator(packOutput));
		generator.addProvider(true, new PPSoundDefinitions(packOutput));


		CompletableFuture<HolderLookup.Provider> lookupProvider = datapackProvider.getRegistryProvider();
		generator.addProvider(true, new PPCraftingRunner(packOutput, lookupProvider));
	}
}
