package com.example.simple_rabbit;

import java.util.UUID;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

@Mod.EventBusSubscriber(modid = simple_rabbit.MODID)
public class SystemTimeRabbit {
@SubscribeEvent
public static void InteractWithRabbit(PlayerInteractEvent.EntityInteract event){
    //If rabbit isn't target them skip.
if(!(event.getTarget() instanceof Rabbit Targetrabbit))return;
    //chack server event.
if(event.getLevel().isClientSide()) return;
Player player = event.getEntity();
ItemStack stack = player.getItemInHand(event.getHand());
if(Targetrabbit.getPersistentData().hasUUID("SimpleRabbitOwner")){
//----------------------------------------------
//Logic Owner.
UUID OwnerID = Targetrabbit.getPersistentData().getUUID("SimpleRabbitOwner");
if(OwnerID.equals(player.getUUID())){
    boolean sitting = Targetrabbit.getPersistentData().getBoolean("IsSitting");
    boolean nextState = !sitting;
    Targetrabbit.getPersistentData().putBoolean("IsSitting", nextState);

    if(nextState){
        Targetrabbit.getNavigation().stop();
    }
return;

}else{
//Logic OtherPlayer.
    event.setCanceled(true);
    event.setCancellationResult(InteractionResult.FAIL);
    return;
}
}
//----------------------------------------------
//If this is a Wild Rabbit.
if(!stack.is(Items.GOLDEN_APPLE)) return;
stack.shrink(1);
int roll = Targetrabbit.getRandom().nextInt(5) + 1;
if(roll == 5){
    Targetrabbit.getPersistentData().putUUID("SimpleRabbitOwner", player.getUUID());
}
}
}
