package toni.randomenchantfix.mixin;

import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.randomenchantfix.EnchantFilter;

import java.util.List;

@Mixin(EnchantmentHelper.class)
public class EnchantmentHelperMixin {
    // Used by enchant_randomly / enchant_with_levels loot functions, the enchanting table and mob equipment.
    @Inject(method = "selectEnchantment", at = @At("RETURN"), cancellable = true)
    private static void randomenchantfix$filter(CallbackInfoReturnable<List<EnchantmentInstance>> cir) {
        List<EnchantmentInstance> list = cir.getReturnValue();
        List<EnchantmentInstance> filtered = EnchantFilter.filter(list);
        if (filtered != list) cir.setReturnValue(filtered);
    }
}
