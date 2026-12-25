package dev.anvilcraft.rg.hud;

import dev.anvilcraft.rg.api.Rule;
import dev.anvilcraft.rg.api.client.RGClientRules;

@RGClientRules(GuGuHud.MODID)
public class GuGuHudRgRules {
    public static final String CAT_GENERAL = "general";
    public static final String CAT_PERFORMANCE = "performance";
    public static final String CAT_PLAYER = "player";
    public static final String CAT_WORLD = "world";
    public static final String CAT_INSPECTION = "inspection";

    // ==================== General & Appearance ====================

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static boolean showHud = false;

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static boolean alwaysShow = false;

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL}, min = "1", max = "20")
    public static int fontSize = 8;

    @Rule(
        categories = {GuGuHud.MODID, CAT_GENERAL},
        allowed = {"TOP_LEFT", "TOP_RIGHT", "BOTTOM_LEFT", "BOTTOM_RIGHT"}
    )
    public static String hudAlignment = "TOP_LEFT";

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL}, min = "0", max = "500")
    public static int hudOffsetX = 3;

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL}, min = "0", max = "500")
    public static int hudOffsetY = 3;

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static String textColor = "#FFFFFFFF";

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static String backgroundColor = "#88333333";

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static boolean showBackground = true;

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static boolean textShadow = true;

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static boolean useCustomLineOrder = false;

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static String worldSeed = "";

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL}, min = "1", max = "1000000")
    public static int timeTotalModuloDivisor = 20;

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL}, min = "1", max = "1000000")
    public static int timeDayModuloDivisor = 24000;

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static String gameDayTimeFormat = "{Days} Day(s)-{Hours}:{Minutes}";

    @Rule(categories = {GuGuHud.MODID, CAT_GENERAL})
    public static String realTimeFormat = "yyyy-MM-dd HH:mm:ss";

    // ==================== Performance & Time ====================

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showFPS = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showMemory = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showTPS = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showPing = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showRealTime = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showGameTime = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showGameDayTime = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showTimeTotalModulo = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showTimeDayModulo = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showWeather = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showDifficulty = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PERFORMANCE})
    public static boolean showMoonPhase = false;

    // ==================== Player & Movement ====================

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showPlayerPosition = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showPlayerPositionScaled = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showBlockPosition = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showChunkPosition = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showBlockInChunkPosition = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showDimensionID = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showPlayerFacing = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showRotationYaw = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showRotationPitch = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showSpeed = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showSpeedAxis = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showSpeedHV = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showSneaking = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showSprinting = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showPlayerExperience = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showBlockBreakSpeed = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showSculkWarningLevel = false;

    @Rule(categories = {GuGuHud.MODID, CAT_PLAYER})
    public static boolean showDistance = false;

    // ==================== World & Chunks ====================

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showLightLevel = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showBiome = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showBiomeRegName = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showSlimeChunk = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showRegionFile = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showLoadedChunksCount = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showChunkSections = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showEntities = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showClientEntities = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showBlockEntities = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showParticleCount = false;

    @Rule(categories = {GuGuHud.MODID, CAT_WORLD})
    public static boolean showMobCaps = false;

    // ==================== Crosshair Target Inspection ====================

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showLookingAtBlock = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showLookingAtBlockChunk = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showBlockProps = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showComparatorOutput = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showHoneyLevel = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showBeeCount = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showFurnaceXp = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showLookingAtEntity = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showEntityRegName = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showLookingAtEffects = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showLookingAtPlayerExp = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showZombieConversion = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showHorseSpeed = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showHorseJump = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showHorseMaxHealth = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showPandaGene = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showDolphinTreasure = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showEntityVariant = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showEntityHomePos = false;

    @Rule(categories = {GuGuHud.MODID, CAT_INSPECTION})
    public static boolean showCopperAging = false;
}
