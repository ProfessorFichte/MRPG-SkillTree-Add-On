package com.mrpgc_skill_tree.effect;

import com.mrpgc_skill_tree.skills.MrpgSkillSounds;
import net.fabric_extras.ranged_weapon.api.EntityAttributes_RangedWeapon;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.util.Identifier;
import com.mrpg_lib.compat.spell_power.MoreSpellSchools;
import com.mrpg_lib.entity.attribute.MRPGCEntityAttributes;
import net.spell_engine.rpg_series.config.AttributeModifier;
import net.spell_engine.rpg_series.config.ConfigFile;
import net.spell_engine.rpg_series.config.EffectConfig;
import net.spell_engine.api.effect.*;
import net.spell_engine.api.entity.SpellEngineAttributes;
import net.spell_engine.api.event.CombatEvents;
import net.spell_engine.api.spell.event.SpellEvents;
import net.spell_power.api.SpellPower;
import net.spell_power.api.SpellPowerMechanics;
import net.spell_power.api.SpellSchools;
import net.spell_power.api.statuseffects.SpellVulnerabilityStatusEffect;

import java.util.ArrayList;
import java.util.List;

import static com.mrpgc_skill_tree.MRPGCSkillTreeAddOn.MOD_ID;

public class MrpgSkillEffects {
    public static final List<Effects.Entry> entries = new ArrayList<>();
    private static Effects.Entry add(Effects.Entry entry) {
        entries.add(entry);
        return entry;
    }

