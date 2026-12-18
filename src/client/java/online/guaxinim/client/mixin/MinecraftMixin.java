package online.guaxinim.client.mixin;

import net.minecraft.client.InputType;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "setLastInputType", at = @At("HEAD"), cancellable = true)
    void setLastInputType(InputType lastInputType, CallbackInfo ci) {
        if (lastInputType.isKeyboard()) {
            ci.cancel();
        }
    }
}
