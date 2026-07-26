package de.miraculixx.bmm.mixin;

import net.kyori.adventure.platform.fabric.impl.MappedRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * adventure-platform-fabric builds a strict two-way mapping between vanilla enums and their
 * Adventure counterparts, and {@code checkCoverage} throws if any vanilla element has no
 * Adventure equivalent.
 * <p>
 * Mods are allowed to extend those vanilla enums. FowlPlay, for example, adds a {@code BIRDS}
 * entry to {@code SoundSource} so its bird calls get their own volume slider. Adventure has a
 * fixed set of ten {@code Sound.Source} values and will never know about it, so the check throws
 * {@code IllegalStateException: Unmapped class_3419 element 'BIRDS'} while {@code GameEnums} is
 * initialising. Because that happens in a static initialiser, every later touch of the class
 * fails with {@code NoClassDefFoundError}, which takes down anything that talks to an Audience —
 * chat, command feedback, sounds — across every Adventure-based mod on the server.
 * <p>
 * Skipping the check leaves those extra vanilla elements simply unmapped, which is what we want:
 * nothing here ever converts a modded element to Adventure. The opposite direction stays complete,
 * since every Adventure value does exist in vanilla.
 */
@Mixin(value = MappedRegistry.class, remap = false)
public abstract class MappedRegistryMixin {

    @Inject(
            method = "checkCoverage(Ljava/util/Map;Ljava/lang/Iterable;)V",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private static void bmm$tolerateModdedEnumEntries(CallbackInfo ci) {
        ci.cancel();
    }
}
