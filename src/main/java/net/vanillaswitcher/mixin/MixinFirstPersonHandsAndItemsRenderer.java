package net.vanillaswitcher.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.vanillaswitcher.VanillaSwitcherClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public class MixinFirstPersonHandsAndItemsRenderer {
    @Inject(
            method = "submitArmWithItem",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V")
    )
    private void vs$adjustHeldItem(CallbackInfo ci, @Local(argsOnly = true) ItemStack itemStack, @Local(argsOnly = true) PoseStack poseStack) {
        if (itemStack.is(Items.SHIELD)) {
            poseStack.translate(0.0D, VanillaSwitcherClient.shieldOffset() / 100F, 0.0D);
        } else if (itemStack.is(Items.TOTEM_OF_UNDYING) && VanillaSwitcherClient.shouldResizeTotem()) {
            float scale = VanillaSwitcherClient.totemHandScale();
            poseStack.scale(scale, scale, scale);
        }
    }
}
