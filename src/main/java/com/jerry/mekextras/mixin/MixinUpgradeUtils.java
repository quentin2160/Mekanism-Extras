package com.jerry.mekextras.mixin;

import com.jerry.mekextras.api.upgrade.ExtraUpgrade;
import com.jerry.mekextras.common.registries.ExtraItems;

import mekanism.api.Upgrade;
import mekanism.common.util.UpgradeUtils;

import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = UpgradeUtils.class, remap = false)
public abstract class MixinUpgradeUtils {

    @Inject(method = "getItem", at = @At("HEAD"), cancellable = true)
    private static void mekextras$getItem(Upgrade upgrade, CallbackInfoReturnable<Holder<Item>> cir) {
        // Mekanism uses an exhaustive switch that throws for the constants we append.
        if (upgrade == ExtraUpgrade.STACK) {
            cir.setReturnValue(ExtraItems.STACK_UPGRADE);
        } else if (upgrade == ExtraUpgrade.IONIC_MEMBRANE) {
            cir.setReturnValue(ExtraItems.IONIC_MEMBRANE_UPGRADE);
        } else if (upgrade == ExtraUpgrade.CREATIVE) {
            cir.setReturnValue(ExtraItems.CREATIVE_UPGRADE);
        }
    }
}
