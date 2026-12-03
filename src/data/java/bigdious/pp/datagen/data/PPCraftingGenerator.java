package bigdious.pp.datagen.data;

import bigdious.pp.datagen.helpers.PPCraftingProvider;
import com.bigdious.pp.init.PPItems;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;

public class PPCraftingGenerator extends PPCraftingProvider {


	public PPCraftingGenerator(RecipeOutput output, HolderLookup.Provider provider) {
		super(output, provider);
	}

	@Override
	protected void buildRecipes() {
		HolderGetter<Item> getter = this.registries.lookupOrThrow(Registries.ITEM);

		//print recipes group
		//recrafts
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_1.get(), 1)
			.requires(PPItems.PATTERN_PRINT_1.get())
			.unlockedBy("has_item", has(PPItems.PATTERN_PRINT_1.get()))
			.save(this.output, "print_recraft_1");
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_2.get(), 1)
			.requires(PPItems.PATTERN_PRINT_2.get())
			.unlockedBy("has_item", has(PPItems.PATTERN_PRINT_1.get()))
			.save(this.output, "print_recraft_2");
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_3.get(), 1)
			.requires(PPItems.PATTERN_PRINT_3.get())
			.unlockedBy("has_item", has(PPItems.PATTERN_PRINT_1.get()))
			.save(this.output, "print_recraft_3");
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_4.get(), 1)
			.requires(PPItems.PATTERN_PRINT_4.get())
			.unlockedBy("has_item", has(PPItems.PATTERN_PRINT_1.get()))
			.save(this.output, "print_recraft_4");
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_5.get(), 1)
			.requires(PPItems.PATTERN_PRINT_5.get())
			.unlockedBy("has_item", has(PPItems.PATTERN_PRINT_1.get()))
			.save(this.output, "print_recraft_5");

		//pp
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_MATERIAL.get())
			.requires(Tags.Items.STRIPPED_LOGS)
			.requires(Items.COPPER_GRATE)
			.requires(Items.SCAFFOLDING)
			.requires(Items.INK_SAC)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output);

		ShapedRecipeBuilder.shaped(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_1.get())
			.pattern(" /#")
			.pattern("/B/")
			.pattern(" / ")
			.define('#', Ingredient.of(Items.PAPER))
			.define('/', Ingredient.of(Items.STICK))
			.define('B', Ingredient.of(PPItems.PATTERN_PRINT_MATERIAL.get()))
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output);

		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_2.get())
			.requires(PPItems.PATTERN_PRINT_1.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output);
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_3.get())
			.requires(PPItems.PATTERN_PRINT_2.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output);
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_3.get())
			.requires(PPItems.PATTERN_PRINT_1.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output, "pattern_print_3_a");
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_4.get())
			.requires(PPItems.PATTERN_PRINT_3.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output);
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_4.get())
			.requires(PPItems.PATTERN_PRINT_2.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output, "pattern_print_4_a");
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_4.get())
			.requires(PPItems.PATTERN_PRINT_1.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output, "pattern_print_4_b");
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_5.get())
			.requires(PPItems.PATTERN_PRINT_4.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output);
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_5.get())
			.requires(PPItems.PATTERN_PRINT_3.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output, "pattern_print_5_a");
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_5.get())
			.requires(PPItems.PATTERN_PRINT_2.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output, "pattern_print_5_b");
		ShapelessRecipeBuilder.shapeless(getter, RecipeCategory.TOOLS, PPItems.PATTERN_PRINT_5.get())
			.requires(PPItems.PATTERN_PRINT_1.get())
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.requires(PPItems.PATTERN_PRINT_MATERIAL)
			.unlockedBy("has_item", has(Items.COPPER_INGOT))
			.save(this.output, "pattern_print_5_c");
	}

}
