package com.example.coinbow;

import eu.pb4.polymer.resourcepack.api.PolymerResourcePackUtils;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class CoinBowMod implements ModInitializer {
    public static final String MOD_ID = "coinbow";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        // Включаем текстуры мода в пакет, который сервер отправляет игрокам
        PolymerResourcePackUtils.addModAssets(MOD_ID);

        ModItems.init();
        ModEntities.init();
    }
}
