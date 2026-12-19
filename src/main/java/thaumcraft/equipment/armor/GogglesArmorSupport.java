package thaumcraft.equipment.armor;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import thaumcraft.alchemy.CrucibleBlockEntity;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.IAspectContainer;
import thaumcraft.api.items.IGoggles;
import thaumcraft.api.items.IRevealer;

import javax.annotation.Nullable;

/** Original hand/armor/accessory search; Goggles and Revealer keep distinct offhand rules. */
public final class GogglesArmorSupport {
    private GogglesArmorSupport() {}

    /** Read the synced crucible contents without exposing it to essentia transfer APIs. */
    @Nullable public static AspectList containerAspects(@Nullable BlockEntity blockEntity) {
        AspectList aspects;
        if (blockEntity instanceof CrucibleBlockEntity crucible) aspects = crucible.aspects();
        else if (blockEntity instanceof IAspectContainer holder) aspects = holder.getAspects();
        else return null;
        return aspects == null || aspects.size() == 0 ? null : aspects;
    }

    public static boolean hasGoggles(Player player) {
        if (player == null) return false;
        if (popups(player.getMainHandItem(), player)) return true;
        for (ItemStack stack : player.getArmorSlots()) if (popups(stack, player)) return true;
        for (ItemStack stack : thaumcraft.equipment.accessories.AccessoriesSupport.equipped(player)) if (popups(stack,player)) return true;
        // EntityUtils.hasGoggles deliberately does not inspect the offhand.
        return false;
    }

    private static boolean popups(ItemStack stack, Player player) {
        return !stack.isEmpty() && stack.getItem() instanceof IGoggles goggles && goggles.showIngamePopups(stack, player);
    }

    public static boolean hasRevealer(Player player) {
        if (player == null) return false;
        if (reveals(player.getMainHandItem(), player) || reveals(player.getOffhandItem(), player)) return true;
        for (ItemStack stack : player.getArmorSlots()) if (reveals(stack, player)) return true;
        for (ItemStack stack : thaumcraft.equipment.accessories.AccessoriesSupport.equipped(player)) if (reveals(stack,player)) return true;
        return false;
    }

    private static boolean reveals(ItemStack stack, Player player) {
        return !stack.isEmpty() && stack.getItem() instanceof IRevealer revealer && revealer.showNodes(stack, player);
    }
}
