
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.armormayhem.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Entity;

import net.mcreator.armormayhem.entity.Redsoldier1Entity;
import net.mcreator.armormayhem.entity.MachinegunprojectilEntity;
import net.mcreator.armormayhem.ArmorMayhemMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ArmorMayhemModEntities {
	public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ArmorMayhemMod.MODID);
	public static final RegistryObject<EntityType<Redsoldier1Entity>> REDSOLDIER_1 = register("redsoldier_1",
			EntityType.Builder.<Redsoldier1Entity>of(Redsoldier1Entity::new, MobCategory.MONSTER).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(3).setCustomClientFactory(Redsoldier1Entity::new)

					.sized(0.6f, 1.8f));
	public static final RegistryObject<EntityType<MachinegunprojectilEntity>> MACHINEGUNPROJECTIL = register("machinegunprojectil", EntityType.Builder.<MachinegunprojectilEntity>of(MachinegunprojectilEntity::new, MobCategory.MISC)
			.setCustomClientFactory(MachinegunprojectilEntity::new).setShouldReceiveVelocityUpdates(true).setTrackingRange(64).setUpdateInterval(1).sized(0.5f, 0.5f));

	// Start of user code block custom entities
	// End of user code block custom entities
	private static <T extends Entity> RegistryObject<EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
		return REGISTRY.register(registryname, () -> (EntityType<T>) entityTypeBuilder.build(registryname));
	}

	@SubscribeEvent
	public static void init(FMLCommonSetupEvent event) {
		event.enqueueWork(() -> {
			Redsoldier1Entity.init();
		});
	}

	@SubscribeEvent
	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(REDSOLDIER_1.get(), Redsoldier1Entity.createAttributes().build());
	}
}
