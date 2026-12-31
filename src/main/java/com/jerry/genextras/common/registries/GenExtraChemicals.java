package com.jerry.genextras.common.registries;

import com.jerry.mekextras.MekanismExtras;
import com.jerry.mekextras.common.ExtrasChemicalConstants;

import mekanism.api.chemical.Chemical;
import mekanism.common.registration.impl.ChemicalDeferredRegister;
import mekanism.common.registration.impl.DeferredChemical;

/// Mekanism 26.1 keeps chemicals in a static registry, so they are registered from code rather than from the datapack.
public final class GenExtraChemicals {

    public static final ChemicalDeferredRegister GEN_EXTRA_CHEMICALS = new ChemicalDeferredRegister(MekanismExtras.MOD_ID);

    public static final DeferredChemical<Chemical> POLONIUM_CONTAINING_STEAM = GEN_EXTRA_CHEMICALS.register("polonium_containing_steam", 0xFF1B9E7B);
    public static final DeferredChemical<Chemical> POLONIUM208 = GEN_EXTRA_CHEMICALS.register(ExtrasChemicalConstants.POLONIUM208);

    private GenExtraChemicals() {}
}
