package com.lowoverlay.mixin;

import com.lowoverlay.Config;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenEffectRenderer.class)
public class ScreenEffectRendererMixin {
    @Inject(method = "submitFire", at = @At("HEAD"))
    private static void lowoverlay$lowerFire(PoseStack poseStack, SubmitNodeCollector collector,
                                             TextureAtlasSprite sprite, CallbackInfo ci) {
        poseStack.translate(0.0D, -Config.FIRE.get(), 0.0D);
    }
}
