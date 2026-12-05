package com.danielgamer321.rotp_jjf.init;

import com.danielgamer321.rotp_jjf.RotpJJFAddon;
import com.danielgamer321.rotp_jjf.action.stand.*;
import com.danielgamer321.rotp_jjf.entity.stand.stands.JJFEntity;
import com.github.standobyte.jojo.action.Action;
import com.github.standobyte.jojo.action.stand.StandAction;
import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.action.stand.StandEntityActionModifier;
import com.github.standobyte.jojo.action.stand.StandEntityLightAttack;
import com.github.standobyte.jojo.action.stand.StandEntityHeavyAttack;
import com.github.standobyte.jojo.action.stand.StandEntityBlock;
import com.github.standobyte.jojo.entity.stand.StandEntityType;
import com.github.standobyte.jojo.entity.stand.StandPose;
import com.github.standobyte.jojo.init.ModSounds;
import com.github.standobyte.jojo.init.power.stand.EntityStandRegistryObject;
import com.github.standobyte.jojo.power.impl.stand.StandInstance.StandPart;
import com.github.standobyte.jojo.power.impl.stand.stats.StandStats;
import com.github.standobyte.jojo.power.impl.stand.type.EntityStandType;
import com.github.standobyte.jojo.power.impl.stand.type.StandType;
import com.github.standobyte.jojo.util.mod.StoryPart;

import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import static com.github.standobyte.jojo.init.ModEntityTypes.ENTITIES;

public class InitStands {
    @SuppressWarnings("unchecked")
    public static final DeferredRegister<Action<?>> ACTIONS = DeferredRegister.create(
            (Class<Action<?>>) ((Class<?>) Action.class), RotpJJFAddon.MOD_ID);
    @SuppressWarnings("unchecked")
    public static final DeferredRegister<StandType<?>> STANDS = DeferredRegister.create(
            (Class<StandType<?>>) ((Class<?>) StandType.class), RotpJJFAddon.MOD_ID);
    
 // ======================================== Jumpin Jack Flash ========================================
    
    public static final RegistryObject<StandEntityAction> JJF_PUNCH = ACTIONS.register("jjf_punch", 
            () -> new StandEntityLightAttack(new StandEntityLightAttack.Builder()
                    .punchSound(ModSounds.STAND_PUNCH_LIGHT)));

    public static final RegistryObject<StandEntityActionModifier> JJF_FOLLOWUP_SHOT = ACTIONS.register("jjf_followup_shot",
            () -> new JJFFollowupShot(new StandAction.Builder().resolveLevelToUnlock(1)));
    
    public static final RegistryObject<StandEntityHeavyAttack> JJF_COMBO_PUNCH = ACTIONS.register("jjf_combo_punch",
            () -> new JJFHeavyAttack(new StandEntityHeavyAttack.Builder()
                    .resolveLevelToUnlock(1)
                    .attackRecoveryFollowup(JJF_FOLLOWUP_SHOT)
                    .punchSound(ModSounds.STAND_PUNCH_HEAVY)
                    .partsRequired(StandPart.ARMS)));
    
    public static final RegistryObject<StandEntityHeavyAttack> JJF_HEAVY_PUNCH = ACTIONS.register("jjf_heavy_punch", 
            () -> new StandEntityHeavyAttack(new StandEntityHeavyAttack.Builder()
                    .punchSound(ModSounds.STAND_PUNCH_HEAVY)
                    .partsRequired(StandPart.ARMS)
                    .setFinisherVariation(JJF_COMBO_PUNCH)
                    .shiftVariationOf(JJF_PUNCH)));

    public static final RegistryObject<StandEntityAction> JJF_CENTRIFUGAL_SHOT = ACTIONS.register("jjf_centrifugal_shot",
            () -> new JJFCentrifugalShot(new JJFCentrifugalShot.Builder().staminaCost(60F)
                    .resolveLevelToUnlock(1)
                    .standOffsetFront()
                    .standPose(StandPose.RANGED_ATTACK)
                    .partsRequired(StandPart.ARMS)));

