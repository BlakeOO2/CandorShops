package com.SmokeyMC.model;

import org.bukkit.inventory.ItemStack;

public class ShopItem {
    private int itemId;
    private int shopId;
    private ItemStack item;
    private double price;
    private double discount; // 1.0 = none
    private int stock;
}
