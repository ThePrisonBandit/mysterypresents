package me.theprisonbandit.mysterypresents.client.custom;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType; // Correct for 1.21.1
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class MysteryPresentBase extends Block {

    private static final Random random = new Random();

    // ==============================================================================================
    // 1. RARITY ENUM (Settings)
    // ==============================================================================================
    public enum Rarity {
        COMMON(50f, ChatFormatting.WHITE,
                Items.COBBLESTONE, Items.OAK_PLANKS, Items.SAND, Items.GRAVEL, Items.WHEAT_SEEDS),

        UNCOMMON(30f, ChatFormatting.GREEN,
                Items.COAL, Items.BREAD, Items.COOKED_BEEF, Items.OAK_LOG, Items.COPPER_INGOT),

        RARE(15f, ChatFormatting.AQUA,
                Items.LAPIS_LAZULI, Items.REDSTONE, Items.QUARTZ, Items.SLIME_BALL, Items.TNT),

        EPIC(4f, ChatFormatting.LIGHT_PURPLE,
                Items.EMERALD, Items.BLAZE_ROD, Items.ENDER_PEARL, Items.GHAST_TEAR, Items.GOLDEN_APPLE),

        LEGENDARY(0.9f, ChatFormatting.GOLD,
                Items.TRIDENT, Items.TOTEM_OF_UNDYING, Items.ENCHANTED_GOLDEN_APPLE, Items.SHULKER_BOX),

        MYTHIC(0.1f, ChatFormatting.RED,
                Items.BEACON, Items.DRAGON_EGG, Items.ELYTRA);

        public final float chance;
        public final ChatFormatting color;
        private final List<Item> lootTable;

        Rarity(float chance, ChatFormatting color, Item... items) {
            this.chance = chance;
            this.color = color;
            this.lootTable = Arrays.asList(items);
        }

        public ItemStack getRandomReward() {
            return new ItemStack(lootTable.get(random.nextInt(lootTable.size())));
        }
    }

    // ==============================================================================================
    // 2. BLOCK LOGIC
    // ==============================================================================================

    public MysteryPresentBase(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide()) {
            level.playSound(null, pos, SoundEvents.LIGHTNING_BOLT_IMPACT, SoundSource.BLOCKS, 0.5f, 1.2f);
            level.playSound(null, pos, SoundEvents.FIREWORK_ROCKET_TWINKLE, SoundSource.BLOCKS, 1.0f, 1.2f);

            // 70% Good Luck, 30% Bad Luck
            if (random.nextFloat() * 100 < 70) {
                handleGoodLuck(level, pos, player);
            } else {
                handleBadLuck(level, pos, player);
            }

            level.removeBlock(pos, false);

            if (level instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.WITCH, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 20, 0.5, 0.5, 0.5, 0.1);
            }
        }
        return InteractionResult.SUCCESS;
    }

    private void handleGoodLuck(Level level, BlockPos pos, Player player) {
        Rarity hitRarity = rollRarity();
        ItemStack reward = hitRarity.getRandomReward();

        player.displayClientMessage(
                Component.literal("You unwrapped a " + hitRarity.name() + " gift!")
                        .withStyle(hitRarity.color, ChatFormatting.BOLD),
                true
        );

        ItemEntity entity = new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, reward);
        entity.setDeltaMovement(0, 0.4, 0);
        level.addFreshEntity(entity);
    }

    // ==============================================================================================
    // 3. UPDATED BAD LUCK LOGIC
    // ==============================================================================================
    private void handleBadLuck(Level level, BlockPos pos, Player player) {
        player.displayClientMessage(Component.literal("The box was empty... and angry.").withStyle(ChatFormatting.RED), true);

        int event = random.nextInt(7); // 0 to 6

        switch (event) {
            case 0: // Just Coal
                ItemEntity coal = new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, new ItemStack(Items.COAL));
                level.addFreshEntity(coal);
                break;

            case 1: // Angry Bees
                for (int i = 0; i < 4; i++) {
                    Bee bee = EntityType.BEE.create(level);
                    if (bee != null) {
                        bee.setPos(pos.getX(), pos.getY() + 1, pos.getZ());
                        bee.setPersistentAngerTarget(player.getUUID());
                        bee.setRemainingPersistentAngerTime(500);
                        level.addFreshEntity(bee);
                    }
                }
                break;

            case 2: // Rain of Poison Arrows
                for (int i = 0; i < 10; i++) {
                    Arrow arrow = new Arrow(EntityType.ARROW, level);
                    // Random pos within 5 blocks
                    double x = pos.getX() + (random.nextDouble() * 10 - 5);
                    double z = pos.getZ() + (random.nextDouble() * 10 - 5);
                    arrow.setPos(x, pos.getY() + 10, z); // 10 blocks up
                    arrow.setDeltaMovement(0, -1.5, 0); // Shoot down
                    arrow.addEffect(new MobEffectInstance(MobEffects.POISON, 200, 0)); // Fire effect
                    level.addFreshEntity(arrow);
                }
                break;

            case 3: // Zombie Horde
                for (int i = 0; i < 6; i++) {
                    Zombie zombie = EntityType.ZOMBIE.create(level);
                    if (zombie != null) {
                        zombie.setPos(pos.getX() + (random.nextDouble() * 4 - 2), pos.getY(), pos.getZ() + (random.nextDouble() * 4 - 2));
                        zombie.setTarget(player); // Target player immediately
                        level.addFreshEntity(zombie);
                    }
                }
                break;

            case 4: // Frostbite Snowballs
                player.setTicksFrozen(300); // 15 seconds of freezing
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 1)); // Slowness
                for (int i = 0; i < 8; i++) {
                    Snowball snowball = new Snowball(EntityType.SNOWBALL, level);
                    snowball.setPos(pos.getX() + (random.nextDouble() * 6 - 3), pos.getY() + 4, pos.getZ() + (random.nextDouble() * 6 - 3));
                    Vec3 aim = player.position().subtract(snowball.position()).normalize();
                    snowball.setDeltaMovement(aim);
                    level.addFreshEntity(snowball);
                }
                break;

            case 5: // Teleport to Nether
                if (player instanceof ServerPlayer serverPlayer) {
                    ServerLevel nether = serverPlayer.server.getLevel(Level.NETHER);
                    if (nether != null && serverPlayer.level() != nether) {
                        // Simple dimension change (might need safety checks in real gameplay)
                        serverPlayer.changeDimension(new DimensionTransition(nether, serverPlayer, DimensionTransition.PLAY_PORTAL_SOUND));
                        player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 600, 0)); // Safety buffer
                    } else {
                        // Already in nether? Explode instead.
                        level.explode(null, pos.getX(), pos.getY(), pos.getZ(), 2.0f, Level.ExplosionInteraction.BLOCK);
                    }
                }
                break;

            case 6: // Lake of Lava
                BlockPos playerPos = player.blockPosition();
                // Create a 3x3 pool
                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        BlockPos target = playerPos.offset(x, -1, z); // Below feet
                        // Don't replace unbreakable blocks
                        if (level.getBlockState(target).getDestroySpeed(level, target) >= 0) {
                            level.setBlock(target, Blocks.LAVA.defaultBlockState(), 3);
                        }
                    }
                }
                break;
        }
    }

    private Rarity rollRarity() {
        float roll = random.nextFloat() * 100;

        if (roll < Rarity.MYTHIC.chance) return Rarity.MYTHIC;
        if (roll < Rarity.LEGENDARY.chance) return Rarity.LEGENDARY;
        if (roll < Rarity.EPIC.chance) return Rarity.EPIC;
        if (roll < Rarity.RARE.chance) return Rarity.RARE;
        if (roll < Rarity.UNCOMMON.chance) return Rarity.UNCOMMON;
        return Rarity.COMMON;
    }
}