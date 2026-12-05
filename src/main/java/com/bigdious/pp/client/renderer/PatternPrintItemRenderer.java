package com.bigdious.pp.client.renderer;

import com.bigdious.pp.init.PPDataComponents;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.resources.model.ResolvableModel;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

public class PatternPrintItemRenderer implements ItemModel {
	private static final ItemModel INSTANCE = new PatternPrintItemRenderer();

	@Override
	public void update(
		ItemStackRenderState output,
		ItemStack item,
		ItemModelResolver resolver,
		ItemDisplayContext displayContext,
		@Nullable ClientLevel level,
		@Nullable ItemOwner owner,
		int seed
	) {
		output.appendModelIdentityElement(this);

		if (item.has(PPDataComponents.BLOCK_STATE)) {
			ItemStack selectedItem = item.get(PPDataComponents.BLOCK_STATE).getBlock().asItem().getDefaultInstance();
			resolver.appendItemLayers(output, selectedItem, displayContext, level, owner, seed);
		}
	}

	public record Unbaked() implements ItemModel.Unbaked {
		public static final MapCodec<PatternPrintItemRenderer.Unbaked> MAP_CODEC = MapCodec.unit(new PatternPrintItemRenderer.Unbaked());

		@Override
		public MapCodec<PatternPrintItemRenderer.Unbaked> type() {
			return MAP_CODEC;
		}

		@Override
		public ItemModel bake(ItemModel.BakingContext context, Matrix4fc transformation) {
			transformation.scale(2, 2, 2, new Matrix4f());
			return PatternPrintItemRenderer.INSTANCE;
		}

		@Override
		public void resolveDependencies(ResolvableModel.Resolver resolver) {
		}

	}
}
