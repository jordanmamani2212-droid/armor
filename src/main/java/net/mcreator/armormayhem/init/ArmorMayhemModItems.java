
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.armormayhem.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.ForgeSpawnEggItem;

import net.minecraft.world.item.Item;

import net.mcreator.armormayhem.item.ProjectilMGItem;
import net.mcreator.armormayhem.ArmorMayhemMod;

public class ArmorMayhemModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, ArmorMayhemMod.MODID);
	public static final RegistryObject<Item> REDSOLDIER_1_SPAWN_EGG = REGISTRY.register("redsoldier_1_spawn_egg", () -> new ForgeSpawnEggItem(ArmorMayhemModEntities.REDSOLDIER_1, -9083548, -5829629, new Item.Properties()));
	public static final RegistryObject<Item> PROJECTIL_MG = REGISTRY.register("projectil_mg", () -> new ProjectilMGItem());
	// Start of user code block custom items
	// End of user code block custom items
}
