package com.jerry.genextras.common.registries;

import com.jerry.mekextras.MekanismExtras;
import com.jerry.mekextras.common.ExtrasChemicalConstants;

import mekanism.common.Mekanism;
import mekanism.common.registration.impl.FluidDeferredRegister;
import mekanism.common.registration.impl.FluidDeferredRegister.MekanismFluidType;
import mekanism.common.registration.impl.FluidRegistryObject;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.neoforge.fluids.BaseFlowingFluid.Flowing;
import net.neoforged.neoforge.fluids.BaseFlowingFluid.Source;

public class GenExtraFluids {

    private GenExtraFluids() {}

    public static final FluidDeferredRegister GEN_EXTRA_FLUIDS = new FluidDeferredRegister(MekanismExtras.MOD_ID);

    public static final FluidRegistryObject<MekanismFluidType, Source, Flowing, LiquidBlock, BucketItem> POLONIUM_CONTAINING_SOLUTION = GEN_EXTRA_FLUIDS.register("polonium_containing_solution", properties -> properties
            .texture(Mekanism.rl("mek_liquid/liquid"), Mekanism.rl("mek_liquid/steam_flow")).tint(0xFF47C3A2));
    public static final FluidRegistryObject<MekanismFluidType, Source, Flowing, LiquidBlock, BucketItem> POLONIUM208 = GEN_EXTRA_FLUIDS.registerLiquidChemical(ExtrasChemicalConstants.POLONIUM208);
}
