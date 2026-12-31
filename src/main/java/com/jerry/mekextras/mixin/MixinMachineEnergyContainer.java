package com.jerry.mekextras.mixin;

import com.jerry.mekextras.api.mixin.IMixinMachineEnergyContainer;
import com.jerry.mekextras.api.upgrade.ExtraUpgrade;
import com.jerry.mekextras.common.tile.factory.TileEntityExtraFactory;

import com.jerry.mekextras.common.tile.machine.TileEntityAdvancedElectricPump;

import mekanism.api.Upgrade;
import mekanism.common.capabilities.energy.MachineEnergyContainer;
import mekanism.common.tile.base.TileEntityMekanism;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = MachineEnergyContainer.class, remap = false)
public abstract class MixinMachineEnergyContainer<TILE extends TileEntityMekanism> implements IMixinMachineEnergyContainer {

    @Shadow
    @Final
    protected TILE tile;

    @Shadow
    public abstract void updateMaxEnergy();

    @Shadow
    public abstract void updateEnergyPerTick();

    @Unique
    private boolean mekextras$isCreative() {
        return tile.supportsUpgrade(ExtraUpgrade.CREATIVE) && tile.getUpgrades(ExtraUpgrade.CREATIVE) > 0;
    }

    @Inject(method = "updateEnergyPerTick", at = @At("HEAD"), cancellable = true)
    private void mekextras$applyCreativeUsage(CallbackInfo ci) {
        if (mekextras$isCreative()) {
            ((MachineEnergyContainer<?>) (Object) this).setEnergyPerTick(0);
            ci.cancel();
        }
    }

    @Inject(method = "updateMaxEnergy", at = @At("HEAD"), cancellable = true)
    private void mekextras$applyExtrasCapacity(CallbackInfo ci) {
        MachineEnergyContainer<?> container = (MachineEnergyContainer<?>) (Object) this;
        if (mekextras$isCreative()) {
            container.setMaxEnergy(Long.MAX_VALUE);
            container.setEnergy(Long.MAX_VALUE, null);
            ci.cancel();
        } else if (tile instanceof TileEntityExtraFactory<?> factory) {
            // Mekanism only scales the buffer of its own factories by the number of processes.
            container.setMaxEnergy(container.getEnergyPerTick() * factory.getEnergyBufferMultiplier());
            ci.cancel();
        } else if (tile instanceof TileEntityAdvancedElectricPump pump) {
            // Keep honoring the configured storage once upgrades are installed.
            container.setMaxEnergy(Math.max(container.getBaseMaxEnergy(), (long) container.getEnergyPerTick() * pump.ticksRequired));
            ci.cancel();
        }
    }

    @Override
    public void mekextras$extraUpdateMaxEnergy() {
        updateEnergyPerTick();
        updateMaxEnergy();
    }

    @Override
    public void mekextras$extraRecalculateUpgrades(Upgrade upgrade) {
        if (upgrade == ExtraUpgrade.CREATIVE || upgrade == ExtraUpgrade.STACK || upgrade == Upgrade.SPEED) {
            mekextras$extraUpdateMaxEnergy();
        }
    }
}
