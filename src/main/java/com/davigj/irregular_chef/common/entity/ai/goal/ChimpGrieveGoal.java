package com.davigj.irregular_chef.common.entity.ai.goal;

import com.davigj.irregular_chef.common.block.StewedChimpHeadBlock;
import com.teamabnormals.neapolitan.common.entity.animal.Chimpanzee;
import com.teamabnormals.neapolitan.common.entity.util.ChimpanzeeAction;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.level.LevelReader;

import java.util.EnumSet;

public class ChimpGrieveGoal extends MoveToBlockGoal {
    private final Chimpanzee chimp;
    private int cryTimer;
    private BlockPos headPos;
    private int ticksWaited;

    public ChimpGrieveGoal(Chimpanzee chimp, double speed) {
        super(chimp, speed, 6);
        this.chimp = chimp;
        this.setFlags(EnumSet.of(Flag.LOOK, Flag.MOVE));
    }

    public boolean canUse() {
        if (!this.chimp.isDoingAction(new ChimpanzeeAction[]{ChimpanzeeAction.DEFAULT})) {
            return false;
        } else if (!this.chimp.getNavigation().isDone()) {
            return false;
        } else if (this.chimp.getRandom().nextInt(600) == 0) {
            return this.findNearestBlock();
        } else {
            return false;
        }
    }

    public void start() {
        super.start();
        this.ticksWaited = 0;
        this.cryTimer = this.adjustedTickDelay(60 + this.chimp.getRandom().nextInt(40));
    }

    public void stop() {
        this.chimp.setDefaultAction();
        super.stop();
    }

    public boolean canContinueToUse() {
        return this.cryTimer > 0 && super.canContinueToUse();
    }

    public void tick() {
        super.tick();
        if (this.isReachedTarget()) {
            this.chimp.getNavigation().stop();
            if (this.ticksWaited >= 60) {
                this.onReachedTarget();
            } else {
                if (ticksWaited > 20) {
                    this.chimp.getLookControl().setLookAt((double) this.headPos.getX() + (double) 0.5F,
                            (double) this.headPos.getY() + (double) 0.5F, (double) this.headPos.getZ() + (double) 0.5F,
                            (float) (this.chimp.getMaxHeadYRot() + 20), (float) this.chimp.getMaxHeadXRot());
                    this.chimp.setSitting(true);
                }
                ++this.ticksWaited;
            }
        }
    }

    protected void onReachedTarget() {
        this.mob.getLookControl().setLookAt(this.headPos.getX() + 0.5, this.headPos.getY() + 0.5, this.headPos.getZ() + 0.5);
        if (this.chimp.getNavigation().isDone() && this.chimp.getAction().canBeInterrupted()) {
            this.chimp.setAction(ChimpanzeeAction.CRYING);
            --this.cryTimer;
        }
    }

    @Override
    protected boolean isValidTarget(LevelReader level, BlockPos pos) {
        return level.isEmptyBlock(pos.above()) && level.isEmptyBlock(pos.above().above()) && level.getBlockState(pos).isSolid();
    }

    protected boolean findNearestBlock() {
        int i = 6;
        int j = 6;
        BlockPos blockpos = this.mob.blockPosition();
        BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

        for (int k = this.verticalSearchStart; k <= j; k = k > 0 ? -k : 1 - k) {
            for (int l = 0; l < i; ++l) {
                for (int i1 = 0; i1 <= l; i1 = i1 > 0 ? -i1 : 1 - i1) {
                    for (int j1 = i1 < l && i1 > -l ? l : 0; j1 <= l; j1 = j1 > 0 ? -j1 : 1 - j1) {
                        mutable.setWithOffset(blockpos, i1, k - 1, j1);
                        if (this.mob.isWithinRestriction(mutable) && this.mob.level().getBlockState(mutable.above()).getBlock() instanceof StewedChimpHeadBlock) {
                            BlockPos.MutableBlockPos nextMutable = new BlockPos.MutableBlockPos();
                            for (int x = -3; x <= 3; x++) {
                                for (int z = -3; z <= 3; z++) {
                                    for (int y = -1; y <= 1; y++) {
                                        nextMutable.setWithOffset(mutable, x, y, z);
                                        double distance = Math.sqrt(mutable.distSqr(nextMutable));
                                        if (distance >= 2.0D && distance <= 3.5D
                                                && this.mob.isWithinRestriction(nextMutable)
                                                && isValidTarget(this.mob.level(), nextMutable)) {
                                            this.headPos = mutable.immutable();
                                            this.blockPos = nextMutable.immutable();
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}