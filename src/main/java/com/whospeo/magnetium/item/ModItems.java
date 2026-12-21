package com.whospeo.magnetium.item;

import com.whospeo.magnetium.Magnetium;
import com.whospeo.magnetium.item.custom.HammerItem;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = Magnetium.MODID)
public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Magnetium.MODID);

    public static final DeferredItem<Item> NORTH_POLE = ITEMS.registerItem("north_pole",
            props -> new Item(props.rarity(Rarity.RARE)));
    public static final DeferredItem<Item> SOUTH_POLE = ITEMS.registerItem("south_pole",
            props -> new Item(props.rarity(Rarity.RARE)));

    public static final DeferredItem<Item> IRON_STICK = ITEMS.registerSimpleItem("iron_stick");

    public static final DeferredItem<Item> MAGNET_TIER_1 = ITEMS.registerItem("magnet_tier_1",
            props -> new Item(props.stacksTo(1).rarity(Rarity.EPIC)));
    public static final DeferredItem<Item> MAGNET_TIER_2 = ITEMS.registerItem("magnet_tier_2",
            props -> new Item(props.stacksTo(1).rarity(Rarity.EPIC)));
    public static final DeferredItem<Item> MAGNET_TIER_3 = ITEMS.registerItem("magnet_tier_3",
            props -> new Item(props.stacksTo(1).rarity(Rarity.EPIC)));

    public static final DeferredItem<HammerItem> MAGNETIC_HAMMER = ITEMS.registerItem(
            "magnetic_hammer",
            props -> new HammerItem(ToolMaterial.NETHERITE, 1, -2.8f, props.rarity(Rarity.EPIC))
    );

    public static final double COLLECTION_RADIUS_TIER_1 = 9.0;
    public static final double COLLECTION_RADIUS_TIER_2 = 12.0;
    public static final double COLLECTION_RADIUS_TIER_3 = 15.0;
    public static double COLLECTION_RADIUS = 0;

    private static final double ATTRACTION_SPEED = 0.3;
    private static final int COLLECTION_COOLDOWN = 5;

    private static void checkAndCollectItems(Entity player) {
        if (hasTriggerItem(player)) {
            collectNearbyItems(player);
        }
    }

    private static boolean hasTriggerItem(Entity entity) {

        boolean check = false;
        Player player = (Player) entity;

        if(player.getInventory().hasAnyMatching(stack -> stack.is(MAGNET_TIER_1) && stack.getCount() > 0)) {
            check = true;
            COLLECTION_RADIUS = COLLECTION_RADIUS_TIER_1;
        }
        if(player.getInventory().hasAnyMatching(stack -> stack.is(MAGNET_TIER_2) && stack.getCount() > 0)) {
            check = true;
            COLLECTION_RADIUS = COLLECTION_RADIUS_TIER_2;
        }
        if(player.getInventory().hasAnyMatching(stack -> stack.is(MAGNET_TIER_3) && stack.getCount() > 0)) {
            check = true;
            COLLECTION_RADIUS = COLLECTION_RADIUS_TIER_3;
        }
        return check;
    }

    private static void collectNearbyItems(Entity player) {
        AABB area = new AABB(
                player.getX() - COLLECTION_RADIUS,
                player.getY() - COLLECTION_RADIUS,
                player.getZ() - COLLECTION_RADIUS,
                player.getX() + COLLECTION_RADIUS,
                player.getY() + COLLECTION_RADIUS,
                player.getZ() + COLLECTION_RADIUS
        );

        var items = player.level().getEntitiesOfClass(ItemEntity.class, area, itemEntity ->
                itemEntity.isAlive() && !itemEntity.hasPickUpDelay()
        );

        Vec3 playerPos = player.position();

        for (ItemEntity itemEntity : items) {
            Vec3 direction = playerPos.subtract(itemEntity.position()).normalize();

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

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();

        if (server.getTickCount() % COLLECTION_COOLDOWN == 0) {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                checkAndCollectItems(player);
            }
        }
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
