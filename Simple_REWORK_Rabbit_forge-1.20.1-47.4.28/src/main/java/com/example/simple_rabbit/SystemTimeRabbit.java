package com.example.simple_rabbit;

import net.minecraft.world.entity.animal.Rabbit;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = simple_rabbit.MODID)
public class SystemTimeRabbit {
@SubscribeEvent
public static void InteractWithRabbit(PlayerInteractEvent.EntityInteract event){
if(!(event.getTarget() instanceof Rabbit Targetrabbit))return;

}
}
