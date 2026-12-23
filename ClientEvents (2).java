package com.lowoverlay;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.UseAnim;
import net.minecraftforge.client.event.RenderBlockScreenEffectEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.common.MinecraftForge;

final class ClientEvents {
    static void register() {
        MinecraftForge.EVENT_BUS.addListener(ClientEvents::onOverlay);
        MinecraftForge.EVENT_BUS.addListener(ClientEvents::onHand);
    }

    private static void onOverlay(RenderBlockScreenEffectEvent event) {
        if (event.getOverlayType() == RenderBlockScreenEffectEvent.OverlayType.FIRE) {
            event.getPoseStack().translate(0.0D, -Config.FIRE.get(), 0.0D);
        } else if (event.getOverlayType() == RenderBlockScreenEffectEvent.OverlayType.WATER && Config.HIDE_WATER.get()) {
            event.setCanceled(true);
        }
    }

    private static Object lastStack;
    private static float lastPartial;
    private static double carried;

    private static void onHand(RenderHandEvent event) {
        double wanted = 0;
        if (event.getItemStack().getUseAnimation() == UseAnim.BLOCK) {
            wanted = Config.SHIELD.get();
        } else if (event.getItemStack().getItem() == Items.TOTEM_OF_UNDYING) {
            wanted = Config.TOTEM.get();
        }

        Object pose = event.getPoseStack();
        double already = 0;
        if (event.getHand() == InteractionHand.OFF_HAND) {
            if (pose == lastStack && event.getPartialTick() == lastPartial) already = carried;
            lastStack = null;
        } else {
            lastStack = pose;
            lastPartial = event.getPartialTick();
            carried = wanted;
        }

        if (wanted != already) event.getPoseStack().translate(0.0D, already - wanted, 0.0D);
    }
}
