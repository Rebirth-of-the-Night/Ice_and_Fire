package com.github.alexthe666.iceandfire;

import com.github.alexthe666.iceandfire.world.BiomeSpawnFilter;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class IceAndFireConfig {
    public boolean enableDreadlands = true;
    public boolean enableDreadlandsDimension = true;
    public boolean dreadlandsVanillaSnow = false;
    public boolean safeStoneIceRender = false;
    public boolean enableStructureLocator = false;
    public boolean customMainMenu = true;
    public boolean useVanillaFont = false;
    public boolean logCascadingWorldGen = false;
    public boolean logStartupVerse = false;
    public boolean baublesIntegration = true;
    public boolean generateSilverOre = true;
    public boolean generateSapphireOre = true;
    public boolean generateCopperOre = true;
    public boolean generateAmethystOre = true;
    public boolean generateDragonSkeletons = true;
    public int generateDragonSkeletonChance = 700;
    public int worldGenDistance = 500;
    public boolean generateDragonDens = true;
    public int generateDragonDenChance = 375;
    public boolean generateDragonRoosts = true;
    public int generateDragonRoostChance = 400;
    public int dragonDenGoldAmount = 4;
    public boolean generateSnowVillages = true;
    public int generateSnowVillageChance = 100;
    public int dangerousWorldGenDistanceLimit = 800;
    public int[] dragonBlacklistedDimensions = new int[]{1, -1};
    public int[] dragonWhitelistedDimensions = new int[]{0};
    public boolean useDimensionBlackList = false;
    public int[] structureBlacklistedDimensions = new int[]{1, -1};
    public int[] structureWhitelistedDimensions = new int[]{0};
    public String[] blacklistedBreakBlocks = new String[0];
    public String[] noDropBreakBlocks = new String[]{"minecraft:stone", "minecraft:dirt", "minecraft:grass"};
    public boolean blacklistBreakBlocksIsWhiteList = false;
    public String[] dragonBreathImmuneBlocks = new String[0];
    public boolean spawnGlaciers = true;
    public int glacierSpawnChance = 4;
    public int oreToStoneRatioForDragonCaves = 45;
    public boolean disableDragonTaming = false;
    public int dragonEggTime = 7200;
    public int dragonGriefing = 0;
    public boolean dynamicTreesCompat = true;
    public boolean leafBurnEffects = true;
    public double burntBranchDecayChance = 0.25D;
    public boolean tamedDragonGriefing = true;
    public int dragonFlapNoiseDistance = 4;
    public int dragonFluteDistance = 8;
    public int dragonHealth = 500;
    public float lightningDragonHealAmount = 15;
    public int dragonAttackDamage = 17;
    public double dragonAttackDamageFire = 2;
    public double dragonAttackDamageIce = 2.5;
    public double dragonAttackDamageLightning = 3.5;
    public float dragonAttackDamageSmokeDecrease = 2F;
    public int maxDragonFlight = 128;
    public int dragonGoldSearchLength = 30;
    public boolean canDragonsDespawn = true;
    public boolean doDragonsSleep = true;
    public boolean dragonDigWhenStuck = true;
    public int dragonBreakBlockCooldown = 5;
    public boolean dragonDropSkull = true;
    public boolean dragonDropHeart = true;
    public boolean dragonDropBlood = true;
    public int dragonTargetSearchLength = 128;
    public int dragonWanderFromHomeDistance = 40;
    public int dragonHungerTickRate = 3000;
    public int dragonMaxHunger = 100;
    public int dragonStartingHunger = 100;
    public int dragonHuntHungerThreshold = 90;
    public float dragonFlightChance = 0.000666F;

    public String[] dragonIceImmuneEntities = new String[0];
    public String[] dragonFireImmuneEntities = new String[0];
    public String[] dragonLightningImmuneEntities = new String[0];
    public String[] stoneImmuneEntities = new String[]{"iceandfire:dread_queen", "minecraft:wither"};
    public String[] chainImmuneEntities = new String[0];
    public boolean spawnHippogryphs = true;
    public int hippogryphSpawnRate = 2;
    public float hippogryphFlightSpeed = 1;
    public boolean disableHippogryphTaming = false;
    public String hippogryphTameItem = "minecraft:rabbit_foot";
    public boolean spawnGorgons = true;
    public int spawnGorgonsChance = 75;
    public double gorgonMaxHealth = 100D;
    public int gorgonPetrificationChargeTicks = 20;
    public boolean disablePixieTaming = false;
    public boolean spawnPixies = true;
    public int spawnPixiesChance = 60;
    public int pixieVillageSize = 5;
    public boolean pixiesStealItems = true;
    public boolean jarSmallSlimes = true;
    public boolean jarSlimeProduction = true;
    public boolean generateCyclopsCaves = true;
    public boolean generateWanderingCyclops = true;
    public int spawnWanderingCyclopsChance = 900;
    public int spawnCyclopsCaveChance = 60;
    public int cyclopesSheepSearchLength = 17;
    public double cyclopsMaxHealth = 150;
    public double cyclopsAttackStrength = 15;
    public double cyclopsBiteStrength = 40;
    public boolean cyclopsGriefing = true;
    public double sirenMaxHealth = 50D;
    public boolean generateSirenIslands = true;
    public boolean sirenShader = true;
    public int sirenMaxSingTime = 12000;
    public int sirenTimeBetweenSongs = 2000;
    public int generateSirenChance = 300;
    public List<String> sirenFluteMobBlacklist = new ArrayList<>();
    public boolean spawnHippocampus = true;
    public int hippocampusSpawnChance = 70;
    public boolean disableHippocampusTaming = false;
    public String hippocampusTameItem = "minecraft:prismarine_crystals";
    public int deathWormTargetSearchLength = 64;
    public double deathWormMaxHealth = 10D;
    public double deathWormAttackStrength = 3D;
    public boolean disableDeathWormTaming = false;
    public boolean spawnDeathWorm = true;
    public boolean deathWormAttackMonsters = true;
    public int deathWormSpawnRate = 2;
    public int deathWormSpawnCheckChance = 3;
    public int cockatriceChickenSearchLength = 32;
    public int cockatriceEggChance = 30;
    public double cockatriceMaxHealth = 40.0D;
    public boolean chickensLayRottenEggs = true;
    public boolean disableCockatriceTaming = false;
    public boolean spawnCockatrices = true;
    public int cockatriceSpawnRate = 4;
    public int cockatriceSpawnCheckChance = 0;
    public int stymphalianBirdTargetSearchLength = 64;
    public int stymphalianBirdFeatherDropChance = 25;
    public float stymphalianBirdFeatherAttackStength = 1F;
    public int stymphalianBirdFlockLength = 40;
    public int stymphalianBirdFlightHeight = 80;
    public boolean spawnStymphalianBirds = true;
    public boolean stymphalianBirdsOreDictDrops = true;
    public boolean stympahlianBirdAttackAnimals = false;
    public int stymphalianBirdSpawnChance = 100;
    public boolean spawnTrolls = true;
    public int trollSpawnRate = 60;
    public int trollSpawnCheckChance = 1;
    public boolean trollsDropWeapon = true;
    public double trollMaxHealth = 50;
    public double trollAttackStrength = 10;
    public boolean villagersFearDragons = true;
    public boolean animalsFearDragons = true;
    public boolean generateMyrmexColonies = true;
    public int myrmexPregnantTicks = 2500;
    public int myrmexEggTicks = 3000;
    public int myrmexLarvaTicks = 35000;
    public int myrmexColonyGenChance = 150;
    public int myrmexColonySize = 80;
    public double myrmexBaseAttackStrength = 3.0D;
    public String[] myrmexJungleRepItems = new String[]{"iceandfire:myrmex_jungle_resin 5"};
    public String[] myrmexDesertRepItems = new String[]{"iceandfire:myrmex_desert_resin 5"};
    public boolean experimentalPathFinder;
    public boolean spawnAmphitheres = true;
    public int amphithereSpawnRate = 5;
    public float amphithereVillagerSearchLength = 64;
    public boolean disableAmphithereTaming = false;
    public int amphithereTameTime = 400;
    public float amphithereFlightSpeed = 1.75F;
    public double amphithereMaxHealth = 50D;
    public double amphithereAttackStrength = 7D;
    public boolean spawnSeaSerpents = true;
    public int seaSerpentSpawnChance = 200;
    public boolean seaSerpentGriefing = true;
    public double seaSerpentBaseHealth = 20D;
    public double seaSerpentAttackStrength = 4D;
    public float tideTridentBaseDamage = 13.0F;
    public float tideTridentUnderwaterDamageMultiplier = 2.0F;
    public double dragonsteelBaseDamage = 25F;
    public int dragonsteelBaseArmor = 12;
    public int dragonsteelBaseDurability = 8000;
    public boolean dragonsteelKnockback = true;
    public boolean spawnStructuresOnSuperflat = true;
    public boolean dragonMovedWronglyFix = false;
    public int dreadlandsDimensionId = -12;
    public boolean weezerTinkers = true;
    public double dragonBlockBreakingDropChance = 0.1D;
    public boolean completeDragonPathfinding = false;
    public boolean dragonAuto3rdPerson = true;
    public double dreadQueenMaxHealth = 750;
    public String[] dreadGang = new String[0];
    public boolean generateMausoleums = true;
    public int generateMausoleumChance = 1800;
    public boolean spawnLiches = true;
    public int lichSpawnRate = 2;
    public double hydraMaxHealth = 250D;
    public boolean generateHydraCaves = true;
    public int generateHydraChance = 200;
    public int hydraHeartDurability = 800;
    public int hydraHeartRegenSeconds = 10;
    public int hydraHeartRegenAmplifierBelow100 = 0;
    public int hydraHeartRegenAmplifierBelow75 = 1;
    public int hydraHeartRegenAmplifierBelow50 = 2;
    public int hydraHeartRegenAmplifierBelow25 = 3;
    public boolean explosiveDragonBreath = false;
    public float weezerTinkersDisarmChance = 0.2F;
    public boolean chunkLoadSummonCrystal = true;
    public int ballistaBaseDamage = 10;
    public double dragonboneArrowDamage = 10.0D;
    public double amphithereArrowDamage = 2.5D;
    public double hydraArrowDamage = 5.0D;
    public double seaSerpentArrowDamage = 3.0D;
    public double stymphalianArrowDamage = 3.5D;
    public double phantasmalBladeAttackSpeedModifier = -2.4D;
    public int phantasmalBladeShotCooldown = 20;
    public double stymphalianDaggerAttackDamage = 3.25D;
    public double stymphalianDaggerAttackSpeed = 2.5D;
    public double stymphalianDaggerBackstabMultiplier = 1.5D;
    public int castleBallistaFireInterval = 60;
    public int finalBallistaCooldown = 100;
    public int maxDreadSpawnerEntities = 2;
    public double ghostMaxHealth = 30;
    public double ghostAttackStrength = 3F;
    public boolean generateGraveyards = true;
    public int generateGraveyardChance = 256;
    public boolean ghostSpawnFromPlayerDeaths = true;
    public int ghostSpawnChanceFromGraveyardSoil = 9;
    public int ghostChestMaxGhosts = 1;
    public int bloodedDragonArmorSetEffectCooldown = 300;
    public boolean fireDragonUseSmokeAttack = true;
    public String villagerTradingItem = "iceandfire:sapphire_gem"; // TODO make trading item configurable

    /** The single flat category every option used to live in. Its values are moved to the new categories on load. */
    private static final String LEGACY_CATEGORY = "all";
    private static final String LANG_PREFIX = "config.iceandfire.category.";

    public static final String GENERAL = "general";
    public static final String CLIENT = "client";
    public static final String COMPATIBILITY = "compatibility";
    public static final String DRAGONS = "dragons";
    public static final String DRAGON_COMBAT = DRAGONS + ".combat";
    public static final String DRAGON_HUNGER = DRAGONS + ".hunger";
    public static final String DRAGON_GRIEFING = DRAGONS + ".griefing";
    public static final String DRAGON_PATHFINDING = DRAGONS + ".pathfinding";
    public static final String MOBS = "mobs";
    public static final String AMPHITHERE = MOBS + ".amphithere";
    public static final String COCKATRICE = MOBS + ".cockatrice";
    public static final String CYCLOPS = MOBS + ".cyclops";
    public static final String DEATH_WORM = MOBS + ".death_worm";
    public static final String DREAD = MOBS + ".dread";
    public static final String GHOST = MOBS + ".ghost";
    public static final String GORGON = MOBS + ".gorgon";
    public static final String HIPPOCAMPUS = MOBS + ".hippocampus";
    public static final String HIPPOGRYPH = MOBS + ".hippogryph";
    public static final String HYDRA = MOBS + ".hydra";
    public static final String MYRMEX = MOBS + ".myrmex";
    public static final String PIXIE = MOBS + ".pixie";
    public static final String SEA_SERPENT = MOBS + ".sea_serpent";
    public static final String SIREN = MOBS + ".siren";
    public static final String STYMPHALIAN_BIRD = MOBS + ".stymphalian_bird";
    public static final String TROLL = MOBS + ".troll";
    public static final String ITEMS = "items";
    public static final String WEAPONS = ITEMS + ".weapons";
    public static final String ARROWS = ITEMS + ".arrows";
    public static final String HYDRA_HEART = ITEMS + ".hydra_heart";
    public static final String WORLD_GENERATION = "world_generation";
    public static final String ORES = WORLD_GENERATION + ".ores";
    public static final String BIOMES = WORLD_GENERATION + ".biomes";
    public static final String DRAGON_STRUCTURES = WORLD_GENERATION + ".dragon_structures";
    public static final String STRUCTURES = WORLD_GENERATION + ".structures";
    public static final String BIOME_FILTERS = "biome_filters";
    public static final String STRUCTURE_BIOME_FILTERS = BIOME_FILTERS + ".structures";
    public static final String MOB_BIOME_FILTERS = BIOME_FILTERS + ".mobs";
    public static final String DREADLANDS = "dreadlands";

    /** The top level categories, in the order the config screen lists them. */
    public static final String[] TOP_LEVEL_CATEGORIES = {GENERAL, CLIENT, DRAGONS, MOBS, ITEMS, WORLD_GENERATION, BIOME_FILTERS, DREADLANDS, COMPATIBILITY};

    private Configuration config;
    private final Map<String, List<String>> propertyOrder = new LinkedHashMap<>();

    public void init(Configuration config) {
        this.config = config;
        this.propertyOrder.clear();
        initCategories();

        // General
        this.logStartupVerse = bool(GENERAL, "Log Startup Verse", false, "Whether to print the startup verse and season 8 comment to the console.");
        this.logCascadingWorldGen = bool(GENERAL, "Log Cascading World Gen", false, "Whether to log cascading world gen lag. We hope to fix all cascading lag in the future, but the server console spam is over the top.");
        this.enableStructureLocator = bool(GENERAL, "Enable Structure Locator", false, "Registers the Creative-only structure teleporter items and records structure locations as they generate. Requires a restart. When false, no items are registered and nothing is tracked.");
        requiresRestart(GENERAL, "Enable Structure Locator");

        // Client
        this.customMainMenu = bool(CLIENT, "Custom main menu", true, "Whether to display the dragon on the main menu or not");
        this.useVanillaFont = bool(CLIENT, "Use Vanilla Font", false, "Whether to use the vanilla font in the bestiary or not");
        this.dragonAuto3rdPerson = bool(CLIENT, "Auto 3rd person when riding dragon", true, "True if riding dragons should make the player take a 3rd person view automatically.");
        this.sirenShader = bool(CLIENT, "Use Siren Shader", true, "True to make the screen pink when sirens attract players");
        this.leafBurnEffects = bool(CLIENT, "Leaf Destruction Effects", true, "Show leaves burning away (fire breath) or freezing and shattering (ice breath) when dragon breath destroys them, including whole Dynamic Trees trees, instead of the leaves vanishing instantly. Client-side particles only.");
        this.safeStoneIceRender = bool(CLIENT, "Safe Stone And Ice Rendering", false, "Enable if petrified mobs or frozen (ice cube) mobs turn invisible, freeze in place or lose their textures on your graphics card. Mobs are drawn with a plain grey/blue tint instead of the stone and ice overlay textures. This is also enabled automatically for the session if a render error occurs.");

        // Dragons
        this.disableDragonTaming = bool(DRAGONS, "Disable Dragon Taming", false, "Disables dragon taming, including creative dragon meal. Eggs still hatch into wild dragons. Existing tamed dragons permanently lose ownership when loaded. Restart required.");
        requiresRestart(DRAGONS, "Disable Dragon Taming");
        this.dragonEggTime = integer(DRAGONS, "Dragon Egg Hatch Time", 7200, 1, Integer.MAX_VALUE, "How long it takes(in ticks) for a dragon egg to hatch");
        this.canDragonsDespawn = bool(DRAGONS, "Dragons Despawn", true, "True if dragons can despawn. Note that if this is false there may be SERIOUS lag issues.");
        this.doDragonsSleep = bool(DRAGONS, "Tamed Dragons Sleep", true, "True if tamed dragons go to sleep at night.");
        this.maxDragonFlight = integer(DRAGONS, "Max Dragon Flight Height", 128, 100, Integer.MAX_VALUE, "How high dragons can fly, in Y height.");
        this.dragonFlightChance = decimal(DRAGONS, "Dragon Flight Chance Per Tick", 0.000666F, 0F, 1F, "Every tick a RNG decides whether this dragon should start flying or not, based on this chance");
        this.dragonWanderFromHomeDistance = integer(DRAGONS, "Dragon Wander From Home Distance", 40, 1, 10000, "How many blocks away can dragons wander from their defined \"home\" position.");
        this.dragonGoldSearchLength = integer(DRAGONS, "Dragon Gold Search Length", 30, 0, 10000, "How far away dragons will detect gold blocks being destroyed or chests being opened");
        this.dragonFlapNoiseDistance = integer(DRAGONS, "Dragon Flap Noise Distance", 4, 0, 10000, "Dragon Flap Noise Distance - Larger number, further away you can hear it");
        this.dragonFluteDistance = integer(DRAGONS, "Dragon Flute Distance", 4, 0, 10000, "Dragon Flute Distance - how many chunks away is the dragon flute effective?");
        this.villagersFearDragons = bool(DRAGONS, "Villagers Fear Dragons", true, "True if villagers should run away and hide from dragons and other hostile Ice and Fire mobs.");
        this.animalsFearDragons = bool(DRAGONS, "Animals Fear Dragons", true, "True if animals should run away and hide from dragons and other hostile Ice and Fire mobs.");
        this.dragonDropSkull = bool(DRAGONS, "Dragons Drop Skull", true, "True if dragons can drop their skull on death.");
        this.dragonDropHeart = bool(DRAGONS, "Dragons Drop Heart", true, "True if dragons can drop their heart on death.");
        this.dragonDropBlood = bool(DRAGONS, "Dragons Drop Blood", true, "True if dragons can drop their blood on death.");

        // Dragons - Combat
        this.dragonHealth = integer(DRAGON_COMBAT, "Dragon Health", 500, 1, 100000, "Max dragon health. Health is scaled to this");
        this.dragonAttackDamage = integer(DRAGON_COMBAT, "Dragon Attack Damage", 17, 1, 10000, "Max dragon attack damage. Attack Damage is scaled to this");
        this.dragonAttackDamageFire = decimal(DRAGON_COMBAT, "Dragon Attack Damage(Fire breath)", 2.0F, 0, 10000, "Damage dealt from a successful fire breath attack. Attack Damage is scaled to by age, so a stage 5 dragon will deal 5x as much as this number");
        this.dragonAttackDamageIce = decimal(DRAGON_COMBAT, "Dragon Attack Damage(Ice breath)", 2.5F, 0, 10000, "Damage dealt from a successful ice breath attack. Attack Damage is scaled to by age, so a stage 5 dragon will deal 5x as much as this number");
        this.dragonAttackDamageLightning = decimal(DRAGON_COMBAT, "Dragon Attack Damage(Lightning breath)", 3.5F, 0, 10000, "Damage dealt from a successful lightning breath attack. Attack Damage is scaled to by age, so a stage 5 dragon will deal 5x as much as this number");
        this.fireDragonUseSmokeAttack = bool(DRAGON_COMBAT, "Fire Dragon Ash Attack", true, "Should Fire Dragon use Smoke attack when target immune fire.");
        this.dragonAttackDamageSmokeDecrease = decimal(DRAGON_COMBAT, "Dragon Attack Damage(Smoke breath)", 2.0F, 1, 10000, "Damage decrease percentage when fire dragon use smoke attack.");
        this.lightningDragonHealAmount = integer(DRAGON_COMBAT, "Lightning Dragon Healing Amount", 15, 0, 100000, "The amount of health lightning dragons heal when they get hit by a lightning bolt.");
        this.explosiveDragonBreath = bool(DRAGON_COMBAT, "Explosive Dragon Breath", false, "True if dragons fire/ice/lightning charges create secondary explosions that launch blocks everywhere. Turn this to true if you like unfair explosions. Or lag.");
        this.dragonTargetSearchLength = integer(DRAGON_COMBAT, "Dragon Target Search Length", 128, 1, 10000, "How many blocks away can dragons spot potential prey. Note that increasing this could cause lag.");
        this.dragonFireImmuneEntities = strings(DRAGON_COMBAT, "Entities immune to dragon fire", new String[0], "Entities listed here will not be affected by dragon fire burning");
        this.dragonIceImmuneEntities = strings(DRAGON_COMBAT, "Entities immune to dragon ice", new String[0], "Entities listed here will not be affected by dragon ice freezing");
        this.dragonLightningImmuneEntities = strings(DRAGON_COMBAT, "Entities immune to dragon lightning", new String[0], "Entities listed here will not be affected by dragon lightning electrocuting");

        // Dragons - Hunger
        this.dragonMaxHunger = integer(DRAGON_HUNGER, "Dragon Max Hunger", 100, 1, 1000000, "Maximum dragon hunger.");
        this.dragonStartingHunger = integer(DRAGON_HUNGER, "Dragon Starting Hunger", 100, 0, 1000000, "Starting hunger for newly spawned and hatched dragons, capped at Dragon Max Hunger. Does not change saved dragons.");
        this.dragonHuntHungerThreshold = integer(DRAGON_HUNGER, "Dragon Hunt Hunger Threshold", 90, 0, 100, "Dragons hunt wildlife when hunger is below this percentage of Dragon Max Hunger. 0 disables hunger-driven hunting. Does not prevent wild dragons attacking players or retaliation.");
        this.dragonHungerTickRate = integer(DRAGON_HUNGER, "Dragon Hunger Tick Rate", 3000, 1, Integer.MAX_VALUE, "Awake ticks between losing one hunger point, including dragons with aging disabled. 20 ticks = 1 second.");

        // Dragons - Griefing
        this.dragonGriefing = integer(DRAGON_GRIEFING, "Dragon Griefing", 0, 0, 2, "Dragon griefing - 2 is no griefing, 1 is breaking weak blocks, 0 is default");
        this.tamedDragonGriefing = bool(DRAGON_GRIEFING, "Tamed Dragon Griefing", true, "True if tamed dragons can follow the griefing rules.");
        this.dragonDigWhenStuck = bool(DRAGON_GRIEFING, "Dragons Dig When Stuck", true, "True if dragons can break blocks if they get stuck. Turn this off if your dragons randomly explode.");
        this.dragonBreakBlockCooldown = integer(DRAGON_GRIEFING, "Dragon Block Break Cooldown", 5, 0, 10000, "Every interval of this number in ticks, dragon allowed to break blocks.");
        this.dragonBlockBreakingDropChance = decimal(DRAGON_GRIEFING, "Dragon Block Breaking Drop Chance", 0.1F, 0.0F, 1.0F, "The percentage chance for a block to drop as an item when a dragon breaks it.");
        this.blacklistedBreakBlocks = strings(DRAGON_GRIEFING, "Blacklisted Blocks from Dragon", new String[0], "Blacklist for blocks that dragons are not to break or burn. Ex. \"minecraft:sponge\" or \"rats:rat_crafting_table\"");
        this.blacklistBreakBlocksIsWhiteList = bool(DRAGON_GRIEFING, "Blacklisted Blocks from Dragon is a Whitelist", false, "If true, then the blacklist will act as a whitelist.");
        this.noDropBreakBlocks = strings(DRAGON_GRIEFING, "No-Drop Blocks from Dragon Block Breaking", new String[]{"minecraft:stone", "minecraft:dirt", "minecraft:grass"}, "Blocks that will not drop as items when broken by a dragon. Ex. \"minecraft:chest\" or \"rats:rat_crafting_table\"");
        this.dragonBreathImmuneBlocks = strings(DRAGON_GRIEFING, "Dragon Breath Immune Blocks", new String[0], "Blocks that dragon breath and charges will not transform (charred/frozen/crackled) or destroy. Ex. \"minecraft:sponge\" or \"rats:rat_crafting_table\"");

        // Dragons - Pathfinding
        this.completeDragonPathfinding = bool(DRAGON_PATHFINDING, "Intelligent Dragon Pathfinding", false, "A more intelligent dragon pathfinding system, but is also laggier. Turn this on if you think dragons are too stupid.");
        this.experimentalPathFinder = bool(DRAGON_PATHFINDING, "Experimental Dragon path Finder", false, "Turning this to true simplifies the dragon's pathfinding process, making them dumber when finding a path, but better for servers with many loaded dragons.");
        this.dragonMovedWronglyFix = bool(DRAGON_PATHFINDING, "Dragon Moved Wrongly Error Fix", false, "Enable this if your server is being bombarded with moved wrongly or moved too fast console messages. REQUIRES RESTART!");
        requiresRestart(DRAGON_PATHFINDING, "Dragon Moved Wrongly Error Fix");

        // Mobs
        this.stoneImmuneEntities = strings(MOBS, "Entities immune to being turned to stone", new String[]{"iceandfire:dread_queen", "minecraft:wither"}, "Entities listed here will never be turned to stone");
        this.chainImmuneEntities = strings(MOBS, "Entities immune to being tied to a chain", new String[0], "Entities listed here can't be tied to chains");

        // Mobs - Amphithere
        this.spawnAmphitheres = bool(AMPHITHERE, "Spawn Amphitheres", true, "True if amphitheres are allowed to spawn");
        this.amphithereSpawnRate = integer(AMPHITHERE, "Amphithere Spawn Weight", 5, 1, 10000, "Amphithere spawn weight. Lower = lower chance to spawn");
        this.amphithereMaxHealth = decimal(AMPHITHERE, "Amphithere Max Health", 50, 1, 10000, "Maximum amphithere health");
        this.amphithereAttackStrength = decimal(AMPHITHERE, "Amphithere Attack Strength", 7, 1, 10000, "Amphithere attack strength");
        this.amphithereFlightSpeed = decimal(AMPHITHERE, "Amphithere Flight Speed", 1.75F, 0.0F, 3.0F, "How fast amphitheres fly.");
        this.amphithereVillagerSearchLength = integer(AMPHITHERE, "Amphithere Villager Search Length", 64, 1, 10000, "How many blocks away can ampitheres detect villagers being hurt. Note that increasing this could cause lag.");
        this.disableAmphithereTaming = bool(AMPHITHERE, "Disable Amphithere Taming", false, "Prevents taming wild amphitheres. Existing pets keep their owners.");
        this.amphithereTameTime = integer(AMPHITHERE, "Amphithere Tame Time", 400, 1, 10000, "How many ticks it takes while riding an untamed amphithere to tame it.");

        // Mobs - Cockatrice
        this.spawnCockatrices = bool(COCKATRICE, "Spawn Cockatrices", true, "True if cockatrices are allowed to spawn");
        this.cockatriceSpawnRate = integer(COCKATRICE, "Cockatrice Spawn Weight", 4, 1, 10000, "Cockatrice spawn weight. Lower = lower chance to spawn");
        this.cockatriceSpawnCheckChance = integer(COCKATRICE, "Cockatrice Spawn Check Chance", 0, 0, 10000, "A double check to see if the game can spawn cockatrices. Higher number = lower chance to spawn.");
        this.cockatriceMaxHealth = decimal(COCKATRICE, "Cockatrice Health", 40, 1, 10000, "Maximum cockatrice health");
        this.cockatriceChickenSearchLength = integer(COCKATRICE, "Cockatrice chicken Search Length", 32, 1, 10000, "How many blocks away can cockatrices detect chickens. Note that increasing this could cause lag.");
        // This used to share its key with the chicken search length, so it starts from that value.
        migrate(config, "Cockatrice chicken Search Length", COCKATRICE, "Cockatrice Egg Chance");
        this.cockatriceEggChance = integer(COCKATRICE, "Cockatrice Egg Chance", 30, 1, Integer.MAX_VALUE, "1 out of this number chance per 6000 ticks for a chicken to lay a cockatrice egg.");
        this.chickensLayRottenEggs = bool(COCKATRICE, "Chickens Lay Rotten Eggs", true, "True if chickens lay rotten eggs.");
        this.disableCockatriceTaming = bool(COCKATRICE, "Disable Cockatrice Taming", false, "Prevents taming wild cockatrices. Eggs still hatch into wild cockatrices. Existing pets keep their owners. Restart required.");
        requiresRestart(COCKATRICE, "Disable Cockatrice Taming");

        // Mobs - Cyclops
        this.generateWanderingCyclops = bool(CYCLOPS, "Spawn Wandering Cyclopes", true, "True if wandering cyclopes are allowed to spawn");
        this.spawnWanderingCyclopsChance = integer(CYCLOPS, "Spawn Wandering Cyclops Chance", 900, 1, 10000, "1 out of this number chance per chunk for generation");
        this.cyclopsMaxHealth = decimal(CYCLOPS, "Cyclops Max Health", 150, 1, 10000, "Maximum cyclops health");
        this.cyclopsAttackStrength = decimal(CYCLOPS, "Cyclops Attack Strength", 15, 1, 10000, "Cyclops attack strength");
        this.cyclopsBiteStrength = decimal(CYCLOPS, "Cyclops Bite Strength", 40, 1, 10000, "Amount of damage done with cyclops bite attack.");
        this.cyclopesSheepSearchLength = integer(CYCLOPS, "Cyclopes Sheep Search Length", 17, 1, 10000, "How many blocks away can cyclopes detect sheep. Note that increasing this could cause lag.");
        this.cyclopsGriefing = bool(CYCLOPS, "Cyclops Griefing", true, "Whether or not cyclops can break logs or leaves in their way");

        // Mobs - Death Worm
        this.spawnDeathWorm = bool(DEATH_WORM, "Spawn Death Worms", true, "True if deathworms are allowed to spawn");
        this.deathWormSpawnRate = integer(DEATH_WORM, "Death Worm Spawn Weight", 2, 1, 10000, "Deathworm spawn weight. Lower = lower chance to spawn");
        this.deathWormSpawnCheckChance = integer(DEATH_WORM, "Death Worm Spawn Check Chance", 3, 0, 10000, "A double check to see if the game can spawn death worms. Higher number = lower chance to spawn.");
        this.deathWormMaxHealth = decimal(DEATH_WORM, "Death Worm Base Health", 10, 1, 10000, "Default deathworm health, this is scaled to the worm's particular size");
        this.deathWormAttackStrength = decimal(DEATH_WORM, "Death Worm Base Attack Strength", 3, 1, 10000, "Default deathworm attack strength, this is scaled to the worm's particular size");
        this.deathWormTargetSearchLength = integer(DEATH_WORM, "Death Worm Target Search Length", 64, 1, 10000, "How many blocks away can death worms spot potential prey. Note that increasing this could cause lag");
        this.deathWormAttackMonsters = bool(DEATH_WORM, "Death Worms Target Monsters", true, "True if wild deathworms are allowed to target and attack monsters");
        this.disableDeathWormTaming = bool(DEATH_WORM, "Disable Death Worm Taming", false, "Prevents taming wild death worms. Eggs still hatch into wild death worms. Existing pets keep their owners. Restart required.");
        requiresRestart(DEATH_WORM, "Disable Death Worm Taming");

        // Mobs - Dread
        this.spawnLiches = bool(DREAD, "Spawn Liches", true, "True if dread liches are allowed to spawn");
        this.lichSpawnRate = integer(DREAD, "Lich Spawn Weight", 2, 1, 10000, "Dread Lich spawn weight. Lower = lower chance to spawn");
        migrate(config, "Dread Spawner Entity Counts)", DREAD, "Dread Spawner Entity Count");
        this.maxDreadSpawnerEntities = integer(DREAD, "Dread Spawner Entity Count", 2, 1, 100, "Maximum counts of Entities can once spawned by a Dread Spawner");
        this.dreadGang = strings(DREAD, "Dread Gang", new String[0], "These entities are on the same team as dread mobs");

        // Mobs - Ghost
        this.ghostMaxHealth = decimal(GHOST, "Ghost Max Health", 30F, 1.0F, 10000.0F, "Maximum ghost health.");
        this.ghostAttackStrength = decimal(GHOST, "Ghost Attack Strength", 3F, 0.0F, 10000.0F, "Maximum ghost attack strength.");
        this.ghostSpawnFromPlayerDeaths = bool(GHOST, "Player Death Spawns Ghost", true, "True if allow spawn ghost when player death");
        migrate(config, "Ghost Spawn Rate At Graveyard Soid", GHOST, "Ghost Spawn Rate At Graveyard Soil");
        this.ghostSpawnChanceFromGraveyardSoil = integer(GHOST, "Ghost Spawn Rate At Graveyard Soil", 9, 1, 100, "Chance graveyard soil spawn a ghost, Higher number = more rare");
        this.ghostChestMaxGhosts = integer(GHOST, "Haunted Chest Ghost Count", 1, -1, 1000, "How many ghosts each haunted chest releases when opened, one per opening. 0 disables chest ghosts, -1 releases a ghost on every opening");

        // Mobs - Gorgon
        this.gorgonMaxHealth = decimal(GORGON, "Gorgon Max Health", 100, 1, 10000, "Maximum gorgon health");
        this.gorgonPetrificationChargeTicks = integer(GORGON, "Gorgon Petrification Charge Ticks", 20, 1, Integer.MAX_VALUE, "Consecutive ticks of eye contact required for a gorgon to petrify its target");

        // Mobs - Hippocampus
        this.spawnHippocampus = bool(HIPPOCAMPUS, "Spawn Hippocampus", true, "True if hippocampi are allowed to spawn");
        this.hippocampusSpawnChance = integer(HIPPOCAMPUS, "Spawn Hippocampus Chance", 70, 1, 10000, "1 out of this number chance per chunk for generation");
        this.disableHippocampusTaming = bool(HIPPOCAMPUS, "Disable Hippocampus Taming", false, "Prevents taming wild hippocampi. Existing pets keep their owners. Restart required.");
        requiresRestart(HIPPOCAMPUS, "Disable Hippocampus Taming");
        this.hippocampusTameItem = string(HIPPOCAMPUS, "Hippocampus Tame Item", "minecraft:prismarine_crystals", "Hippocampus tame item; supports OreDict");

        // Mobs - Hippogryph
        this.spawnHippogryphs = bool(HIPPOGRYPH, "Spawn Hippogryphs", true, "True if hippogryphs are allowed to spawn");
        this.hippogryphSpawnRate = integer(HIPPOGRYPH, "Hippogryph Spawn Weight", 2, 1, 10000, "Hippogryph spawn weight. Lower = lower chance to spawn.");
        this.hippogryphFlightSpeed = decimal(HIPPOGRYPH, "Hippogryph Flight Speed", 1, 0, 10, "Hippogryph flight speed modifier; all hippogryph speeds are multiplied with this number");
        this.disableHippogryphTaming = bool(HIPPOGRYPH, "Disable Hippogryph Taming", false, "Prevents taming wild hippogryphs. Existing pets keep their owners.");
        this.hippogryphTameItem = string(HIPPOGRYPH, "Hippogryph Tame Item", "minecraft:rabbit_foot", "Hippogryph tame item; supports OreDict");

        // Mobs - Hydra
        this.hydraMaxHealth = decimal(HYDRA, "Hydra Max Health", 250, 1, 10000, "Maximum hydra health");

        // Mobs - Myrmex
        this.myrmexColonySize = integer(MYRMEX, "Myrmex Colony Max Size", 80, 10, 10000, "How many maximum individuals a myrmex colony can have.");
        this.myrmexBaseAttackStrength = decimal(MYRMEX, "Myrmex Base Attack Strength", 3, 1, 10000, "Base Myrmex(worker) attack strength");
        this.myrmexPregnantTicks = integer(MYRMEX, "Myrmex Gestation Length", 2500, 1, 10000, "How many ticks it takes for a Myrmex Queen to produce an egg.");
        // The egg and larva lengths used to share one key, so both start from its value.
        migrate(config, "Myrmex Hatch Length", MYRMEX, "Myrmex Egg Hatch Length");
        this.myrmexEggTicks = integer(MYRMEX, "Myrmex Egg Hatch Length", 3000, 1, 10000, "How many ticks it takes for a Myrmex Egg to hatch.");
        migrate(config, "Myrmex Hatch Length", MYRMEX, "Myrmex Larva Growth Length");
        this.myrmexLarvaTicks = integer(MYRMEX, "Myrmex Larva Growth Length", 3000, 1, 100000, "How many ticks it takes for a Myrmex to move from a larva to a pupa, and from a pupa to an adult.");
        this.myrmexJungleRepItems = strings(MYRMEX, "Myrmex Jungle Reputation Items", new String[]{"iceandfire:myrmex_jungle_resin 5"}, "How much reputation the player will receive for donating a specific item to a jungle myrmex worker");
        this.myrmexDesertRepItems = strings(MYRMEX, "Myrmex Desert Reputation Items", new String[]{"iceandfire:myrmex_desert_resin 5"}, "How much reputation the player will receive for donating a specific item to a desert myrmex worker");

        // Mobs - Pixie
        this.pixiesStealItems = bool(PIXIE, "Pixies Steal Items", true, "True if pixies are allowed to steal from players");
        this.disablePixieTaming = bool(PIXIE, "Disable Pixie Taming", false, "Prevents taming wild pixies. Existing pets keep their owners. Restart required.");
        requiresRestart(PIXIE, "Disable Pixie Taming");
        this.jarSmallSlimes = bool(PIXIE, "Jar Small Slimes", true, "True if tiny slimes and magma cubes can be caught in empty jars");
        this.jarSlimeProduction = bool(PIXIE, "Jarred Slimes Produce Items", true, "True if jarred slimes and magma cubes occasionally produce a slimeball or magma cream");

        // Mobs - Sea Serpent
        this.spawnSeaSerpents = bool(SEA_SERPENT, "Spawn Sea Serpents", true, "True if sea serpents are allowed to spawn");
        this.seaSerpentSpawnChance = integer(SEA_SERPENT, "Spawn Sea Serpent Chance", 200, 1, 10000, "1 out of this number chance per chunk for generation");
        this.seaSerpentBaseHealth = decimal(SEA_SERPENT, "Sea Serpent Base Health", 20, 1, 10000, "Default sea serpent health, this is scaled to the sea serpent's particular size");
        this.seaSerpentAttackStrength = decimal(SEA_SERPENT, "Sea Serpent Base Attack Strength", 4, 1, 10000, "Default sea serpent attack strength, this is scaled to the sea serpent's particular size");
        this.seaSerpentGriefing = bool(SEA_SERPENT, "Sea Serpent Griefing", true, "Whether or not sea serpents can break weak blocks in their way");

        // Mobs - Siren
        this.sirenMaxHealth = decimal(SIREN, "Siren Max Health", 50, 1, 10000, "Maximum siren health");
        this.sirenMaxSingTime = integer(SIREN, "Siren Max Sing Time", 12000, 100, 24000, "how long(in ticks) can a siren use its sing effect on a player, without a cooldown.");
        this.sirenTimeBetweenSongs = integer(SIREN, "Siren Time Between Songs", 2000, 100, 24000, "how long(in ticks) a siren has to wait after failing to lure in a player");

        // Mobs - Stymphalian Bird
        this.spawnStymphalianBirds = bool(STYMPHALIAN_BIRD, "Spawn Stymphalian Birds", true, "True if stymphalian birds are allowed to spawn");
        this.stymphalianBirdSpawnChance = integer(STYMPHALIAN_BIRD, "Spawn Stymhphalian Bird Chance", 100, 1, 10000, "1 out of this number chance per chunk for generation");
        this.stymphalianBirdTargetSearchLength = integer(STYMPHALIAN_BIRD, "Stymphalian Bird Target Search Length", 64, 1, 10000, "How many blocks away can stymphalian birds spot potential prey. Note that increasing this could cause lag.");
        this.stympahlianBirdAttackAnimals = bool(STYMPHALIAN_BIRD, "Stymphalian Birds Target Animals", false, "True if stymphalian birds are allowed to target and attack animals");
        this.stymphalianBirdFeatherAttackStength = decimal(STYMPHALIAN_BIRD, "Stymphalian Bird Feather Attack Strength", 1, 0, 10000, "Stymphalian bird feather attack strength.");
        this.stymphalianBirdFeatherDropChance = integer(STYMPHALIAN_BIRD, "Stymphalian Bird Feather Drop Chance", 25, 0, 10000, "1/this number chance for a stymphalian feather to turn into an item before despawning. Zero means never.");
        this.stymphalianBirdFlockLength = integer(STYMPHALIAN_BIRD, "Stymphalian Bird Flock Length", 40, 1, 10000, "How far away stymphalian birds will consider other birds to be in the same flock.");
        this.stymphalianBirdFlightHeight = integer(STYMPHALIAN_BIRD, "Max Stymphalian Bird Flight Height", 80, 10, Integer.MAX_VALUE, "How high stymphalian birds can fly, in Y height.");
        this.stymphalianBirdsOreDictDrops = bool(STYMPHALIAN_BIRD, "Stymphalian Birds drop ore dict items", true, "True if stymphalian birds can drop items registered in the ore dictionary to ingotCopper, ingotBronze, nuggetCopper, nuggetBronze.");

        // Mobs - Troll
        this.spawnTrolls = bool(TROLL, "Spawn Trolls", true, "True if trolls are allowed to spawn");
        this.trollSpawnRate = integer(TROLL, "Troll Spawn Weight", 60, 1, 10000, "Troll spawn weight. Lower = lower chance to spawn");
        this.trollSpawnCheckChance = integer(TROLL, "Troll Spawn Check Chance", 1, 1, 10000, "A double check to see if the game can spawn trolls. Higher number = lower chance to spawn.");
        this.trollMaxHealth = decimal(TROLL, "Troll Max Health", 50, 1, 10000, "Maximum troll health");
        this.trollAttackStrength = decimal(TROLL, "Troll Attack Strength", 10, 1, 10000, "Troll attack strength");
        this.trollsDropWeapon = bool(TROLL, "Trolls Drop Weapon", true, "True if trolls are allowed to drop their weapon on death.");

        // Items
        this.chunkLoadSummonCrystal = bool(ITEMS, "Chunk Load Summon Crystal", true, "True if the summon crystal can load chunks to find dragons.");
        this.sirenFluteMobBlacklist = Arrays.asList(strings(ITEMS, "Siren Flute Mob Blacklist", new String[]{}, "IDs of mobs that the siren flute will not work on"));
        this.bloodedDragonArmorSetEffectCooldown = integer(ITEMS, "Blooded Dragon Armor Set Effect Cooldown", 100, 10, 1000, "Length in required between the activation of the Blooded Dragon Armor Set Effects");

        // Items - Weapons and Armor
        this.dragonsteelBaseDamage = decimal(WEAPONS, "Dragonsteel Sword Base Attack Strength", 25, 5, Integer.MAX_VALUE, "Default attack strength of a dragonsteel sword.");
        this.dragonsteelBaseArmor = integer(WEAPONS, "Dragonsteel Base Armor", 12, 7, Integer.MAX_VALUE, "Default armor value of dragonsteel chestplate.");
        this.dragonsteelBaseDurability = integer(WEAPONS, "Dragonsteel Base Durability", 8000, 1, Integer.MAX_VALUE, "Default durability value of dragonsteel sword.");
        requiresRestart(WEAPONS, "Dragonsteel Sword Base Attack Strength", "Dragonsteel Base Armor", "Dragonsteel Base Durability");
        this.dragonsteelKnockback = bool(WEAPONS, "Dragonsteel Knockback", true, "Whether or not should dragonsteel tools knockback the target on hit");
        this.tideTridentBaseDamage = decimal(WEAPONS, "Base damage for the Tide Trident", 13.0F, 1, 10000, "Base damage for the Tide Trident");
        this.tideTridentUnderwaterDamageMultiplier = decimal(WEAPONS, "Tide Trident Underwater Damage Multiplier", 2.0F, 1, 10000, "Damage multiplier for the Tide Trident - applied when the trident is underwater");
        this.phantasmalBladeAttackSpeedModifier = decimal(WEAPONS, "Phantasmal Blade Attack Speed Modifier", -2.4F, -3.9F, 10.0F, "Attack speed modifier of the phantasmal blade, added to the base player attack speed of 4.0. More negative is slower (vanilla swords use -2.4).");
        this.phantasmalBladeShotCooldown = integer(WEAPONS, "Phantasmal Blade Shot Cooldown", 20, 0, 1200, "Ticks between phantasmal blade shots (20 ticks = 1 second). Lower is faster.");
        this.stymphalianDaggerAttackDamage = decimal(WEAPONS, "Stymphalian Dagger Attack Damage", 3.25F, 1.0F, 10000.0F, "Total attack damage of the stymphalian bird dagger, as shown on its tooltip (includes the base player damage of 1).");
        this.stymphalianDaggerAttackSpeed = decimal(WEAPONS, "Stymphalian Dagger Attack Speed", 2.5F, 0.1F, 100.0F, "Total attack speed of the stymphalian bird dagger, as shown on its tooltip (vanilla swords have 1.6).");
        this.stymphalianDaggerBackstabMultiplier = decimal(WEAPONS, "Stymphalian Dagger Backstab Multiplier", 1.5F, 1.0F, 100.0F, "Damage multiplier when the stymphalian bird dagger hits a mob from behind. 1 disables the backstab bonus.");

        // Items - Arrows
        this.dragonboneArrowDamage = decimal(ARROWS, "Dragonbone Arrow Damage", 10.0F, 0.5F, 100.0F, "Base damage of dragonbone arrows (vanilla arrows use 2). Multiplied by arrow speed on impact, so a fully drawn bow deals roughly 3x this. Power enchantment adds on top.");
        this.amphithereArrowDamage = decimal(ARROWS, "Amphithere Arrow Damage", 2.5F, 0.5F, 100.0F, "Base damage of amphithere arrows (vanilla arrows use 2). Multiplied by arrow speed on impact.");
        this.hydraArrowDamage = decimal(ARROWS, "Hydra Arrow Damage", 5.0F, 0.5F, 100.0F, "Base damage of hydra arrows (vanilla arrows use 2). Multiplied by arrow speed on impact.");
        this.seaSerpentArrowDamage = decimal(ARROWS, "Sea Serpent Arrow Damage", 3.0F, 0.5F, 100.0F, "Base damage of sea serpent arrows (vanilla arrows use 2). Multiplied by arrow speed on impact.");
        this.stymphalianArrowDamage = decimal(ARROWS, "Stymphalian Arrow Damage", 3.5F, 0.5F, 100.0F, "Base damage of stymphalian arrows (vanilla arrows use 2). Multiplied by arrow speed on impact.");

        // Items - Hydra Heart
        this.hydraHeartDurability = integer(HYDRA_HEART, "Hydra Heart Durability", 800, 1, 100000, "Durability of the hydra heart. It loses 1 durability each time it applies regeneration.");
        this.hydraHeartRegenSeconds = integer(HYDRA_HEART, "Hydra Heart Regeneration Duration", 10, 1, 60, "Duration in seconds of the regeneration applied by the hydra heart. The level is re-evaluated each time it runs out.");
        this.hydraHeartRegenAmplifierBelow100 = integer(HYDRA_HEART, "Hydra Heart Regeneration Amplifier (below 100% health)", 0, -1, 9, "Regeneration amplifier (0 = Regeneration I) when health is under 100%. -1 disables regeneration at this health range.");
        this.hydraHeartRegenAmplifierBelow75 = integer(HYDRA_HEART, "Hydra Heart Regeneration Amplifier (below 75% health)", 1, -1, 9, "Regeneration amplifier (0 = Regeneration I) when health is under 75%. -1 disables regeneration at this health range.");
        this.hydraHeartRegenAmplifierBelow50 = integer(HYDRA_HEART, "Hydra Heart Regeneration Amplifier (below 50% health)", 2, -1, 9, "Regeneration amplifier (0 = Regeneration I) when health is under 50%. -1 disables regeneration at this health range.");
        this.hydraHeartRegenAmplifierBelow25 = integer(HYDRA_HEART, "Hydra Heart Regeneration Amplifier (below 25% health)", 3, -1, 9, "Regeneration amplifier (0 = Regeneration I) when health is under 25%. -1 disables regeneration at this health range.");

        // World Generation
        this.worldGenDistance = integer(WORLD_GENERATION, "World Gen Distance", 500, 0, Integer.MAX_VALUE, "How far apart dragon dens, cyclops caves, gorgon temples etc should spawn apart from eachother (this is kept seperate for each type: a dragon roost can still spawn next to a myrmex hive)");
        this.dangerousWorldGenDistanceLimit = integer(WORLD_GENERATION, "Dangerous World Gen Distance From Spawn", 800, 0, Integer.MAX_VALUE, "How many blocks away does dangerous(dragons, cyclops, etc.) world gen have to generate from spawn");
        this.spawnStructuresOnSuperflat = bool(WORLD_GENERATION, "Generate All Structures on Superflat", true, "Whether to generate structures or mobs on superflat worlds");
        this.useDimensionBlackList = bool(WORLD_GENERATION, "use Dimension Blacklist", false, "true to use dimensional blacklist, false to use the whitelist.");
        this.dragonBlacklistedDimensions = ints(WORLD_GENERATION, "Blacklisted Dragon Dimensions", new int[]{-1, 1}, "Dragons cannot spawn in these dimensions' IDs");
        this.dragonWhitelistedDimensions = ints(WORLD_GENERATION, "Whitelisted Dragon Dimensions", new int[]{0}, "Dragons can only spawn in these dimensions' IDs");
        this.structureBlacklistedDimensions = ints(WORLD_GENERATION, "Blacklisted Misc. Structure Dimensions", new int[]{-1, 1}, "Misc Structures(Cyclops caves, Gorgon temples, etc) cannot spawn in these dimensions' IDs");
        this.structureWhitelistedDimensions = ints(WORLD_GENERATION, "Whitelisted Misc. Structure Dimensions", new int[]{0}, "Misc Structures(Cyclops caves, Gorgon temples, etc) can only spawn in these dimensions' IDs");

        // World Generation - Ores
        this.generateSilverOre = bool(ORES, "Generate Silver Ore", true, "Whether to generate silver ore or not");
        this.generateCopperOre = bool(ORES, "Generate Copper Ore", true, "Whether to generate copper ore or not");
        this.generateSapphireOre = bool(ORES, "Generate Sapphire Ore", true, "Whether to generate sapphire ore or not");
        this.generateAmethystOre = bool(ORES, "Generate Amethyst Ore", true, "Whether to generate amethyst ore or not");

        // World Generation - Biomes
        this.spawnGlaciers = bool(BIOMES, "Generate Glaciers", true, "Whether to generate glacier biomes or not");
        this.glacierSpawnChance = integer(BIOMES, "Glacier Spawn Weight", 4, 1, 10000, "Glacier Spawn Weight. Higher number = more common");

        // World Generation - Dragon Structures
        this.generateDragonSkeletons = bool(DRAGON_STRUCTURES, "Generate Dragon Skeletons", true, "Whether to generate dragon skeletons or not");
        this.generateDragonSkeletonChance = integer(DRAGON_STRUCTURES, "Generate Dragon Skeleton Chance", 700, 1, 10000, "1 out of this number chance per chunk for generation");
        this.generateDragonDens = bool(DRAGON_STRUCTURES, "Generate Dragon Caves", true, "Whether to generate dragon caves or not");
        this.generateDragonDenChance = integer(DRAGON_STRUCTURES, "Generate Dragon Cave Chance", 375, 1, 10000, "1 out of this number chance per chunk for generation");
        this.generateDragonRoosts = bool(DRAGON_STRUCTURES, "Generate Dragon Roosts", true, "Whether to generate dragon roosts or not");
        this.generateDragonRoostChance = integer(DRAGON_STRUCTURES, "Generate Dragon Roost Chance", 400, 1, 10000, "1 out of this number chance per chunk for generation");
        this.oreToStoneRatioForDragonCaves = integer(DRAGON_STRUCTURES, "Dragon Cave Ore Ratio", 45, 1, 10000, "Ratio of Stone(this number) to Ores in Dragon Caves");
        this.dragonDenGoldAmount = integer(DRAGON_STRUCTURES, "Dragon Den Gold Amount", 4, 1, 10000, "1 out of this number chance per block that gold will generate in dragon lairs.");

        // World Generation - Structures
        this.generateCyclopsCaves = bool(STRUCTURES, "Spawn Cyclopes Caves", true, "True if cyclops caves are allowed to spawn");
        this.spawnCyclopsCaveChance = integer(STRUCTURES, "Spawn Cyclops Cave Chance", 60, 1, 10000, "1 out of this number chance per chunk for generation");
        this.spawnGorgons = bool(STRUCTURES, "Spawn Gorgons", true, "True if gorgon temples are allowed to spawn");
        this.spawnGorgonsChance = integer(STRUCTURES, "Spawn Gorgon Chance", 75, 1, 10000, "1 out of this number chance per chunk for generation");
        this.generateGraveyards = bool(STRUCTURES, "Generate Graveyards", true, "True if graveyards are allowed to generate");
        this.generateGraveyardChance = integer(STRUCTURES, "Graveyards Generate Chance", 256, 1, 10000, "One out of this number chance per chunk to generate a Graveyard.");
        this.generateHydraCaves = bool(STRUCTURES, "Generate Hydra Caves", true, "True if hydra caves are allowed to generate");
        this.generateHydraChance = integer(STRUCTURES, "Hydra Caves Gen Chance", 200, 1, 10000, "One out of this number chance per chunk to generate a hydra cave.");
        this.generateMausoleums = bool(STRUCTURES, "Generate Mausoleums", true, "True if mausoleums are allowed to generate. They stay available even when Dreadlands is disabled, which keeps the dread blocks and mobs they use registered.");
        this.generateMausoleumChance = integer(STRUCTURES, "Mausoleum Gen Chance", 1800, 1, 10000, "One out of this number chance per chunk to generate a mausoleum.");
        this.generateMyrmexColonies = bool(STRUCTURES, "Spawn Myrmex", true, "True if myrmex colonies are allowed to spawn");
        this.myrmexColonyGenChance = integer(STRUCTURES, "Myrmex Colony Gen Chance", 150, 1, 10000, "One out of this number chance per chunk to generate a myrmex hive.");
        this.spawnPixies = bool(STRUCTURES, "Spawn Pixies", true, "True if pixie villages are allowed to spawn");
        this.spawnPixiesChance = integer(STRUCTURES, "Spawn Pixies Chance", 60, 1, 10000, "1 out of this number chance per chunk for generation");
        this.pixieVillageSize = integer(STRUCTURES, "Pixie Village Size", 5, 1, 10000, "size of pixie villages");
        this.generateSirenIslands = bool(STRUCTURES, "Spawn Sirens", true, "True if siren islands are allowed to spawn");
        this.generateSirenChance = integer(STRUCTURES, "Spawn Sirens Chance", 300, 1, 10000, "1 out of this number chance per chunk for generation");
        this.generateSnowVillages = bool(STRUCTURES, "Generate Snow Villages", true, "Whether to generate snow villages or not");
        this.generateSnowVillageChance = integer(STRUCTURES, "Generate Snow Village Chance", 100, 1, 10000, "1 out of this number chance per chunk for generation");

        // Biome Filters
        migratePixieVillageBiomes();
        BiomeSpawnFilter.load(config);

        // Dreadlands
        this.enableDreadlands = bool(DREADLANDS, "Enable Dreadlands", true, "Enable all Dreadlands content: dread blocks, items, mobs and recipes. Turning this off also turns off the Dreadlands dimension.");
        requiresRestart(DREADLANDS, "Enable Dreadlands");
        this.enableDreadlandsDimension = bool(DREADLANDS, "Enable Dreadlands Dimension", true, "Register the Dreadlands dimension. If false, the dread content stays available but the dimension is not registered, dread portals do nothing and mausoleums generate without a portal. Has no effect when Enable Dreadlands is false.");
        requiresRestart(DREADLANDS, "Enable Dreadlands Dimension");
        this.dreadlandsVanillaSnow = bool(DREADLANDS, "Dreadlands Vanilla Snow", false, "Use the normal Minecraft snow look in the Dreadlands instead of the thick dread snow. The snow also no longer fades after the Dread Queen is defeated.");
        this.ballistaBaseDamage = integer(DREADLANDS, "Ballista Arrow Damage", 10, 1, 100, "Maximum castle ballista arrow strength.");
        this.castleBallistaFireInterval = integer(DREADLANDS, "Castle Ballista Fire Interval", 60, 1, 1200, "Maximum ticks between castle ballista shots (20 ticks = 1 second). Lower is faster.");
        this.finalBallistaCooldown = integer(DREADLANDS, "Final Ballista Cooldown", 100, 1, 1200, "Ticks between final ballista shots when ridden (20 ticks = 1 second). Lower is faster.");

        // Compatibility
        this.baublesIntegration = bool(COMPATIBILITY, "Baubles Integration", true, "If true and Baubles is installed, the cyclops eye (charm) and hydra heart (charm) can be worn in Baubles slots and keep their effects while worn.");
        this.dynamicTreesCompat = bool(COMPATIBILITY, "Dynamic Trees Compat", true, "If Dynamic Trees is installed, dragon breath turns whole trees into charred or frozen copies of themselves instead of destroying single branches. Disable to use the default behavior.");
        this.burntBranchDecayChance = decimal(COMPATIBILITY, "Charred and Frozen Branch Decay Chance", 0.25F, 0.0F, 1.0F, "Chance per random tick for a charred or frozen tree branch (left by dragon breath on Dynamic Trees trees) to shrink by one step and eventually vanish. 0 disables decay.");
        this.weezerTinkers = bool(COMPATIBILITY, "Weezer", true, "Disable this to remove easter egg with tinkers installed.");
        this.weezerTinkersDisarmChance = decimal(COMPATIBILITY, "Easter Egg Tinkers Tool Disarm chance", 0.2F, 0F, 1F, "Percentage of critical strike that will disarm with easter egg tinkers material.");

        for (Map.Entry<String, List<String>> entry : propertyOrder.entrySet()) {
            config.setCategoryPropertyOrder(entry.getKey(), entry.getValue());
        }
        // Every old value has been moved by now, so the flat category can go.
        if (config.hasCategory(LEGACY_CATEGORY)) {
            config.removeCategory(config.getCategory(LEGACY_CATEGORY));
        }
    }

    private void initCategories() {
        category(GENERAL, "Logging and other options that fit nowhere else.");
        category(CLIENT, "Visual and interface options. They only affect the player who changes them.");
        category(DRAGONS, "Dragon behavior, taming, drops and how they react to the world.");
        category(DRAGON_COMBAT, "Dragon health, melee and breath damage, and what their breath cannot harm.");
        category(DRAGON_HUNGER, "How fast dragons get hungry and when they hunt.");
        category(DRAGON_GRIEFING, "Which blocks dragons may break, burn or freeze.");
        category(DRAGON_PATHFINDING, "Dragon pathfinding and server movement fixes.");
        category(MOBS, "The creatures of Ice and Fire other than dragons. Structures they live in are under World Generation.");
        category(AMPHITHERE, "Amphitheres.");
        category(COCKATRICE, "Cockatrices.");
        category(CYCLOPS, "Cyclopes. Cyclops caves are under World Generation.");
        category(DEATH_WORM, "Death worms.");
        category(DREAD, "Dread liches, dread spawners and the mobs that side with the dread.");
        category(GHOST, "Ghosts.");
        category(GORGON, "Gorgons. Gorgon temples are under World Generation.");
        category(HIPPOCAMPUS, "Hippocampi.");
        category(HIPPOGRYPH, "Hippogryphs.");
        category(HYDRA, "Hydras. Hydra caves are under World Generation.");
        category(MYRMEX, "Myrmex. Myrmex hives are under World Generation.");
        category(PIXIE, "Pixies and jars. Pixie villages are under World Generation.");
        category(SEA_SERPENT, "Sea serpents.");
        category(SIREN, "Sirens. Siren islands are under World Generation.");
        category(STYMPHALIAN_BIRD, "Stymphalian birds.");
        category(TROLL, "Trolls.");
        category(ITEMS, "Items, weapons and armor.");
        category(WEAPONS, "Dragonsteel, the tide trident and the phantasmal blade.");
        category(ARROWS, "Damage of the special arrows.");
        category(HYDRA_HEART, "The regeneration given by the hydra heart.");
        category(WORLD_GENERATION, "Where and how far apart structures generate. Only affects new chunks.");
        category(ORES, "Ores.");
        category(BIOMES, "Biomes added by the mod.");
        category(DRAGON_STRUCTURES, "Dragon caves, roosts and skeletons.");
        category(STRUCTURES, "The other structures of the mod and how often they generate.");
        category(BIOME_FILTERS, "Biome whitelists and blacklists for structures and mob spawns. Requires a restart.");
        category(STRUCTURE_BIOME_FILTERS, "A non-empty whitelist replaces the default biome rules of the structure. The blacklist always applies.");
        category(MOB_BIOME_FILTERS, "A non-empty whitelist replaces the default biome rules of the mob. The blacklist always applies.");
        category(DREADLANDS, "The Dreadlands dimension and the dread castle.");
        category(COMPATIBILITY, "Integration with other mods.");
    }

    private void category(String name, String comment) {
        config.setCategoryComment(name, comment);
        config.setCategoryLanguageKey(name, LANG_PREFIX + name);
    }

    /**
     * Moves an option from the old flat category to its new place, unless the new place already has a value.
     * The old category is only removed once everything has been read, so one old value can seed several new options.
     */
    public static void migrate(Configuration config, String oldName, String category, String name) {
        if (!config.hasCategory(LEGACY_CATEGORY) || config.hasKey(category, name)) {
            return;
        }
        Property old = config.getCategory(LEGACY_CATEGORY).get(oldName);
        if (old == null) {
            return;
        }
        Property moved = old.isList() ? new Property(name, old.getStringList(), old.getType()) : new Property(name, old.getString(), old.getType());
        config.getCategory(category).put(name, moved);
    }

    /**
     * Pixie villages used to have their own biome list with a whitelist toggle. It now lives in the
     * Pixie Villages biome filter. Configs from before and after the category split both carry the old keys.
     */
    private void migratePixieVillageBiomes() {
        String listKey = "Blacklisted Biomes from Pixie Village Generation";
        String toggleKey = listKey + " is a Whitelist";
        for (String category : new String[]{LEGACY_CATEGORY, STRUCTURES}) {
            if (!config.hasCategory(category) || !config.hasKey(category, listKey)) {
                continue;
            }
            ConfigCategory old = config.getCategory(category);
            String[] biomes = old.get(listKey).getStringList();
            boolean isWhitelist = !old.containsKey(toggleKey) || old.get(toggleKey).getBoolean();
            if (isWhitelist) {
                // The default list matches the default rule, so only a changed list needs a whitelist.
                if (biomes.length > 0 && !new HashSet<>(Arrays.asList(biomes)).equals(new HashSet<>(Arrays.asList(BiomeSpawnFilter.DEFAULT_PIXIE_VILLAGE_BIOMES)))) {
                    seedBiomeList(BiomeSpawnFilter.PIXIE_VILLAGE.whitelistKey(), biomes);
                }
            } else {
                seedBiomeList(BiomeSpawnFilter.PIXIE_VILLAGE.whitelistKey(), new String[]{BiomeSpawnFilter.ANY_BIOME});
                seedBiomeList(BiomeSpawnFilter.PIXIE_VILLAGE.blacklistKey(), biomes);
            }
            if (!category.equals(LEGACY_CATEGORY)) {
                old.remove(listKey);
                old.remove(toggleKey);
            }
        }
    }

    private void seedBiomeList(String name, String[] biomes) {
        if (!config.hasKey(STRUCTURE_BIOME_FILTERS, name)) {
            config.getCategory(STRUCTURE_BIOME_FILTERS).put(name, new Property(name, biomes, Property.Type.STRING));
        }
    }

    private void track(String category, String name) {
        propertyOrder.computeIfAbsent(category, k -> new ArrayList<>()).add(name);
    }

    private void requiresRestart(String category, String... names) {
        for (String name : names) {
            config.getCategory(category).get(name).setRequiresMcRestart(true);
        }
    }

    private boolean bool(String category, String name, boolean defaultValue, String comment) {
        migrate(config, name, category, name);
        track(category, name);
        return config.getBoolean(name, category, defaultValue, comment);
    }

    private int integer(String category, String name, int defaultValue, int min, int max, String comment) {
        migrate(config, name, category, name);
        track(category, name);
        return config.getInt(name, category, defaultValue, min, max, comment);
    }

    private float decimal(String category, String name, float defaultValue, float min, float max, String comment) {
        migrate(config, name, category, name);
        track(category, name);
        return config.getFloat(name, category, defaultValue, min, max, comment);
    }

    private String string(String category, String name, String defaultValue, String comment) {
        migrate(config, name, category, name);
        track(category, name);
        return config.getString(name, category, defaultValue, comment);
    }

    private String[] strings(String category, String name, String[] defaultValue, String comment) {
        migrate(config, name, category, name);
        track(category, name);
        return config.getStringList(name, category, defaultValue, comment);
    }

    private int[] ints(String category, String name, int[] defaultValue, String comment) {
        migrate(config, name, category, name);
        track(category, name);
        return config.get(category, name, defaultValue, comment).getIntList();
    }

    /** True if the Dreadlands dimension is registered. It needs the Dreadlands content as well as its own toggle. */
    public boolean isDreadlandsDimensionEnabled() {
        return enableDreadlands && enableDreadlandsDimension;
    }
}
