package com.jerry.mekextras.mixin;

import com.jerry.mekextras.api.upgrade.ExtraUpgrade;
import com.jerry.mekextras.api.upgrade.ExtraUpgradeLang;

import mekanism.api.Upgrade;
import mekanism.api.text.EnumColor;
import mekanism.api.text.ILangEntry;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Arrays;

@Mixin(value = Upgrade.class, remap = false)
public abstract class MixinUpgrade {

    @Invoker("<init>")
    private static Upgrade mekextras$create(String internalName, int ordinal, String name, ILangEntry langKey, ILangEntry descLangKey, int maxStack, EnumColor color) {
        throw new AssertionError();
    }

    // Append before Mekanism derives its codecs and id lookup from the enum array.
    @ModifyExpressionValue(method = "<clinit>", at = @At(value = "INVOKE", target = "Lmekanism/api/Upgrade;$values()[Lmekanism/api/Upgrade;"))
    private static Upgrade[] mekextras$appendUpgrades(Upgrade[] upgrades) {
        int next = upgrades.length;
        Upgrade[] expanded = Arrays.copyOf(upgrades, next + 3);
        ExtraUpgrade.STACK = expanded[next] = mekextras$create("STACK", next, "stack", ExtraUpgradeLang.STACK, ExtraUpgradeLang.STACK_DESCRIPTION, 8, EnumColor.PINK);
        next++;
        ExtraUpgrade.IONIC_MEMBRANE = expanded[next] = mekextras$create("IONIC_MEMBRANE", next, "ionic_membrane", ExtraUpgradeLang.IONIC_MEMBRANE, ExtraUpgradeLang.IONIC_MEMBRANE_DESCRIPTION, 1, EnumColor.WHITE);
        next++;
        ExtraUpgrade.CREATIVE = expanded[next] = mekextras$create("CREATIVE", next, "creative", ExtraUpgradeLang.CREATIVE, ExtraUpgradeLang.CREATIVE_DESCRIPTION, 1, EnumColor.PURPLE);
        return expanded;
    }
}
