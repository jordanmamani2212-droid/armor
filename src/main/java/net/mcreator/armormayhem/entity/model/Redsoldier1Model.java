package net.mcreator.armormayhem.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import net.mcreator.armormayhem.entity.Redsoldier1Entity;

public class Redsoldier1Model extends GeoModel<Redsoldier1Entity> {
	@Override
	public ResourceLocation getAnimationResource(Redsoldier1Entity entity) {
		return new ResourceLocation("armor_mayhem", "animations/soldierred1.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(Redsoldier1Entity entity) {
		return new ResourceLocation("armor_mayhem", "geo/soldierred1.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(Redsoldier1Entity entity) {
		return new ResourceLocation("armor_mayhem", "textures/entities/" + entity.getTexture() + ".png");
	}

}
