package com.bleedthrough.meatscape.client.model;

import com.bleedthrough.meatscape.Meatscape;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.ModelLayerLocation;

/** Custom model layers for Meatscape entities. */
public final class MeatscapeModelLayers {
    public static final ModelLayerLocation MAW_GRAZER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(Meatscape.MOD_ID, "maw_grazer"), "main");

    private MeatscapeModelLayers() { }
}
