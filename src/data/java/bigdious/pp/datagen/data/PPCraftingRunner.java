package bigdious.pp.datagen.data;

import bigdious.pp.datagen.helpers.PPCraftingProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

import java.util.concurrent.CompletableFuture;

public class PPCraftingRunner extends RecipeProvider.Runner {
	public PPCraftingRunner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
		super(output, registries);
	}

	@Override
	protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
		return new PPCraftingGenerator(output, provider);
	}

	@Override
	public String getName() {
		return "Pattern Print Recipes";
	}
}
