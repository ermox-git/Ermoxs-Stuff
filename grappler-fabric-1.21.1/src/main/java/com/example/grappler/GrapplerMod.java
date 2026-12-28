package com.example.grappler;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class GrapplerMod implements ModInitializer {
    public static final String MOD_ID = "grappler";
    public static final Item GRAPPLER = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "grappler"),
            new GrapplerItem(new Item.Settings().maxDamage(1561))
    );

    @Override
    public void onInitialize() {
        ModEntities.register();
    }
}