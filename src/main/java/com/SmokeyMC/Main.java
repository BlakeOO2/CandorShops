package com.SmokeyMC;

import org.bukkit.plugin.java.JavaPlugin;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends JavaPlugin {

    public void onEnable(){
        System.out.println("CandorShops has been enabled!");
    }
    public void onDisable(){
        System.out.println("CandorShops has been disabled!");
    }


    public void onReload(){
        System.out.println("CandorShops has been reloaded!");
        reloadConfig();
    }


    public void debug(String message){
        if(getConfig().getBoolean("debug")){
            System.out.println("[DEBUG] " + message);
        }
    }

}