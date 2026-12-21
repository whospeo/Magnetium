package com.whospeo.magnetium.util;

import com.whospeo.magnetium.Magnetium;
import com.whospeo.magnetium.item.ModItems;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

@EventBusSubscriber(modid = Magnetium.MODID)
public class HammerTickHandler {

    private static final double COLLECTION_RADIUS = 15.0;
    private static final int COLLECTION_COOLDOWN = 5;
    private static final double ATTRACTION_SPEED = 0.3;

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        if (server.getTickCount() % COLLECTION_COOLDOWN == 0) {
            for (ServerPlayer serverPlayer : server.getPlayerList().getPlayers()) {
                checkAndCollectItems(serverPlayer);
            }
        }
    }

    private static void checkAndCollectItems(Player player) {
        if (hasMagneticHammer(player)) {
            collectNearbyItems(player);
        }
    }

    private static boolean hasMagneticHammer(Player player) {
        ItemStack mainHand = player.getMainHandItem();
        ItemStack offHand = player.getOffhandItem();

        return mainHand.is(ModItems.MAGNETIC_HAMMER.get())
                || offHand.is(ModItems.MAGNETIC_HAMMER.get());
    }

    private static void collectNearbyItems(Player player) {
        AABB area = new AABB(
                player.getX() - COLLECTION_RADIUS,
                player.getY() - COLLECTION_RADIUS,
                player.getZ() - COLLECTION_RADIUS,
                player.getX() + COLLECTION_RADIUS,
                player.getY() + COLLECTION_RADIUS,
                player.getZ() + COLLECTION_RADIUS
        );

        var items = player.level().getEntitiesOfClass(net.minecraft.world.entity.item.ItemEntity.class, area, itemEntity ->
                itemEntity.isAlive() && !itemEntity.hasPickUpDelay()
        );

        Vec3 playerPos = player.position();

        for (ItemEntity itemEntity : items) {
            Vec3 diff = playerPos.subtract(itemEntity.position());
            if (diff.lengthSqr() == 0) {
                continue;
            }
            Vec3 direction = diff.normalize();

            itemEntity.push(
                    direction.x * ATTRACTION_SPEED,
                    direction.y * ATTRACTION_SPEED + 0.1,
                    direction.z * ATTRACTION_SPEED
            );

            if (itemEntity.getOwner() == null) {
                itemEntity.setThrower(player);
            }
        }
    }
}
