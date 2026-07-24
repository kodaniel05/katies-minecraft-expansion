package com.examplcom.katie.katiesexpansione.entity;

import com.examplcom.katie.katiesexpansione.KatieSMinecraftExpansion;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntityTypes {
    public static final ResourceKey<EntityType<?>> RACCOON_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            KatieSMinecraftExpansion.id("raccoon")
    );

    public static final EntityType<RaccoonEntity> RACCOON = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            RACCOON_KEY,
            EntityType.Builder.of(RaccoonEntity::new, MobCategory.CREATURE)
                    .sized(0.7f, 0.65f)
                    .clientTrackingRange(8)
                    .noLootTable()
                    .build(RACCOON_KEY)
    );

    private ModEntityTypes() {
    }

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(RACCOON, RaccoonEntity.createAttributes());
    }
}
