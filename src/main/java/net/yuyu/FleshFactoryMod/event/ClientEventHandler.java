package net.yuyu.FleshFactoryMod.event;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.yuyu.FleshFactoryMod.FleshFactoryMod;

@Mod.EventBusSubscriber(modid = FleshFactoryMod.MOD_ID, value = Dist.CLIENT)
public class ClientEventHandler {
    @SubscribeEvent
    public static void onLevelEvent(LevelEvent event) {
//        if (event.getLevel().isClientSide() && event == ModLevelEvents.FLESH_CHEWER_EAT) {
//            Level level = event.getLevel();
//            BlockPos pos = event.getPos();
//            Vec3 vec3 = pos.getCenter();
//            // 播放粒子效果（使用ItemParticleOption模拟咀嚼碎屑）
//            level.addParticle(new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(Items.BEEF)),
//                    vec3.x, vec3.y + 1, vec3.z, 0, 0.5, 0);
//            // 播放声音
//            level.playSound(null, pos, SoundEvents.GENERIC_EAT, SoundSource.BLOCKS, 1.0F, 1.0F);
//            // 可选：调试日志
//            System.out.println("LevelEvent FLESH_CHEWER_EAT triggered at " + pos);
//        }
    }
}