package com.cavernas;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;

public class EspreitadorPai extends Espreitador {
    private boolean invocou;

    public EspreitadorPai(EntityType<? extends EspreitadorPai> type, Level level) { super(type, level); }

    @Override protected void customServerAiStep() {
        super.customServerAiStep();
        if (invocou || getTarget() == null || !(level() instanceof ServerLevel server)) return;
        invocou = true;
        for (int i = 0; i < 2; i++) {
            Espreitador filho = Cavernas.FILHOTE.get().create(server);
            if (filho == null) continue;
            filho.moveTo(getX() + (i == 0 ? -1.5 : 1.5), getY(), getZ(), getYRot(), 0);
            if (!server.noCollision(filho)) filho.moveTo(getX(), getY(), getZ(), getYRot(), 0);
            filho.finalizeSpawn(server, server.getCurrentDifficultyAt(blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            filho.setTarget(getTarget());
            server.addFreshEntity(filho);
        }
        playSound(SoundEvents.EVOKER_CAST_SPELL, 1F, 0.6F);
    }

    @Override public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Invocou", invocou);
    }

    @Override public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        invocou = tag.getBoolean("Invocou");
    }
}
