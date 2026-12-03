package com.mace.logic;

import com.mace.config.ModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public class MaceCombat {

    private static int swapDelay = 0;

    public static void onClientTick(MinecraftClient client) {
        if (!ModConfig.maceLegit || client.player == null || client.world == null) return;

        if (swapDelay > 0) swapDelay--;

        boolean isFalling = client.player.getVelocity().y < -0.1 || client.player.isFallFlying();
        if (!isFalling) return;

        Entity target = findClosest(client);
        if (target == null) return;

        aimAtEntity(client, target);
        swapToMaceHotbar(client);
        swapElytraToChestplate(client);

        if (client.interactionManager != null) {
            client.interactionManager.attackEntity(client.player, target);
            client.player.swingHand(Hand.MAIN_HAND);
        }
    }

    private static Entity findClosest(MinecraftClient client) {
        Entity closest = null;
        double bestDist = ModConfig.reach;

        for (Entity e : client.world.getEntities()) {
            if (e == client.player || !(e instanceof LivingEntity living) || !living.isAlive()) continue;

            if (e instanceof PlayerEntity && !ModConfig.targetPlayers) continue;
            if (e instanceof MobEntity && !ModConfig.targetMobs) continue;

            double dist = client.player.distanceTo(e);
            if (dist <= bestDist) {
                bestDist = dist;
                closest = e;
            }
        }
        return closest;
    }

    private static void swapToMaceHotbar(MinecraftClient client) {
        for (int i = 0; i < 9; i++) {
            if (client.player.getInventory().getStack(i).isOf(Items.MACE)) {
                client.player.getInventory().selectedSlot = i;
                break;
            }
        }
    }

    private static void swapElytraToChestplate(MinecraftClient client) {
        if (swapDelay > 0) return;

        if (client.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
            for (int slot = 9; slot < 36; slot++) {
                var item = client.player.getInventory().getStack(slot).getItem();
                if (item == Items.NETHERITE_CHESTPLATE || item == Items.DIAMOND_CHESTPLATE) {
                    client.interactionManager.clickSlot(
                            client.player.playerScreenHandler.syncId,
                            slot,
                            0,
                            SlotActionType.QUICK_MOVE,
                            client.player
                    );
                    swapDelay = 6;
                    break;
                }
            }
        }
    }

    private static void aimAtEntity(MinecraftClient client, Entity target) {
        Vec3d eye = client.player.getEyePos();
        Vec3d hitPoint = target.getBoundingBox().getCenter();

        double dx = hitPoint.x - eye.x;
        double dy = hitPoint.y - eye.y;
        double dz = hitPoint.z - eye.z;
        double xzDist = Math.sqrt(dx * dx + dz * dz);

        float yaw = (float) Math.toDegrees(-Math.atan2(dx, dz));
        float pitch = (float) Math.toDegrees(-Math.atan2(dy, xzDist));

        client.player.setYaw(yaw);
        client.player.setPitch(pitch);
    }
}
