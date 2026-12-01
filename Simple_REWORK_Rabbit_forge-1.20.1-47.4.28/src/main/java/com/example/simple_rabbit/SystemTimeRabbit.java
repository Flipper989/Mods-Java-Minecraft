package com.example.simple_rabbit;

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
if(!(event.getTarget() instanceof Rabbit Targetrabbit))return;{
    //chack server event.
if(event.getLevel().isClientSide()) return;{
Player player = event.getEntity();
ItemStack stack = player.getItemInHand(event.getHand());
if(!stack.is(Items.CARROT)) return;
}
}
}
}
