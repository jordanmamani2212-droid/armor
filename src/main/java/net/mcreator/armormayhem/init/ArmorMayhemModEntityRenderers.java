
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.armormayhem.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import net.mcreator.armormayhem.client.renderer.Redsoldier1Renderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ArmorMayhemModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(ArmorMayhemModEntities.REDSOLDIER_1.get(), Redsoldier1Renderer::new);
		event.registerEntityRenderer(ArmorMayhemModEntities.MACHINEGUNPROJECTIL.get(), ThrownItemRenderer::new);
	}
}
