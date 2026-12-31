package com.jerry.mekextras.mixin;

import com.jerry.mekextras.common.resource.ore.ExtraOreType;

import mekanism.common.registries.MekanismBlocks;
import mekanism.common.resource.ore.OreType;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Arrays;

@Mixin(value = MekanismBlocks.class, remap = false)
public abstract class MixinMekanismBlocks {

    // ExtraBlocks owns the two ore blocks. Resolving that registry here would create an initialization cycle.
    @ModifyExpressionValue(method = "<clinit>", at = @At(value = "FIELD", target = "Lmekanism/common/util/EnumUtils;ORE_TYPES:[Lmekanism/common/resource/ore/OreType;"))
    private static OreType[] mekextras$skipExtraOres(OreType[] ores) {
        return Arrays.stream(ores).filter(ore -> ore != ExtraOreType.NAQUADAH).toArray(OreType[]::new);
    }
}
