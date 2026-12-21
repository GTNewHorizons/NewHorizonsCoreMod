package com.dreammaster.mixin.mixins.early;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISoundEventAccessor;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundManager;
import net.minecraft.client.audio.SoundPoolEntry;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

@Mixin(SoundManager.class)
public abstract class MixinSoundManager_MenuMusic {

    @Unique
    private boolean dreamcraft$playedFirstMenuTrack;

    @Shadow
    protected abstract float getSoundCategoryVolume(SoundCategory category);

    @WrapOperation(
            method = "playSound",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/audio/SoundEventAccessorComposite;func_148720_g()Lnet/minecraft/client/audio/SoundPoolEntry;"))
    private SoundPoolEntry dreamcraft$playFirstListedMenuTrackFirst(SoundEventAccessorComposite soundEvent,
            Operation<SoundPoolEntry> original) {
        if (Minecraft.getMinecraft().theWorld != null) {
            this.dreamcraft$playedFirstMenuTrack = false;
            return original.call(soundEvent);
        }
        if (this.dreamcraft$playedFirstMenuTrack
                || !MusicTicker.MusicType.MENU.getMusicTickerLocation().equals(soundEvent.getSoundEventLocation())
                || soundEvent.soundPool.isEmpty()) {
            return original.call(soundEvent);
        }
        this.dreamcraft$playedFirstMenuTrack = this.getSoundCategoryVolume(soundEvent.getSoundCategory()) > 0.0F;
        return (SoundPoolEntry) ((ISoundEventAccessor) soundEvent.soundPool.get(0)).func_148720_g();
    }
}
