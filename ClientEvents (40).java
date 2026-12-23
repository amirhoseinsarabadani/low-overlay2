package com.lowoverlay;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraftforge.client.event.RenderBlockScreenEffectEvent;
import net.minecraftforge.client.event.RenderHandEvent;

final class ClientEvents {
    static void register() {
        RenderBlockScreenEffectEvent.WaterOverlayEvent.BUS.addListener(event -> { return onWater(event); });
        RenderHandEvent.BUS.addListener(event -> { onHand(event); });
    }

    private static boolean onWater(RenderBlockScreenEffectEvent.WaterOverlayEvent event) {
        if (!Config.HIDE_WATER.get()) return false;
        event.setCustomRenderer((pose, collector) -> {});
        return true;
    }

    private static Object lastStack;
    private static float lastPartial;
    private static double carried;

    private static void onHand(RenderHandEvent event) {
        double wanted = 0;
        if (event.getItemStack().getUseAnimation() == ItemUseAnimation.BLOCK) {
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
