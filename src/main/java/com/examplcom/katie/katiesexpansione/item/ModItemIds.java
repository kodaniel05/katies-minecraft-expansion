package com.examplcom.katie.katiesexpansione.item;

import com.examplcom.katie.katiesexpansione.KatieSMinecraftExpansion;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public final class ModItemIds {
    public static final ResourceKey<Item> BLUEBERRY = create("blueberry");
    public static final ResourceKey<Item> GRAPES = create("grapes");
    public static final ResourceKey<Item> RACCOON_SPAWN_EGG = create("raccoon_spawn_egg");

    private ModItemIds() {
    }

    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(KatieSMinecraftExpansion.MOD_ID, name)
        );
    }
}
