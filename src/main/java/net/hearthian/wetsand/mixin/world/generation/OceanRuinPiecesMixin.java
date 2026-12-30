// Adapted by JustHari01 for Minecraft 1.21.1 on 2026-12-30 under GPLv3.
package net.hearthian.wetsand.mixin.world.generation;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.structure.OceanRuinGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import static net.hearthian.wetsand.utils.initializer.SOAKED_SAND;
import static net.hearthian.wetsand.utils.initializer.SOAKED_SUSPICIOUS_SAND;

@Mixin(OceanRuinGenerator.class)
public class OceanRuinPiecesMixin {
    @ModifyArg(method="createArchaeologyStructureProcessor", at=@At(value="INVOKE", target="Lnet/minecraft/structure/processor/StructureProcessorRule;<init>(Lnet/minecraft/structure/rule/RuleTest;Lnet/minecraft/structure/rule/RuleTest;Lnet/minecraft/structure/rule/PosRuleTest;Lnet/minecraft/block/BlockState;Lnet/minecraft/structure/rule/blockentity/RuleBlockEntityModifier;)V"), index=3)
    private static BlockState archyRuleProcessorMixin2(BlockState outputState) {
        if (outputState.getBlock().equals(Blocks.SUSPICIOUS_SAND)) {
            return SOAKED_SUSPICIOUS_SAND.getDefaultState();
        }

        return outputState;
    }
}

