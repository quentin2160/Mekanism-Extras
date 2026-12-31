package com.jerry.mekextras.common.registries;

import com.jerry.mekextras.MekanismExtras;
import com.jerry.mekextras.common.ExtrasChemicalConstants;

import mekanism.api.chemical.Chemical;
import mekanism.common.registration.impl.ChemicalDeferredRegister;
import mekanism.common.registration.impl.DeferredChemical;
import mekanism.common.registration.impl.SlurryRegistryObject;

import net.neoforged.bus.api.IEventBus;

/// Mekanism 26.1 keeps chemicals in a static registry, so they are registered from code rather than from the datapack.
public final class ExtraChemicals {

    public static final ChemicalDeferredRegister EXTRA_CHEMICALS = new ChemicalDeferredRegister(MekanismExtras.MOD_ID);

    public static final DeferredChemical<Chemical> MOLTEN_THERMONUCLEAR = EXTRA_CHEMICALS.register(ExtrasChemicalConstants.MOLTEN_THERMONUCLEAR);
    public static final DeferredChemical<Chemical> NAQUADAH_HEXAFLUORIDE = EXTRA_CHEMICALS.register(ExtrasChemicalConstants.NAQUADAH_HEXAFLUORIDE);
    public static final DeferredChemical<Chemical> FLUORINATED_NAQUADAH_URANIUM_FUEL = EXTRA_CHEMICALS.register(ExtrasChemicalConstants.FLUORINATED_NAQUADAH_URANIUM_FUEL);
    public static final DeferredChemical<Chemical> NAQUADAH_URANIUM_FUEL = EXTRA_CHEMICALS.register(ExtrasChemicalConstants.NAQUADAH_URANIUM_FUEL);
    public static final DeferredChemical<Chemical> RICH_NAQUADAH_FUEL = EXTRA_CHEMICALS.register(ExtrasChemicalConstants.RICH_NAQUADAH_FUEL);
    public static final DeferredChemical<Chemical> RICH_URANIUM_FUEL = EXTRA_CHEMICALS.register(ExtrasChemicalConstants.RICH_URANIUM_FUEL);

    public static final DeferredChemical<Chemical> RADIANCE = EXTRA_CHEMICALS.registerInfuse("radiance", 0xFFC4C604);
    public static final DeferredChemical<Chemical> THERMONUCLEAR = EXTRA_CHEMICALS.registerInfuse("thermonuclear", 0xFF810C0C);
    public static final DeferredChemical<Chemical> SHINING = EXTRA_CHEMICALS.register("shining", MekanismExtras.rl("mek_chemical/infuse_type/shining"), 0xFFFAD1FE);
    public static final DeferredChemical<Chemical> SPECTRUM = EXTRA_CHEMICALS.register("spectrum", MekanismExtras.rl("mek_chemical/infuse_type/spectrum"), 0xFFBF3314);
    public static final DeferredChemical<Chemical> LEAD = EXTRA_CHEMICALS.registerInfuse("lead", 0xFF627370);

    public static final SlurryRegistryObject<Chemical, Chemical> DIRTY_AND_CLEAN_SLURRIES_NAQUADAH = EXTRA_CHEMICALS.registerSlurry("naquadah", builder -> builder.tint(0xFF051602));

    private ExtraChemicals() {}

    public static void register(IEventBus eventBus) {
        EXTRA_CHEMICALS.register(eventBus);
    }
}
