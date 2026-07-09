package com.r4l.reskillable_scematica.proxy;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy {
	
	public void preInit(FMLPreInitializationEvent event) {
        // Register capabilities, network channels, configuration files
    }

    public void init(FMLInitializationEvent event) {
        // Register world generators, tile entities, crafting recipes
    }

    public void postInit(FMLPostInitializationEvent event) {
        // Mod compatibility checks, cross-mod integrations
    }

}
