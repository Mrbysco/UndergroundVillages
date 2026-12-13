package com.mrbysco.undergroundvillages.registration;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import com.mrbysco.undergroundvillages.Constants;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.data.worldgen.ProcessorLists;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

public class ModTemplatePools {
	public static final ResourceKey<StructureTemplatePool> UNDERGROUND_START = createKey("village/underground/town_centers");
	public static final ResourceKey<StructureTemplatePool> UNDERGROUND_TERMINATORS_KEY = createKey("village/underground/terminators");

	public static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
		HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
		Holder<PlacedFeature> oakVillage = placedFeatures.getOrThrow(ModPlacedFeatures.OAK_VILLAGE);
		Holder<PlacedFeature> flowerPlainVillage = placedFeatures.getOrThrow(ModPlacedFeatures.FLOWER_PLAIN_VILLAGE);
		Holder<PlacedFeature> pileHayVillage = placedFeatures.getOrThrow(ModPlacedFeatures.PILE_HAY_VILLAGE);
		HolderGetter<StructureProcessorList> processorLists = context.lookup(Registries.PROCESSOR_LIST);
		Holder<StructureProcessorList> mossify10Percent = processorLists.getOrThrow(ProcessorLists.MOSSIFY_10_PERCENT);
		Holder<StructureProcessorList> mossify20Percent = processorLists.getOrThrow(ProcessorLists.MOSSIFY_20_PERCENT);
		Holder<StructureProcessorList> mossify70Percent = processorLists.getOrThrow(ProcessorLists.MOSSIFY_70_PERCENT);
		Holder<StructureProcessorList> zombiePlains = processorLists.getOrThrow(ProcessorLists.ZOMBIE_PLAINS);
		Holder<StructureProcessorList> streetPlains = processorLists.getOrThrow(ModProcessorLists.STREET_CAVE);
		Holder<StructureProcessorList> farmPlains = processorLists.getOrThrow(ProcessorLists.FARM_PLAINS);
		HolderGetter<StructureTemplatePool> pools = context.lookup(Registries.TEMPLATE_POOL);
		Holder<StructureTemplatePool> empty = pools.getOrThrow(Pools.EMPTY);
		Holder<StructureTemplatePool> terminators = pools.getOrThrow(UNDERGROUND_TERMINATORS_KEY);

