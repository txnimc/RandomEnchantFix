package toni.randomenchantfix.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.apache.logging.log4j.LogManager;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * {@code EnchantmentHelper.buildEnchantmentList}: every {@code return list} becomes
 * {@code return EnchantFilter.filter(list)}. Used by enchant_with_levels loot, the enchanting table and mob equipment.
 */
public final class EnchantmentHelperTransformer implements IClassTransformer {
    private static final String TARGET = "net.minecraft.enchantment.EnchantmentHelper";
    private static final String DESCRIPTOR = "(Ljava/util/Random;Lnet/minecraft/item/ItemStack;IZ)Ljava/util/List;";

    @Override
    public byte[] transform(String name, String transformedName, byte[] bytes) {
        if (bytes == null || !TARGET.equals(transformedName)) return bytes;

        ClassNode node = new ClassNode();
        new ClassReader(bytes).accept(node, 0);
        int changed = 0;
        for (MethodNode method : node.methods) {
            if (!method.desc.equals(DESCRIPTOR) || !method.name.equals("func_77513_b") && !method.name.equals("buildEnchantmentList")) continue;

            for (AbstractInsnNode insn : method.instructions.toArray()) {
                if (insn.getOpcode() != Opcodes.ARETURN) continue;
                method.instructions.insertBefore(insn, new MethodInsnNode(Opcodes.INVOKESTATIC,
                    "toni/randomenchantfix/EnchantFilter", "filter", "(Ljava/util/List;)Ljava/util/List;", false));
                changed++;
            }
        }
        if (changed == 0) {
            LogManager.getLogger("Random Enchant Fix").error("buildEnchantmentList was not found: enchantments are not filtered");
            return bytes;
        }

        ClassWriter writer = new ClassWriter(0);
        node.accept(writer);
        return writer.toByteArray();
    }
}
