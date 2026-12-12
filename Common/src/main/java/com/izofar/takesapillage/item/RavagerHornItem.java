package com.izofar.takesapillage.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Instrument;
import net.minecraft.world.item.InstrumentItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;

public class RavagerHornItem extends InstrumentItem {

    public RavagerHornItem(Item.Properties properties, TagKey<Instrument> instruments) {
        super(properties, instruments);
    }

    /** The horn is single use: it breaks once the toot ends, whether it is released early or held to the end. */
    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int remainingTicks) {
        breakHorn(stack, livingEntity);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        breakHorn(stack, livingEntity);
        return stack;
    }

    private static void breakHorn(ItemStack stack, LivingEntity livingEntity) {
        stack.hurtAndBreak(1, livingEntity, entity -> entity.broadcastBreakEvent(entity.getUsedItemHand()));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> result = super.use(world, player, hand);
        if (result.getResult().consumesAction() && world instanceof ServerLevel level) {
            incrementBadOmen(level, player);
        }
        return result;
    }

    /** Each toot raises Bad Omen by one level, up to V; nothing happens while raids are disabled. */
    private static void incrementBadOmen(ServerLevel level, Player player) {
        if (level.getGameRules().getBoolean(GameRules.RULE_DISABLE_RAIDS)) {
            return;
        }
        MobEffectInstance badOmen = player.getEffect(MobEffects.BAD_OMEN);
        int amplifier = 0;
        if (badOmen != null) {
            amplifier = Mth.clamp(badOmen.getAmplifier() + 1, 0, 4);
            player.removeEffectNoUpdate(MobEffects.BAD_OMEN);
        }
        player.addEffect(new MobEffectInstance(MobEffects.BAD_OMEN, 120000, amplifier, false, false, true));
    }
}
