package com.example.simple_rabbit;


import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class SystemAIRabbit {
    @SubscribeEvent
    public static void AiRabbitek(EntityJoinLevelEvent event){
        if(event.getLevel().isClientSide()){
            return;
        }
        if(event.getEntity() instanceof Rabbit Targetrabbit){
            Targetrabbit.goalSelector.addGoal(1, new StayGoal(Targetrabbit));
            //Targetrabbit.goalSelector.addGoal(2, new FollowGoal(Targetrabbit, ));
        }
    }
    private static class StayGoal extends Goal{
        private final Rabbit Targetrabbit;

        public StayGoal(Rabbit Targetrabbit){
            this.Targetrabbit = Targetrabbit;

        }

        @Override
        public boolean canUse(){
            return false;
        }

    }
}
