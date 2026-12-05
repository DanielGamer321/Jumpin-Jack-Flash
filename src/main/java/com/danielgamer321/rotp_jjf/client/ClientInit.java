package com.danielgamer321.rotp_jjf.client;

import com.danielgamer321.rotp_jjf.RotpJJFAddon;
import com.danielgamer321.rotp_jjf.client.render.entity.renderer.damaging.projectile.*;
import com.danielgamer321.rotp_jjf.client.render.entity.renderer.stand.JumpinJackFlashRenderer;
import com.danielgamer321.rotp_jjf.init.AddonStands;
import com.danielgamer321.rotp_jjf.init.InitEntities;

import com.danielgamer321.rotp_jjf.init.InitStands;
import com.github.standobyte.jojo.client.ui.standstats.StandStatsRenderer;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;
import com.github.standobyte.jojo.power.impl.stand.stats.StandStats;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = RotpJJFAddon.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientInit {
    
    @SubscribeEvent
    public static void onFMLClientSetup(FMLClientSetupEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(InitEntities.JJF_PROJECTILE.get(), JJFProjectileRenderer::new);
        RenderingRegistry.registerEntityRenderingHandler(InitEntities.JJF_SPIT.get(), JJFSpitRenderer::new);

        RenderingRegistry.registerEntityRenderingHandler(AddonStands.JJF.getEntityType(), JumpinJackFlashRenderer::new);
        StandStatsRenderer.overrideCosmeticStats(
                InitStands.JJF_STAND.getStandType().getRegistryName(),
                new StandStatsRenderer.ICosmeticStandStats() {
                    @Override public double statConvertedValue(StandStatsRenderer.StandStat stat, IStandPower standData, StandStats stats, float statLeveling) {
                        switch (stat) {
                            case RANGE:
                                return 4.12;
                            default:
                                return StandStatsRenderer.ICosmeticStandStats.super.statConvertedValue(stat, standData, stats, statLeveling);
                        }
                    }
                });
    }
}
