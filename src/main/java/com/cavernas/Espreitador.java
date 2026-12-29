package com.cavernas;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.Blocks;

public class Espreitador extends Monster {
    public Espreitador(EntityType<? extends Espreitador> type, Level level) { super(type, level); }

    public static AttributeSupplier.Builder atributos(double vida, double dano, double velocidade) {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, vida).add(Attributes.ATTACK_DAMAGE, dano)
            .add(Attributes.MOVEMENT_SPEED, velocidade).add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.1D, false));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8F));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public static boolean podeNascer(EntityType<? extends Monster> type, ServerLevelAccessor level, MobSpawnType motivo, BlockPos pos, RandomSource random) {
        return level.getBlockState(pos.below()).is(Blocks.DEEPSLATE)
            && Monster.checkMonsterSpawnRules(type, level, motivo, pos, random);
    }
}
