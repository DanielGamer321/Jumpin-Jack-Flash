package com.danielgamer321.rotp_jjf.action.stand;

import com.github.standobyte.jojo.action.stand.StandEntityAction;
import com.github.standobyte.jojo.entity.stand.StandEntity;
import com.github.standobyte.jojo.power.impl.stand.IStandPower;

import javax.annotation.Nullable;

public class JJFOnlyArmsMode extends StandEntityAction {
    public JJFOnlyArmsMode(Builder builder) {
        super(builder);
    }

    @Override
    protected boolean isCancelable(IStandPower standPower, StandEntity standEntity, @Nullable StandEntityAction newAction, Phase phase) {
        return true;
    }
}
