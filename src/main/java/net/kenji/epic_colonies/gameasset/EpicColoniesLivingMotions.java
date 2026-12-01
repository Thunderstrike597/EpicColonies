package net.kenji.epic_colonies.gameasset;

import com.minecolonies.api.entity.ai.statemachine.states.AIWorkerState;
import com.minecolonies.api.entity.ai.statemachine.states.CitizenAIState;
import com.minecolonies.api.entity.ai.statemachine.states.IState;
import com.mojang.datafixers.util.Pair;
import yesman.epicfight.api.animation.LivingMotion;
import yesman.epicfight.api.animation.LivingMotions;

import java.util.ArrayList;
import java.util.List;

public enum EpicColoniesLivingMotions implements LivingMotion {
    JOG(null, false),
    USE(null, true),
    DIG(LivingMotions.DIGGING,true, AIWorkerState.MINE_BLOCK, AIWorkerState.MINER_MINING_SHAFT),
    SIT_SLEEP(null, false, AIWorkerState.GUARD_SLEEP);


    private final List<IState> citizenState;
    private final LivingMotion parentMotion;
    private final boolean isComposite;
    public final int id;

    EpicColoniesLivingMotions(LivingMotion parentMotion, boolean isComposite, IState... citizenState){
        this.citizenState = List.of(citizenState);
        this.parentMotion = parentMotion;
        this.id = LivingMotion.ENUM_MANAGER.assign(this);
        this.isComposite = isComposite;
    }

    public static Pair<LivingMotion, Boolean> getLivingMotionFromAiState(IState iState){
        for(EpicColoniesLivingMotions livingMotion : EpicColoniesLivingMotions.values()){
            if(livingMotion.citizenState == null) continue;

            if(livingMotion.citizenState.contains(iState)){
                if(livingMotion.parentMotion != null)
                    return new Pair<>(livingMotion.parentMotion, livingMotion.isComposite);
                return new Pair<>(livingMotion, livingMotion.isComposite);
            }
        }
        return null;
    }
    public boolean hasState(IState state) {
        return citizenState.contains(state);
    }
    @Override
    public int universalOrdinal() {
        return id;
    }
}
