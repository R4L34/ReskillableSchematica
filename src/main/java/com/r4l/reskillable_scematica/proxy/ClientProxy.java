package com.r4l.reskillable_scematica.proxy;

import com.r4l.reskillable_scematica.event.SchematicaHandler;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ClientProxy extends CommonProxy{
	
	@Override
	public void preInit(FMLPreInitializationEvent event) {
		
    }

	@Override
    public void init(FMLInitializationEvent event) {
        // Register world generators, tile entities, crafting recipes
    }

    @Override
    public void postInit(FMLPostInitializationEvent event) {
        // Mod compatibility checks, cross-mod integrations
    	MinecraftForge.EVENT_BUS.register(new SchematicaHandler());
    }

}
