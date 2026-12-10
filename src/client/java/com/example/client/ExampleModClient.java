package com.example;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;

public class ExampleModClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.world == null) return;
            if (client.currentScreen != null) return;
            if (client.interactionManager == null) return;

            HitResult target = client.crosshairTarget;
            if (!(target instanceof EntityHitResult hit)) return;
            if (!(hit.getEntity() instanceof LivingEntity living)) return;
            if (!living.isAlive()) return;

            if (client.player.getAttackCooldownProgress(0.5f) >= 1.0f) {
                client.interactionManager.attackEntity(client.player, living);
                client.player.swingHand(Hand.MAIN_HAND);
            }
        });
    }
}
