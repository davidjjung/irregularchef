package com.davigj.irregular_chef.core;

import net.minecraftforge.common.ForgeConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class ICConfig {
    public static class Common {
        public final ForgeConfigSpec.ConfigValue<Boolean> chimpAggro;
//        public final ForgeConfigSpec.ConfigValue<Boolean> chefSlabfish;

        Common (ForgeConfigSpec.Builder builder) {
            builder.push("changes");
            chimpAggro = builder.comment("Eating from a stewed chimp head aggravates all nearby chimpanzees").define("Chimps aggro", true);
//            chefSlabfish = builder.comment("Knighting a slabfish with a knife on a cooking pot turns it into a chef slabfish if Environmental is installed")
//                    .define("Chef slabfish", true);
            builder.pop();
        }
    }

    static final ForgeConfigSpec COMMON_SPEC;
    public static final ICConfig.Common COMMON;


    static {
        final Pair<Common, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(ICConfig.Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }
}
