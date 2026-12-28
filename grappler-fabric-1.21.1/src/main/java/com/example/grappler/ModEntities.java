package com.example.grappler;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class ModEntities {
    public static final EntityType<GrappleProjectile> GRAPPLER_PROJECTILE =
            Registry.register(
                    Registries.ENTITY_TYPE,
                    Identifier.of(GrapplerMod.MOD_ID, "grappler_projectile"),
                    FabricEntityTypeBuilder.<GrappleProjectile>create(
                                    SpawnGroup.MISC, GrappleProjectile::new)
                            .dimensions(EntityDimensions.fixed(0.25f, 0.25f))
                            .trackRangeBlocks(64)
                            .trackedUpdateRate(10)
                            .build()
            );

    private ModEntities() {}

    public static void register() {
        // Referencing this class from the mod initializer registers the entity type.
    }
}