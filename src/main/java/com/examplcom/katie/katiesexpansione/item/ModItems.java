package com.examplcom.katie.katiesexpansione.item;

import com.examplcom.katie.katiesexpansione.entity.ModEntityTypes;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public final class ModItems {
    public static final FoodProperties BLUEBERRY_FOOD =
            new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationModifier(0.3f)
                    .build();

    public static final FoodProperties GRAPES_FOOD =
            new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationModifier(0.2f)
                    .build();

    public static final Item BLUEBERRY = register(
            ModItemIds.BLUEBERRY,
            Item::new,
            new Item.Properties().food(BLUEBERRY_FOOD)
    );

    public static final Item GRAPES = register(
            ModItemIds.GRAPES,
            Item::new,
            new Item.Properties().food(GRAPES_FOOD)
    );

    public static final Item RACCOON_SPAWN_EGG = register(
            ModItemIds.RACCOON_SPAWN_EGG,
            SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntityTypes.RACCOON)
    );

    private ModItems() {
    }

    public static Item register(
            ResourceKey<Item> itemKey,
            Function<Item.Properties, Item> itemFactory,
            Item.Properties properties
    ) {
        Item item = itemFactory.apply(properties.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(entries -> {
                    entries.accept(BLUEBERRY);
                    entries.accept(GRAPES);
                });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(entries -> entries.accept(RACCOON_SPAWN_EGG));
    }
}
