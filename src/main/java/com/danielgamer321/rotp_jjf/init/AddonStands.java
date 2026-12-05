package com.danielgamer321.rotp_jjf.init;

import com.danielgamer321.rotp_jjf.entity.stand.stands.JJFEntity;
import com.github.standobyte.jojo.entity.stand.StandEntityType;
import com.github.standobyte.jojo.init.power.stand.EntityStandRegistryObject.EntityStandSupplier;
import com.github.standobyte.jojo.power.impl.stand.stats.StandStats;
import com.github.standobyte.jojo.power.impl.stand.type.EntityStandType;

public class AddonStands {

    public static final EntityStandSupplier<EntityStandType<StandStats>, StandEntityType<JJFEntity>>
    JJF = new EntityStandSupplier<>(InitStands.JJF_STAND);
}
