package com.example.coinbow;

import eu.pb4.polymer.core.api.item.SimplePolymerItem;
import net.fabricmc.fabric.api.networking.v1.context.PacketContext;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/** Серверный предмет: у игрока без модов выглядит как монетка (через пакет текстур) или как самородок. */
public class CoinItem extends SimplePolymerItem {
    public CoinItem(Properties properties) {
        super(properties, Items.GOLD_NUGGET);
    }

    @Override
    public Identifier getPolymerItemModel(ItemStack stack, PacketContext context) {
        return CoinBowMod.id("coin");
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (level instanceof ServerLevel serverLevel) {
            CoinEntity coin = new CoinEntity(ModEntities.COIN, serverLevel);
            coin.setItem(stack.copyWithCount(1));
            coin.setOwner(player);
            coin.setPos(player.getX(), player.getEyeY() - 0.2, player.getZ());

            Vec3 look = player.getLookAngle();
            Vec3 move = player.getDeltaMovement();
            coin.setDeltaMovement(
                    look.x * 0.2 + move.x,
                    0.42 + move.y,
                    look.z * 0.2 + move.z);

            serverLevel.addFreshEntity(coin);
            serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 0.8f, 1.6f);
        }

        // Монетка бесконечная: не расходуется
        return InteractionResult.SUCCESS;
    }
}
