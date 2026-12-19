package xboxprovoking.mixin;

import org.lwjgl.opengl.GL32C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.class_310", remap = false)
public class MinecraftClientMixin {
    @Inject(method = "<init>", at = @At("RETURN"), remap = false)
    private void xboxprovoking$setFirstVertex(CallbackInfo ci) {
        try {
            GL32C.glProvokingVertex(GL32C.GL_FIRST_VERTEX_CONVENTION);
            int now = GL32C.glGetInteger(GL32C.GL_PROVOKING_VERTEX);
            System.out.println("[XboxProvokingFix] glProvokingVertex set to FIRST_VERTEX_CONVENTION, now=0x" + Integer.toHexString(now));
        } catch (Throwable t) {
            System.out.println("[XboxProvokingFix] failed: " + t);
        }
    }
}
