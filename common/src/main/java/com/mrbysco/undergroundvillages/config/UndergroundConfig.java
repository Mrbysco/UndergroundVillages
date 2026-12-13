package com.mrbysco.undergroundvillages.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.IntValue;
import org.apache.commons.lang3.tuple.Pair;

public class UndergroundConfig {
	public static class Generation {
		public final IntValue yLevel;

		Generation(ModConfigSpec.Builder builder) {
			builder.comment("Generation settings")
					.push("Generation");

			yLevel = builder
					.comment("The Y level it'll try to generate villages at [default: -20]")
					.defineInRange("yLevel", -20, Integer.MIN_VALUE, Integer.MAX_VALUE);

			builder.pop();
		}
	}

	public static final ModConfigSpec commonSpec;
	public static final Generation COMMON;

	static {
		final Pair<Generation, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(Generation::new);
		commonSpec = specPair.getRight();
		COMMON = specPair.getLeft();
	}
}
