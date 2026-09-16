package io.github.fourmisain.dyeallthethings.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import io.github.fourmisain.dyeallthethings.DyeAllTheThings;
import net.minecraft.core.Holder;
import net.minecraft.world.item.crafting.RecipeMap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Comparator;
import java.util.stream.Stream;

@Mixin(RecipeMap.class)
public abstract class RecipeMapMixin {
	@ModifyExpressionValue(method = "create", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/HolderLookup;listElements()Ljava/util/stream/Stream;"))
	private static Stream<Holder.Reference<?>> giveGenericDyeRecipeLowestPriority(Stream<Holder.Reference<?>> original) {
		return original.sorted(Comparator.comparingInt(recipe -> (recipe.key().identifier().equals(DyeAllTheThings.GENERIC_DYE_RECIPE) ? 1 : 0)));
	}
}
