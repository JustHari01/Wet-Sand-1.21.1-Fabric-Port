// Adapted by JustHari01 for Minecraft 1.21.1 on 2026-12-30 under GPLv3.
package net.hearthian.wetsand.mixin.block;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import static net.hearthian.wetsand.utils.initializer.*;

@Mixin(BlockEntityType.class)
public class BlockEntityTypeMixin {
    @ModifyArg(method="<clinit>", at=@At(value="INVOKE", target="Lnet/minecraft/block/entity/BlockEntityType$Builder;create(Lnet/minecraft/block/entity/BlockEntityType$BlockEntityFactory;[Lnet/minecraft/block/Block;)Lnet/minecraft/block/entity/BlockEntityType$Builder;"), index=1)
    private static Block[] wetSand$includeVariants(Block[] original) {
        var blocks = new java.util.LinkedHashSet<>(java.util.Arrays.asList(original));
        if (!blocks.contains(Blocks.SUSPICIOUS_SAND)) return original;
        java.util.Collections.addAll(blocks, MOIST_SUSPICIOUS_SAND, WET_SUSPICIOUS_SAND,
            SOAKED_SUSPICIOUS_SAND, SLIMED_SUSPICIOUS_SAND, SLIMED_MOIST_SUSPICIOUS_SAND,
            SLIMED_WET_SUSPICIOUS_SAND, SLIMED_SOAKED_SUSPICIOUS_SAND);
        return blocks.toArray(Block[]::new);
    }
}
