package com.danielgamer321.rotp_jjf.mixin;

import com.danielgamer321.rotp_jjf.capability.entity.EntityUtilCapProvider;
import com.danielgamer321.rotp_jjf.init.InitStandEffects;
import com.github.standobyte.jojo.power.impl.stand.StandEffectsTracker;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.danielgamer321.rotp_jjf.action.stand.effect.JJFGravityRemovedEffect.hasGravityRemoved;

@Mixin(Entity.class)
public abstract class EntityMixin {

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;setSharedFlag(IZ)V"))
    public void gravityRemoved(CallbackInfo ci){
        Entity entity = (Entity) (Object) this;
        if (!(entity instanceof LivingEntity)) {
            entity.level.getEntitiesOfClass(LivingEntity.class, entity.getBoundingBox().inflate(20),
                    center -> hasGravityRemoved(center) && center.getCapability(EntityUtilCapProvider.CAPABILITY).map(cap ->
                            cap.itCentralEntity(center)).orElse(false)).forEach(center -> {
                StandEffectsTracker.getEffectsTargetedBy(center, InitStandEffects.GRAVITY_REMOVED.get()).forEach(effect -> {
                    entity.getCapability(EntityUtilCapProvider.CAPABILITY).ifPresent(cap -> cap.tick(center, effect.insideTheZone(center, entity)));
                });
            });
        }
    }

//    @Redirect(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;updateInWaterStateAndDoFluidPushing()Z"))
//    public boolean removeLockedEffects(Entity entity) {
//        return false;
//    }
}
