package org.seal.waterinnether.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.item.BucketItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BucketItem.class)
public class BucketItemMixin {
    @ModifyExpressionValue(method = "emptyBucket", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/dimension/Dimension;isUltraWarm()Z"))
    private boolean modifyExpressionValue_emptyBucket_isUtraWarm(boolean original) {
        return false;
    }
}
