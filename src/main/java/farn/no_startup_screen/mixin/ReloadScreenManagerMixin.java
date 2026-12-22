package farn.no_startup_screen.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import farn.no_startup_screen.NoStartUpScreen;
import net.modificationstation.stationapi.api.client.resource.ReloadScreenManager;
import net.modificationstation.stationapi.api.resource.ResourceReload;
import net.modificationstation.stationapi.api.tick.TickScheduler;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
@Mixin(ReloadScreenManager.class)
public class ReloadScreenManagerMixin {

    @Shadow
    private static @NotNull Optional<Thread> thread;

    @Shadow
    private static @NotNull Optional<ResourceReload> currentReload;

    @Shadow
    static void onFinish() {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Inject(method="openEarly()V", at = @At(value = "FIELD", target = "Lnet/modificationstation/stationapi/api/client/resource/ReloadScreenManager;currentReload:Ljava/util/Optional;", shift = At.Shift.AFTER, opcode = Opcodes.PUTSTATIC), cancellable = true)
    private static void noStartUpScreen_openEarly(CallbackInfo ci) {
        switch (NoStartUpScreen.CONFIG.reloadScreenType) {
            case DISABLE_ALL_THE_TIME, DISABLE_ON_STARTUP_ONLY: {
                thread = NoStartUpScreen.doReload(ReloadScreenManagerMixin::onFinish);
                ci.cancel();
                break;
            }
        }
    }

    @WrapOperation(method="open", at = @At(value = "INVOKE", target = "Lnet/modificationstation/stationapi/api/tick/TickScheduler;immediate(Ljava/lang/Runnable;)V"))
    private static void noStartUpScreen_open(TickScheduler scheduler, Runnable command, Operation<Void> original) {
        switch (NoStartUpScreen.CONFIG.reloadScreenType) {
            case DISABLE_ALL_THE_TIME, ENABLED_ON_STARTUP_ONLY: {
                thread = NoStartUpScreen.doReload(ReloadScreenManagerMixin::onFinish);
                break;
            }
            default:
                original.call(scheduler, command);
        }

    }

    @WrapMethod(method="isReloadStarted")
    private static boolean noStartUpScreen_preventFreezing(Operation<Boolean> original) {
        return currentReload.isPresent();
    }
}
