package com.danielgamer321.rotp_jjf.init;

import com.danielgamer321.rotp_jjf.RotpJJFAddon;
import com.danielgamer321.rotp_jjf.entity.damaging.projectile.JJFProjectileEntity;

import com.danielgamer321.rotp_jjf.entity.damaging.projectile.JJFSpitEntity;
import com.github.standobyte.jojo.JojoMod;
import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class InitEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITIES, RotpJJFAddon.MOD_ID);

    public static final RegistryObject<EntityType<JJFProjectileEntity>> JJF_PROJECTILE = ENTITIES.register("jjf_projectile",
            () -> EntityType.Builder.<JJFProjectileEntity>of(JJFProjectileEntity::new, EntityClassification.MISC).sized(0.0625F, 0.0625F).clientTrackingRange(16).setUpdateInterval(1).fireImmune()
                    .build(new ResourceLocation(RotpJJFAddon.MOD_ID, "jjf_projectile").toString()));

    public static final RegistryObject<EntityType<JJFSpitEntity>> JJF_SPIT = ENTITIES.register("jjf_spit",
            () -> EntityType.Builder.<JJFSpitEntity>of(JJFSpitEntity::new, EntityClassification.MISC).sized(0.0625F, 0.0625F).clientTrackingRange(4).updateInterval(10)
                    .build(new ResourceLocation(RotpExtraAddon.MOD_ID, "jjf_spit").toString()));
}
