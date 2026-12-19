package thaumcraft.test;

import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import thaumcraft.alchemy.AlchemyModule;
import thaumcraft.alchemy.CrucibleBlockEntity;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.equipment.armor.GogglesArmorSupport;

@GameTestHolder("thaumcraft")
@PrefixGameTestTemplate(false)
public final class CrucibleGogglesGameTests {
    @GameTest(template = "empty")
    public static void gogglesReadSyncedCrucibleContentsAndHideAfterEmptying(GameTestHelper helper) {
        BlockPos pos = helper.absolutePos(new BlockPos(1, 1, 1));
        var state = AlchemyModule.CRUCIBLE.get().defaultBlockState();
        var level = helper.getLevel();
        level.setBlockAndUpdate(pos, state);
        var crucible = (CrucibleBlockEntity) level.getBlockEntity(pos);

        CompoundTag contents = new CompoundTag();
        contents.putInt("Water", 1000);
        new AspectList().add(Aspect.AIR, 12).add(Aspect.FIRE, 4).writeToNBT(contents);
        crucible.load(contents);

        var receiver = new CrucibleBlockEntity(pos, state);
        receiver.load(crucible.getUpdateTag());
        var shown = GogglesArmorSupport.containerAspects(receiver);
        helper.assertTrue(shown != null && shown.size() == 2
                        && shown.getAmount(Aspect.AIR) == 12 && shown.getAmount(Aspect.FIRE) == 4,
                "Goggles did not expose the two synced crucible contents");
        shown.add(Aspect.AIR, 10);
        helper.assertTrue(receiver.aspects().getAmount(Aspect.AIR) == 12,
                "Reading the goggles popup exposed a mutable crucible store");

        crucible.empty();
        receiver.load(crucible.getUpdateTag());
        helper.assertTrue(receiver.water() == 0 && GogglesArmorSupport.containerAspects(receiver) == null,
                "Goggles still show aspects after the crucible has been emptied");
        helper.succeed();
    }
}