    /// AIR WIZARD EFFECTS
    public static Effects.Entry IMPETUS = add(new Effects.Entry(Identifier.of(MOD_ID, "impetus"),
            "Impetus",
            "Increases Spell Haste.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.AIR.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellPowerMechanics.HASTE.id,
                                    0.05F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static final float EYE_OF_THE_STORM_CRIT_CHANCE = 0.075F;
    public static Effects.Entry EYE_OF_THE_STORM = add(new Effects.Entry(Identifier.of(MOD_ID, "eye_of_the_storm"),
            "Eye of the Storm",
            "Increased air spell critical chance.",
            new SpellVulnerabilityStatusEffect(StatusEffectCategory.HARMFUL, MoreSpellSchools.AIR.color)
                    .setVulnerability(MoreSpellSchools.AIR, new SpellPower.Vulnerability(0, EYE_OF_THE_STORM_CRIT_CHANCE, 0))
            ,
            new EffectConfig(
                    List.of(
                    )
            )
    ));
    public static Effects.Entry TAILWIND = add(new Effects.Entry(Identifier.of(MOD_ID, "tailwind"),
            "Tailwind",
            "Increases Movement Speed.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.AIR.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry AIR_BUBBLE = add(new Effects.Entry(Identifier.of(MOD_ID, "air_bubble"),
            "Air Bubble",
            "Absorbs damage.",
            new AbsorptionEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.AIR.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MAX_ABSORPTION.getIdAsString(),
                                    2,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            )
                    )
            )
    ));
    public static Effects.Entry STRONGWIND = add(new Effects.Entry(Identifier.of(MOD_ID, "strongwind"),
            "Strongwind",
            "Summons a twister.",
            new TickingStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.AIR.color).interval(10),
            new EffectConfig(
                    List.of()
            )
    ));
    /// EARTH WIZARD EFFECTS
    public static Effects.Entry EARTH_BENDER = add(new Effects.Entry(Identifier.of(MOD_ID, "earth_bender"),
            "Earth Bender",
            "Increases earth spell power.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.EARTH.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    MoreSpellSchools.EARTH.id,
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry OBSIDIAN_SKIN = add(new Effects.Entry(Identifier.of(MOD_ID, "obsidian_skin"),
            "Obsidian Skin",
            "Protects you from the incoming attack",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.EARTH.color),
            new EffectConfig(
                    List.of(
                    )
            )
    ));
    public static Effects.Entry DRIPSTONE_OBSTACLES = add(new Effects.Entry(Identifier.of(MOD_ID, "dripstone_obstacles"),
            "Dripstone Obstacles",
            "Decreased movement speed.",
            new CustomStatusEffect(StatusEffectCategory.HARMFUL, MoreSpellSchools.EARTH.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    -0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry CONCUSSION = add(new Effects.Entry(Identifier.of(MOD_ID, "concussion"),
            "Concussion",
            "Decreased attack damage, ranged damage & spell power.",
            new CustomStatusEffect(StatusEffectCategory.HARMFUL, MoreSpellSchools.EARTH.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_DAMAGE.getIdAsString(),
                                    -0.3F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes_RangedWeapon.DAMAGE.id,
                                    -0.3F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellSchools.GENERIC.id,
                                    -0.3F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )

                    )
            )
    ));
    public static Effects.Entry DIFFICULT_TERRAIN = add(new Effects.Entry(Identifier.of(MOD_ID, "difficult_terrain"),
            "Difficult Terrain",
            "Reduces Movement Speed",
            new CustomStatusEffect(StatusEffectCategory.HARMFUL, MoreSpellSchools.EARTH.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    -0.3F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry SEISMIC_ENTRY = add(new Effects.Entry(Identifier.of(MOD_ID, "seismic_entry"),
            "Seismic Entry",
            "Deals damage and knocks targets up.",
            new TickingStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.EARTH.color).interval(10),
            new EffectConfig(
                    List.of()
            )
    ));
    public static Effects.Entry STONE_HEART = add(new Effects.Entry(Identifier.of(MOD_ID, "stone_heart"),
            "Stone Heart",
            "Absorbs damage.",
            new AbsorptionEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.EARTH.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MAX_ABSORPTION.getIdAsString(),
                                    2,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            )
                    )
            )
    ));
    public static Effects.Entry EARTHEN_BLESSING = add(new Effects.Entry(Identifier.of(MOD_ID, "earthen_blessing"),
            "Earthen Blessing",
            "Increases Armor.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.EARTH.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ARMOR.getIdAsString(),
                                    0.5F,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            )
                    )
            )
    ));
    /// WATER WIZARD EFFECTS
    public static Effects.Entry PERSISTENT_BUBBLES = add(new Effects.Entry(Identifier.of(MOD_ID, "persistent_bubbles"),
            "Persistent Bubbles",
            "Decreased movement & attack speed.",
            new CustomStatusEffect(StatusEffectCategory.HARMFUL, MoreSpellSchools.WATER.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    -0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_SPEED.getIdAsString(),
                                    -0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry SCALD = add(new Effects.Entry(Identifier.of(MOD_ID, "scald"),
            "Scald",
            "Decreased spell power, attack damage & ranged weapon damage.",
            new CustomStatusEffect(StatusEffectCategory.HARMFUL, MoreSpellSchools.WATER.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellSchools.GENERIC.id,
                                    -0.10F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_DAMAGE.getIdAsString(),
                                    -0.10F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes_RangedWeapon.DAMAGE.id,
                                    -0.10F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry HYDRO_BOOST = add(new Effects.Entry(Identifier.of(MOD_ID, "hydro_boost"),
            "Hydro Boost",
            "Increased movement speed.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.WATER.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    0.35F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry BUBBLE_SHIELD = add(new Effects.Entry(Identifier.of(MOD_ID, "bubble_shield"),
            "Bubble Shield",
            "Absorbs damage.",
            new AbsorptionEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.WATER.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MAX_ABSORPTION.getIdAsString(),
                                    2,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            )
                    )
            )
    ));
    public static Effects.Entry HYDRATION = add(new Effects.Entry(Identifier.of(MOD_ID, "hydration"),
            "Hydration",
            "Regenerates health overtime.",
            new RegenerationStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.WATER.color),
            new EffectConfig(
                    List.of(
                    )
            )
    ));
    public static Effects.Entry SPLASHDOWN = add(new Effects.Entry(Identifier.of(MOD_ID, "splashdown"),
            "Splashdown",
            "Knocks targets back.",
            new TickingStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.WATER.color).interval(3),
            new EffectConfig(
                    List.of()
            )
    ));
    public static Effects.Entry CALMING_FLOW = add(new Effects.Entry(Identifier.of(MOD_ID, "calming_flow"),
            "Calming Flow",
            "Decreases Active Cooldowns of Water Spells",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.WATER.color),
            new EffectConfig(
                    List.of(
                    )
            )
    ));
    public static Effects.Entry TORRENT = add(new Effects.Entry(Identifier.of(MOD_ID, "torrent"),
            "Torrent",
            "Increases Water Spell Power and Spell Critical Chance",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, MoreSpellSchools.WATER.color),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    MoreSpellSchools.WATER.id,
                                    0.3F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellPowerMechanics.CRITICAL_CHANCE.id,
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellPowerMechanics.HASTE.id,
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )

                    )
            )
    ));
    /// BERSERKER EFFECTS
    public static Effects.Entry BLIND_WITH_RAGE = add(new Effects.Entry(Identifier.of(MOD_ID, "blind_with_rage"),
            "Blind with Rage",
            "Reduces Damage Taken",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellEngineAttributes.DAMAGE_TAKEN.id.toString(),
                                    -0.15F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry BLOODFLOW = add(new Effects.Entry(Identifier.of(MOD_ID, "bloodflow"),
            "Bloodflow",
            "Increased Attack Damage",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_DAMAGE.getIdAsString(),
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry NORSE_WARMONGER = add(new Effects.Entry(Identifier.of(MOD_ID, "norse_warmonger"),
            "Norse Warmonger",
            "Increased Attack Damage",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_DAMAGE.getIdAsString(),
                                    0.25F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry RECKLESS_RAGE = add(new Effects.Entry(Identifier.of(MOD_ID, "reckless_rage"),
            "Reckless Rage",
            "Absorbs damage.",
            new AbsorptionEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MAX_ABSORPTION.getIdAsString(),
                                    2,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            )
                    )
            )
    ));
    public static Effects.Entry SPINNING_SLASH = add(new Effects.Entry(Identifier.of(MOD_ID, "spinning_slash"),
            "Spinning Slash",
            "Damaging nearby enemies.",
            new TickingStatusEffect(StatusEffectCategory.BENEFICIAL, 0x99ccff).interval(3),
            new EffectConfig(
                    List.of()
            )
    ));
    public static Effects.Entry BURST_OF_AGGRESSION= add(new Effects.Entry(Identifier.of(MOD_ID, "burst_of_aggression"),
            "Burst of Aggression",
            "Increased Movement Speed",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    0.15F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    MRPGCEntityAttributes.RAGE_MODIFIER.getIdAsString(),
                                    0.15F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )

                    )
            )
    ));
    public static Effects.Entry RAGNAROK = add(new Effects.Entry(Identifier.of(MOD_ID, "ragnarok"),
            "Ragnarok",
            "Increased Movement Speed and immune to harmful effects.",
            new RemoveHarmfulEffectsWhenAppliedStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    0.3F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    MRPGCEntityAttributes.TENACITY.getIdAsString(),
                                    1.0F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry UNDYING_RAGE = add(new Effects.Entry(Identifier.of(MOD_ID, "undying_rage"),
            "Undying Rage",
            "Reduces damage taken.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellEngineAttributes.DAMAGE_TAKEN.id,
                                    -1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    /// FORCEMASTER EFFECTS
    public static Effects.Entry PUMPED_UP = add(new Effects.Entry(Identifier.of(MOD_ID, "pumped_up"),
            "Pumped Up",
            "Increased Attack Damage",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_DAMAGE.getIdAsString(),
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry FORCE_RELEASE = add(new Effects.Entry(Identifier.of(MOD_ID, "force_release"),
            "Force Release",
            "Increased Spell Haste & Spell Crit Chance",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellPowerMechanics.HASTE.id.toString(),
                                    0.02F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellPowerMechanics.CRITICAL_CHANCE.id.toString(),
                                    0.02F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry FLYING_FISTS = add(new Effects.Entry(Identifier.of(MOD_ID, "flying_fists"),
            "Flying Fists",
            "Increased Attack Speed",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_SPEED.getIdAsString(),
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry SURYS_TENACITY = add(new Effects.Entry(Identifier.of(MOD_ID, "surys_tenacity"),
            "Sury's Tenacity",
            "Increased Attack and Movement Speed, immune to harmful effects, but can't cast spells.",
            new RemoveHarmfulEffectsWhenAppliedStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_SPEED.getIdAsString(),
                                    0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    MRPGCEntityAttributes.TENACITY.getIdAsString(),
                                    1.0F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry SURYS_GRACE= add(new Effects.Entry(Identifier.of(MOD_ID, "surys_grace"),
            "Sury's Grace",
            "Increased Arcane Spell Power, Spell Haste & Spell Critical Damage",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellSchools.ARCANE.id.toString(),
                                    0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellPowerMechanics.HASTE.id.toString(),
                                    0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    /// DEADEYE EFFECTS
    public static Effects.Entry LEAPING_SWIFTNESS = add(new Effects.Entry(Identifier.of(MOD_ID, "leaping_swiftness"),
            "Leaping Swiftness",
            "Increased Movement Speed",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    0.15F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry SMOKE_BOMB = add(new Effects.Entry(Identifier.of(MOD_ID, "smoke_bomb"),
            "Smoke Bomb",
            "Reduced Movement speed",
            new CustomStatusEffect(StatusEffectCategory.HARMFUL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    -0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry CAMOUFLAGED = add(new Effects.Entry(Identifier.of(MOD_ID, "camouflaged"),
            "Camouflaged",
            "Increased Evasion",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellEngineAttributes.EVASION_CHANCE.id.toString(),
                                    0.25F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry SHADOWS_REFUGE = add(new Effects.Entry(Identifier.of(MOD_ID, "shadows_refuge"),
            "Shadow's Refuge",
            "Gain Stealth.",
            new ShadowsRefugeStatusEffect(StatusEffectCategory.BENEFICIAL, 0x99ccff),
            new EffectConfig(
                    List.of()
            )
    ));
    /// TUNDRA HUNTER EFFECTS
    public static Effects.Entry HUNTING_INSTINCTS = add(new Effects.Entry(Identifier.of(MOD_ID, "hunting_instincts"),
            "Hunting Instincts",
            "Increased Frost Spell Power and Ranged Damage",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellSchools.FROST.id,
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes_RangedWeapon.DAMAGE.id,
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )

                    )
            )
    ));
    public static Effects.Entry FIELD_ADVANTAGE = add(new Effects.Entry(Identifier.of(MOD_ID, "field_advantage"),
            "Field Advantage",
            "Increased Ranged Haste and reduced incoming damage.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes_RangedWeapon.HASTE.id,
                                    0.15F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellEngineAttributes.DAMAGE_TAKEN.id.toString(),
                                    -0.15F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
                            )
                    )
            )
    ));
    public static Effects.Entry WINTERS_CLOAK = add(new Effects.Entry(Identifier.of(MOD_ID, "winters_cloak"),
            "Winters Cloak",
            "Absorbs damage.",
            new AbsorptionEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MAX_ABSORPTION.getIdAsString(),
                                    2,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            )
                    )
            )
    ));
    public static Effects.Entry HUNTING_FEVER = add(new Effects.Entry(Identifier.of(MOD_ID, "hunting_fever"),
            "Hunting Fever",
            "Increased Movement Speed and Ranged Haste",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes_RangedWeapon.HASTE.id.toString(),
                                    0.2F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry TERRAIN_MASTERY = add(new Effects.Entry(Identifier.of(MOD_ID, "terrain_mastery"),
            "Terrain Mastery",
            "Immune to harmful effects.",
            new RemoveHarmfulEffectsWhenAppliedStatusEffect(StatusEffectCategory.BENEFICIAL, 0x99ccff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    MRPGCEntityAttributes.TENACITY.getIdAsString(),
                                    1.0F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ))
            )
    ));
    /// WAR ARCHER EFFECTS
    public static Effects.Entry CHARGE_FROM_THE_FLAMES = add(new Effects.Entry(Identifier.of(MOD_ID, "charge_from_the_flames"),
            "Charge from the Flames",
            "Increased Spell Power, Ranged Attack & Attack Damage",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellSchools.GENERIC.id.toString(),
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_DAMAGE.getIdAsString(),
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes_RangedWeapon.DAMAGE.id.toString(),
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry TOWER_PROTECTOR = add(new Effects.Entry(Identifier.of(MOD_ID, "tower_protector"),
            "Tower's Watch",
            "Increased Armor and Knockback Resistance",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ARMOR.getIdAsString(),
                                    0.5F,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            ),
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE.getIdAsString(),
                                    0.2F,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            )
                    )
            )
    ));
    public static Effects.Entry LAST_STAND = add(new Effects.Entry(Identifier.of(MOD_ID, "last_stand"),
            "Last Stand",
            "Increases size",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes_RangedWeapon.HASTE.id.toString(),
                                    0.25F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_SCALE.getIdAsString(),
                                    0.15F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellEngineAttributes.DAMAGE_TAKEN.id.toString(),
                                    -0.25F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    /// BARD EFFECTS
    public static Effects.Entry SWORD_MARK = add(new Effects.Entry(Identifier.of(MOD_ID, "sword_mark"),
            "Sword Mark",
            "Increased Attack Damage",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_DAMAGE.getIdAsString(),
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry DIRTY_TRICKS = add(new Effects.Entry(Identifier.of(MOD_ID, "dirty_tricks"),
            "Dirty Tricks",
            "Reduces Ranged Haste, Attack Speed & Spell Haste.",
            new CustomStatusEffect(StatusEffectCategory.HARMFUL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_SPEED.getIdAsString(),
                                    -0.05F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes_RangedWeapon.HASTE.id.toString(),
                                    -0.05F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellPowerMechanics.HASTE.id.toString(),
                                    -0.05F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry RADIANT_ENCORE = add(new Effects.Entry(Identifier.of(MOD_ID, "radiant_encore"),
            "Radiant Encore",
            "Your next spell cast is instant.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                    )
            )
    ));
    public static Effects.Entry BARD_BARRIER = add(new Effects.Entry(Identifier.of(MOD_ID, "bard_barrier"),
            "Warden's Barrier",
            "Absorbs damage.",
            new AbsorptionEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MAX_ABSORPTION.getIdAsString(),
                                    2,
                                    EntityAttributeModifier.Operation.ADD_VALUE
                            )
                    )
            )
    ));
    public static Effects.Entry WEAKENING_PAEAN = add(new Effects.Entry(Identifier.of(MOD_ID, "weakening_paean"),
            "Weakening Paean",
            "Increases damage taken.",
            new CustomStatusEffect(StatusEffectCategory.HARMFUL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellEngineAttributes.DAMAGE_TAKEN.id.toString(),
                                    0.08F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry REPERTOIRE = add(new Effects.Entry(Identifier.of(MOD_ID, "repertoire"),
            "Repertoire",
            "Increases Critical Chance and Spell Critical Chance.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellPowerMechanics.CRITICAL_CHANCE.id,
                                    0.03F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    "critical_strike:chance",
                                    0.03F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry CHARISMATIC_PERFORMANCE = add(new Effects.Entry(Identifier.of(MOD_ID, "charismatic_performance"),
            "Charismatic Performance",
            "Increases Healing Spell Power & Spell Haste.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    SpellSchools.HEALING.id.toString(),
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellPowerMechanics.HASTE.id.toString(),
                                    0.05F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry JOLLY_TIME = add(new Effects.Entry(Identifier.of(MOD_ID, "jolly_time"),
            "Jolly Time",
            "Increases Ranged Haste, Attack Speed & Spell Haste.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_ATTACK_SPEED.getIdAsString(),
                                    0.08F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes_RangedWeapon.HASTE.id.toString(),
                                    0.08F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    SpellPowerMechanics.HASTE.id.toString(),
                                    0.08F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry DANCING_FEET = add(new Effects.Entry(Identifier.of(MOD_ID, "dancing_feet"),
            "Dancing Feet",
            "Greatly increases Movement Speed and Jump Strength.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_MOVEMENT_SPEED.getIdAsString(),
                                    0.25F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            ),
                            new AttributeModifier(
                                    EntityAttributes.GENERIC_JUMP_STRENGTH.getIdAsString(),
                                    0.1F,
                                    EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                            )
                    )
            )
    ));
    public static Effects.Entry MELODIC_PROTECTION = add(new Effects.Entry(Identifier.of(MOD_ID, "melodic_protection"),
            "Melodic Protection",
            "Nullifies the next hit, once per effect amplifier.",
            new CustomStatusEffect(StatusEffectCategory.BENEFICIAL, 0x9999ff),
            new EffectConfig(
                    List.of(
                    )
            )
    ));
    public static Effects.Entry COUNTERCHARM = add(new Effects.Entry(Identifier.of(MOD_ID, "countercharm"),
            "Countercharm",
            "Turns the target against its allies.",
            new CountercharmEffect(StatusEffectCategory.HARMFUL, 0x9999ff),
            new EffectConfig(
                    List.of(
                    )
            )
    ));

    public static void register(ConfigFile.Effects config) {
        for (var entry : entries) {
            Synchronized.configure(entry.effect, true);
        }
        Effects.register(entries, config.effects);

        // The deprecated boolean overload was removed in 1.10; in 1.9 it delegated to ANY_HIT.
        RemoveOnHit.configure(SHADOWS_REFUGE.effect, RemoveOnHit.Trigger.ANY_HIT);

        SpellEvents.SPELL_CAST.register((args) -> {
            var caster = args.caster();
            if (caster.hasStatusEffect(SHADOWS_REFUGE.entry)) {
                caster.removeStatusEffect(SHADOWS_REFUGE.entry);
            }
            if (caster.hasStatusEffect(CAMOUFLAGED.entry)) {
                caster.removeStatusEffect(CAMOUFLAGED.entry);
            }
        });
        CombatEvents.ITEM_USE.register((args) -> {
            var user = args.user();
            if (user.hasStatusEffect(SHADOWS_REFUGE.entry)) {
                user.removeStatusEffect(SHADOWS_REFUGE.entry);
            }
            if (user.hasStatusEffect(CAMOUFLAGED.entry)) {
                user.removeStatusEffect(CAMOUFLAGED.entry);
            }
        });
        OnRemoval.configure(SHADOWS_REFUGE.effect, (context) -> {
           ((ShadowsRefugeStatusEffect) SHADOWS_REFUGE.effect).onStealthRemoved(context.entity());
            if (context.entity().hasStatusEffect(SHADOWS_REFUGE.entry)) {
                context.entity().removeStatusEffect(SHADOWS_REFUGE.entry);
            }
        });
        OnRemoval.configure(CAMOUFLAGED.effect, (context) -> {
            if (context.entity().hasStatusEffect(CAMOUFLAGED.entry)) {
                context.entity().removeStatusEffect(CAMOUFLAGED.entry);
            }
        });

        ActionImpairing.configure(SURYS_TENACITY.effect, EntityActionsAllowed.SILENCE);
        Protection.register(OBSIDIAN_SKIN.entry, new Protection.Pop(
                List.of(),
                MrpgSkillSounds.obsidian_skin.soundEvent()
        ));
        Protection.register(MELODIC_PROTECTION.entry, new Protection.Pop(
                List.of(),
                MrpgSkillSounds.obsidian_skin.soundEvent()
        ));

        InstantCast.register(RADIANT_ENCORE.entry.getKey().get(), new InstantCast.Args(InstantCast.Selection.NONE, null, null));
        SpellEvents.SPELL_CAST.register((args) -> {
            var caster = args.caster();
            if (caster.hasStatusEffect(RADIANT_ENCORE.entry)) {
                caster.removeStatusEffect(RADIANT_ENCORE.entry);
            }
        });
    }
}
