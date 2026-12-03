package bigdious.pp.datagen.helpers;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;

public abstract class PPCraftingProvider extends RecipeProvider {

	protected PPCraftingProvider(RecipeOutput output, HolderLookup.Provider registries) {
		super(registries, output);
	}
}