    public static final RegistryObject<StandEntityAction> JJF_CENTRIFUGAL_BARRAGE = ACTIONS.register("jjf_centrifugal_barrage",
            () -> new JJFCentrifugalBarrage(new JJFCentrifugalBarrage.Builder().holdType().staminaCostTick(6F)
                    .resolveLevelToUnlock(2)
                    .standOffsetFront()
                    .standPose(JJFCentrifugalBarrage.RANGED_BARRAGE)
                    .partsRequired(StandPart.ARMS)
                    .shiftVariationOf(JJF_CENTRIFUGAL_SHOT)));
    
    public static final RegistryObject<StandEntityAction> JJF_BLOCK = ACTIONS.register("jjf_block", 
            () -> new StandEntityBlock());

    public static final RegistryObject<StandEntityAction> JJF_RECHARGE = ACTIONS.register("jjf_recharge",
            () -> new JJFRecharge(new JJFRecharge.Builder().holdType().cooldown(5)
                    .resolveLevelToUnlock(1)
                    .standOffsetFromUser(0.9, 0.1, -0.4).standPose(JJFRecharge.RECHARGE_POSE)
                    .partsRequired(StandPart.ARMS)));

    public static final RegistryObject<StandEntityAction> JJF_MODE_CHANGE = ACTIONS.register("jjf_mode_change",
            () -> new JJFModeChange(new JJFModeChange.Builder().cooldown(5)
                    .resolveLevelToUnlock(1)
                    .partsRequired(StandPart.ARMS)
                    .shiftVariationOf(JJF_RECHARGE)));

    public static final RegistryObject<StandAction> JJF_REMOVING_GRAVITY = ACTIONS.register("jjf_removing_gravity",
            () -> new JJFRemovingGravity(new JJFRemovingGravity.Builder().cooldown(20)
                    .resolveLevelToUnlock(2)));

    public static final RegistryObject<StandAction> JJF_SPIT = ACTIONS.register("jjf_spit",
            () -> new JJFSpit(new JJFSpit.Builder().cooldown(20)
                    .resolveLevelToUnlock(3)));

    public static final RegistryObject<StandAction> JJF_RESTORE_GRAVITY = ACTIONS.register("jjf_restore_gravity",
            () -> new JJFRestoreGravity(new JJFRestoreGravity.Builder().cooldown(20)
                    .resolveLevelToUnlock(3)
                    .shiftVariationOf(JJF_SPIT)));


    public static final EntityStandRegistryObject<EntityStandType<StandStats>, StandEntityType<JJFEntity>> JJF_STAND =
            new EntityStandRegistryObject<>("jumpin_jack_flash",
                    STANDS,
                    () -> new EntityStandType.Builder<>()
                            .color(0xCCC5D1)
                            .storyPartName(StoryPart.STONE_OCEAN.getName())
                            .leftClickHotbar(
                                    JJF_PUNCH.get(),
                                    JJF_CENTRIFUGAL_SHOT.get()
                            )
                            .rightClickHotbar(
                                    JJF_BLOCK.get(),
                                    JJF_RECHARGE.get(),
                                    JJF_REMOVING_GRAVITY.get(),
                                    JJF_SPIT.get()
                            )
                            .defaultStats(StandStats.class, new StandStats.Builder()
                                    .power(11.0, 11.5)
                                    .speed(9.0)
                                    .range(10.0)
                                    .durability(14.0)
                                    .precision(6.0, 7.5)
                                    .randomWeight(2)
                            )
                            .addSummonShout(InitSounds.LANG_RANGLER_JJF)
                            .addOst(InitSounds.JJF_OST)
                            .build(),

                    ENTITIES,
                    () -> new StandEntityType<JJFEntity>(JJFEntity::new, 0.65F, 1.95F)
                            .summonSound(ModSounds.STAND_SUMMON_DEFAULT)
                            .unsummonSound(ModSounds.STAND_UNSUMMON_DEFAULT))
                    .withDefaultStandAttributes();
}
