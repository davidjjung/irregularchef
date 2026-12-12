package com.davigj.irregular_chef.core;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class ICConfig {
    public static class Common {
        public final ModConfigSpec.ConfigValue<Boolean> chimpAggro;
        public final ModConfigSpec.ConfigValue<Integer> swampDogTime;

        Common (ModConfigSpec.Builder builder) {
            builder.push("common");
            chimpAggro = builder.comment("Eating from a stewed chimp head aggravates all nearby chimpanzees").define("Chimps aggro", true);
            swampDogTime = builder.comment("How many seconds the consumer froths at the mouth after eating a swamp dog").defineInRange("Swamp dog time", 0, Integer.MAX_VALUE, 10);
            builder.pop();
        }
    }

    static final ModConfigSpec COMMON_SPEC;
    public static final ICConfig.Common COMMON;


    static {
        final Pair<Common, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(ICConfig.Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }
}
