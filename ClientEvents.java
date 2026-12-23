package com.lowoverlay;

import net.minecraft.item.Items;
import net.minecraft.item.UseAction;
import net.minecraft.util.Hand;
import net.minecraftforge.client.event.RenderBlockOverlayEvent;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.common.MinecraftForge;

final class ClientEvents {
    static void register() {
        MinecraftForge.EVENT_BUS.addListener(ClientEvents::onOverlay);
        MinecraftForge.EVENT_BUS.addListener(ClientEvents::onHand);
    }

    private static void onOverlay(RenderBlockOverlayEvent event) {
        if (event.getOverlayType() == RenderBlockOverlayEvent.OverlayType.FIRE) {
            event.getMatrixStack().translate(0.0D, -Config.FIRE.get(), 0.0D);
        } else if (event.getOverlayType() == RenderBlockOverlayEvent.OverlayType.WATER && Config.HIDE_WATER.get()) {
            event.setCanceled(true);
        }
    }

    private static Object lastStack;
    private static float lastPartial;
    private static double carried;

    private static void onHand(RenderHandEvent event) {
        double wanted = 0;
        if (event.getItemStack().getUseAnimation() == UseAction.BLOCK) {
            wanted = Config.SHIELD.get();
        } else if (event.getItemStack().getItem() == Items.TOTEM_OF_UNDYING) {
            wanted = Config.TOTEM.get();
        }

        Object pose = event.getMatrixStack();
        double already = 0;
        if (event.getHand() == Hand.OFF_HAND) {
            if (pose == lastStack && event.getPartialTicks() == lastPartial) already = carried;
            lastStack = null;
        } else {
            lastStack = pose;
            lastPartial = event.getPartialTicks();
            carried = wanted;
        }

        if (wanted != already) event.getMatrixStack().translate(0.0D, already - wanted, 0.0D);
    }
}
