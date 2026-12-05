package com.danielgamer321.rotp_jjf.capability.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.server.ServerWorld;

import javax.annotation.Nullable;

public class EntityUtilCap {
    private final Entity entity;
    private Entity centralEntity = null;
    private boolean originalGravity = false;
    private int fullGrTicks = 0;
    private boolean levitate = false;
    
    public EntityUtilCap(Entity entity) {
        this.entity = entity;
    }

    public void tick(LivingEntity centralEntity, boolean insideTheZone) {
        if (!entity.level.isClientSide()) {
            if (this.centralEntity == centralEntity) {
                if (insideTheZone) {
                    if (++fullGrTicks <= 40 && (entity.isOnGround() || levitate)) {
                        entity.setNoGravity(false);
                        Vector3d motion = entity.getDeltaMovement();
                        entity.setDeltaMovement(motion.x, 0.03D, motion.z);
                        levitate = fullGrTicks < 39;
                    }
                    else {
                        entity.setNoGravity(false);
                    }
                }
                else {
                    setCentralEntity(null);
                    this.fullGrTicks = 0;
                    entity.setNoGravity(originalGravity);
                }
            }
            else {
                setCentralEntity(null);
                this.fullGrTicks = 0;
                entity.setNoGravity(originalGravity);
            }
        }
    }

    public void setOriginalGravity(boolean originalGravity) {
        this.originalGravity = originalGravity;
    }

    public void setCentralEntity(@Nullable LivingEntity centralEntity) {
        this.centralEntity = centralEntity;
    }

    public boolean itCentralEntity(Entity target) {
        return centralEntity == target;
    }

    public void resetGravity(LivingEntity centralEntity) {
        if (this.centralEntity == centralEntity) {
            setCentralEntity(null);
            this.fullGrTicks = 0;
            entity.setNoGravity(originalGravity);
        }
    }

    public CompoundNBT toNBT() {
        CompoundNBT nbt = new CompoundNBT();
        if (centralEntity != null) {
            nbt.putUUID("CentralEntity" ,centralEntity.getUUID());
        }
        nbt.putBoolean("OriginalGravity", originalGravity);
        nbt.putInt("FullGrTicks", fullGrTicks);
        return nbt;
    }

    public void fromNBT(CompoundNBT nbt) {
        if (nbt.hasUUID("CentralEntity")) {
            Entity entity = ((ServerWorld) this.entity.level).getEntity(nbt.getUUID("CentralEntity"));
            if (entity instanceof LivingEntity) {
                setCentralEntity((LivingEntity) entity);
            }
        }
        originalGravity = nbt.getBoolean("OriginalGravity");
        fullGrTicks = nbt.getInt("FullGrTicks");
    }
}
