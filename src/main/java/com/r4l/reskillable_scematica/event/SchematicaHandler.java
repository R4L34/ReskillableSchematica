package com.r4l.reskillable_scematica.event;

import com.github.lunatrius.core.client.gui.GuiScreenBase;
import com.r4l.reskillable_scematica.Main;

import codersafterdark.reskillable.base.LevelLockHandler;
import codersafterdark.reskillable.client.base.HUDHandler;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class SchematicaHandler {
	
	@SubscribeEvent
	public void checkGui(GuiScreenEvent.InitGuiEvent.Post event) {
       if(event.getGui() instanceof GuiScreenBase) {
    	   EntityPlayer player = Minecraft.getMinecraft().player;
    	   ItemStack dummy = new ItemStack(Main.DUMMY_ITEM);
    	   
    	   if(!LevelLockHandler.canPlayerUseItem(player, dummy)) {
    		   Minecraft.getMinecraft().displayGuiScreen(null);
    		   HUDHandler.setLockMessage(new ItemStack(Main.DUMMY_ITEM), "You don't have requirements to use Schematica!");
			}
       }
	}
	
}

