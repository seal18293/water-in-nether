package org.seal.waterinnether.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.level.block.IceBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(IceBlock.class)
public class IceBlockMixin {
    @ModifyExpressionValue(method = "playerDestroy", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/dimension/Dimension;isUltraWarm()Z"))
    private boolean modifyExpressionValue_playerDestroy_isUltraWarm(boolean original) {
        return false;
    }

    @ModifyExpressionValue(method = "melt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/dimension/Dimension;isUltraWarm()Z"))
    private boolean modifyExpressionValue_melt_isUltraWarm(boolean original) {
        return false;
    }
}
