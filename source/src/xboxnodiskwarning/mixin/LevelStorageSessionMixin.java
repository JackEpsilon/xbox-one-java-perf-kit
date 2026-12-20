package xboxnodiskwarning.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * class_32$class_5143 = LevelStorageSource.LevelStorageAccess. method_57629 = "free space < 64 MB?",
 * used only for the "Warning! Low disk space!" screen when opening a world.
 * The in-game "Low disk space!" toast (server-side check) is NOT touched, so a real shortage still shows.
 */
@Mixin(targets = "net.minecraft.class_32$class_5143", remap = false)
public class LevelStorageSessionMixin {
    @Inject(method = "method_57629", at = @At("HEAD"), cancellable = true, remap = false)
    private void xboxnodiskwarning$skip(CallbackInfoReturnable<Boolean> cir) {
        try {
            long free = (long) this.getClass().getMethod("method_57628").invoke(this);
            System.out.println("[XboxNoDiskWarning] world open: Java sees " + (free / (1024 * 1024)) + " MB free; skipping the low-disk screen");
        } catch (Throwable t) {
            System.out.println("[XboxNoDiskWarning] skipping the low-disk screen (" + t + ")");
        }
        cir.setReturnValue(false);
    }
}
