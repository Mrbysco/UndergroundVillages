package com.mrbysco.undergroundvillages.registration;

import com.mrbysco.undergroundvillages.Constants;
import com.mrbysco.undergroundvillages.height.ConfigHeight;
import com.mrbysco.undergroundvillages.util.UndergroundBiomeTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;

public class ModStructures {

	public static final ResourceKey<Structure> UNDERGROUND_VILLAGE =
			ResourceKey.create(Registries.STRUCTURE, Constants.modLoc("underground_village"));

	public static void bootstrap(BootstrapContext<Structure> context) {
		HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
		HolderGetter<StructureTemplatePool> templates = context.lookup(Registries.TEMPLATE_POOL);

		context.register(
				UNDERGROUND_VILLAGE,
				new JigsawStructure(
						new Structure.StructureSettings.Builder(biomes.getOrThrow(UndergroundBiomeTags.HAS_VILLAGE_UNDERGROUND))
								.generationStep(GenerationStep.Decoration.UNDERGROUND_STRUCTURES)
								.terrainAdapation(TerrainAdjustment.BEARD_THIN).build(),
						templates.getOrThrow(ModTemplatePools.UNDERGROUND_START),
						6,
						new ConfigHeight(),
						true
				)
		);
	}
}