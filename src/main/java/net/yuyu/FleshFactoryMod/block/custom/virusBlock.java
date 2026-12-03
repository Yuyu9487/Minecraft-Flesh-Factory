package net.yuyu.FleshFactoryMod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class virusBlock extends Block {
    public virusBlock(Properties pProperties){
        super(pProperties);
    }

    @Override
    public void tick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        int randomX = (int)Math.round((Math.random() * 2) - 1);
        int randomY = (int)Math.round((Math.random() * 2) - 1);
        int randomZ = (int)Math.round((Math.random() * 2) - 1);
        BlockPos pos = blockPos.offset(randomX, randomY, randomZ);
        if(!serverLevel.getBlockState(pos).isAir() && serverLevel.getBlockState(pos).getDestroySpeed(serverLevel, pos) < 1.0
        && serverLevel.getBlockState(pos).getDestroySpeed(serverLevel, pos) > 0.0){
            serverLevel.setBlock(pos, blockState, 3);
        }
    }

    @Override
    public void playerDestroy(Level pLevel, Player pPlayer, BlockPos pPos, BlockState pState, @Nullable BlockEntity pBlockEntity, ItemStack pTool) {
        pPlayer.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 300, 4));
        super.playerDestroy(pLevel, pPlayer, pPos, pState, pBlockEntity, pTool);
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable BlockGetter pLevel, List<Component> pTooltip, TooltipFlag pFlag) {
        pTooltip.add(Component.translatable("tooltip.flesh_factory_mod.virus_block.tooltip"));
        super.appendHoverText(pStack, pLevel, pTooltip, pFlag);
    }
}