		context.register(
				UNDERGROUND_START,
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/town_centers/fountain_01", mossify20Percent), 50),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/town_centers/meeting_point_1", mossify20Percent), 50),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/town_centers/meeting_point_2"), 50),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/town_centers/meeting_point_3", mossify70Percent), 50),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/town_centers/fountain_01", zombiePlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/town_centers/meeting_point_1", zombiePlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/town_centers/meeting_point_2", zombiePlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/town_centers/meeting_point_3", zombiePlains), 1)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/underground/streets",
				new StructureTemplatePool(
						terminators,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/corner_01", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/corner_02", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/corner_03", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/straight_01", streetPlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/straight_02", streetPlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/straight_03", streetPlains), 7),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/straight_04", streetPlains), 7),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/straight_05", streetPlains), 3),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/straight_06", streetPlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/crossroad_01", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/crossroad_02", streetPlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/crossroad_03", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/crossroad_04", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/crossroad_05", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/crossroad_06", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/streets/turn_01", streetPlains), 3)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/underground/zombie/streets",
				new StructureTemplatePool(
						terminators,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/corner_01", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/corner_02", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/corner_03", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/straight_01", streetPlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/straight_02", streetPlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/straight_03", streetPlains), 7),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/straight_04", streetPlains), 7),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/straight_05", streetPlains), 3),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/straight_06", streetPlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/crossroad_01", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/crossroad_02", streetPlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/crossroad_03", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/crossroad_04", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/crossroad_05", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/crossroad_06", streetPlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/streets/turn_01", streetPlains), 3)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/underground/houses",
				new StructureTemplatePool(
						terminators,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_house_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_house_2", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_house_3", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_house_4", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_house_5", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_house_6", mossify10Percent), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_house_7", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_house_8", mossify10Percent), 3),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/medium_house_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/medium_house_2", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/big_house_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/butcher_shop_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/butcher_shop_2", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/tool_smith_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/fletcher_house_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/shepherds_house_1"), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/armorer_house_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/fisher_cottage_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/tannery_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/cartographer_1", mossify10Percent), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/library_1", mossify10Percent), 5),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/library_2", mossify10Percent), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/masons_house_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/weaponsmith_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/temple_3", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/temple_4", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/stable_1", mossify10Percent), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/stable_2"), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/large_farm_1", farmPlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_farm_1", farmPlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/animal_pen_1"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/animal_pen_2"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/animal_pen_3"), 5),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/accessory_1"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/meeting_point_4", mossify70Percent), 3),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/meeting_point_5"), 1),
								Pair.of(StructurePoolElement.empty(), 10)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/underground/zombie/houses",
				new StructureTemplatePool(
						terminators,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/small_house_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/small_house_2", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/small_house_3", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/small_house_4", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/small_house_5", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/small_house_6", zombiePlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/small_house_7", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/small_house_8", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/medium_house_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/medium_house_2", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/big_house_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/butcher_shop_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/butcher_shop_2", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/tool_smith_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/fletcher_house_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/shepherds_house_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/armorer_house_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/fisher_cottage_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/tannery_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/cartographer_1", zombiePlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/library_1", zombiePlains), 3),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/library_2", zombiePlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/masons_house_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/weaponsmith_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/temple_3", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/temple_4", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/stable_1", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/stable_2", zombiePlains), 2),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/large_farm_1", zombiePlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/small_farm_1", zombiePlains), 4),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/animal_pen_1", zombiePlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/houses/animal_pen_2", zombiePlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/animal_pen_3", zombiePlains), 5),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/meeting_point_4", zombiePlains), 3),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/houses/meeting_point_5", zombiePlains), 1),
								Pair.of(StructurePoolElement.empty(), 10)),
						StructureTemplatePool.Projection.RIGID
				)
		);

		context.register(UNDERGROUND_TERMINATORS_KEY,
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/terminators/terminator_01", streetPlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/terminators/terminator_02", streetPlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/terminators/terminator_03", streetPlains), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/terminators/terminator_04", streetPlains), 1)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/underground/trees",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.feature(oakVillage), 1)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/underground/decor",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/lamp_1"), 2),
								Pair.of(StructurePoolElement.feature(oakVillage), 1),
								Pair.of(StructurePoolElement.feature(flowerPlainVillage), 1),
								Pair.of(StructurePoolElement.feature(pileHayVillage), 1),
								Pair.of(StructurePoolElement.empty(), 2)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/underground/zombie/decor",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/lamp_1", zombiePlains), 1),
								Pair.of(StructurePoolElement.feature(oakVillage), 1),
								Pair.of(StructurePoolElement.feature(flowerPlainVillage), 1),
								Pair.of(StructurePoolElement.feature(pileHayVillage), 1),
								Pair.of(StructurePoolElement.empty(), 2)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/underground/villagers",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/villagers/nitwit"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/villagers/baby"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/villagers/unemployed"), 10)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/underground/zombie/villagers",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/villagers/nitwit"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/underground/zombie/villagers/unemployed"), 10)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/common/animals",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cows_1"), 7),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/pigs_1"), 7),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/horses_1"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/horses_2"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/horses_3"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/horses_4"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/horses_5"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/sheep_1"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/sheep_2"), 1),
								Pair.of(StructurePoolElement.empty(), 5)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/common/sheep",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/sheep_1"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/sheep_2"), 1)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/common/cats",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_black"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_british"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_calico"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_persian"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_ragdoll"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_red"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_siamese"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_tabby"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_white"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cat_jellie"), 1),
								Pair.of(StructurePoolElement.empty(), 3)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/common/butcher_animals",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/cows_1"), 3),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/pigs_1"), 3),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/sheep_1"), 1),
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/animals/sheep_2"), 1)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/common/iron_golem",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/iron_golem"), 1)),
						StructureTemplatePool.Projection.RIGID
				)
		);
		registerPools(context, "village/common/well_bottoms",
				new StructureTemplatePool(
						empty,
						ImmutableList.of(
								Pair.of(StructurePoolElement.legacy("underground_villages:village/common/well_bottom"), 1)),
						StructureTemplatePool.Projection.RIGID
				)
		);
	}

	public static void registerPools(BootstrapContext<StructureTemplatePool> context, String id, StructureTemplatePool pool) {
		context.register(createKey(id), pool);
	}

	public static ResourceKey<StructureTemplatePool> createKey(String path) {
		return ResourceKey.create(Registries.TEMPLATE_POOL, Constants.modLoc(path
				)
		);
	}
}