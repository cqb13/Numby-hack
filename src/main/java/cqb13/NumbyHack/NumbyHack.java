package cqb13.NumbyHack;

import com.mojang.logging.LogUtils;
import cqb13.NumbyHack.modules.commands.*;
import cqb13.NumbyHack.modules.general.*;
import cqb13.NumbyHack.modules.general.BundleCopy.BundleCopy;
import cqb13.NumbyHack.modules.hud.*;
import cqb13.NumbyHack.utils.*;
import cqb13.NumbyHack.gui.tabs.*;
import cqb13.NumbyHack.gui.themes.guiplus.GuiPlusTheme;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.commands.Commands;
import meteordevelopment.meteorclient.gui.GuiThemes;
import meteordevelopment.meteorclient.gui.tabs.Tabs;
import meteordevelopment.meteorclient.systems.Systems;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.misc.MeteorStarscript;
import meteordevelopment.meteorclient.utils.render.DisplayItemUtils;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.Items;

import java.io.File;

import org.meteordev.starscript.value.Value;
import org.meteordev.starscript.value.ValueMap;
import org.slf4j.Logger;

public class NumbyHack extends MeteorAddon {
    public static final Category CATEGORY = new Category("Numby Hack",
            () -> DisplayItemUtils.toStack(Items.TURTLE_HELMET));
    public static final HudGroup HUD_GROUP = new HudGroup("Numby Hack");
    public static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        Log("Beginning initialization.");

        Log("Adding Player Particles...");
        PlayerParticle.init();

        Log("Initializing GUI+ Module Tracking...");
        File configDir = Minecraft.getInstance().gameDirectory;
        ModuleUsageTracker.init(configDir);
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> ModuleUsageTracker.shutdown());

        NumbyHackStarscript.init();
        MeteorStarscript.ss.set("numbyhack", Value.map(new ValueMap()
                .set("kills", NumbyHackStarscript::getKills)
                .set("deaths", NumbyHackStarscript::getDeaths)
                .set("kdr", NumbyHackStarscript::getKDR)
                .set("killstreak", NumbyHackStarscript::getKillstreak)
                .set("highscore", NumbyHackStarscript::getHighscore)
                .set("crystalsps", NumbyHackStarscript::getCrystalsPs)));

        Log("Adding modules...");
        Modules modules = Modules.get();
        modules.add(new AutoLogPlus());
        modules.add(new BetterPlace());
        modules.add(new Beyblade());
        modules.add(new BonemealAura());
        modules.add(new BundleCopy());
        modules.add(new CarpetPlacer());
        modules.add(new ChatEncryption());
        modules.add(new ChunkBorders());
        modules.add(new ConditionToggle());
        modules.add(new Confetti());
        modules.add(new MapartSelector());
        modules.add(new MapArtTracker());
        modules.add(new NoStrip());
        modules.add(new Number81());
        modules.add(new PacketDelay());
        modules.add(new RideStats());
        modules.add(new SafeFire());
        modules.add(new SafetyNet());
        modules.add(new ShieldSwap());
        modules.add(new SculkRangeEsp());
        modules.add(new SignTextEsp());
        modules.add(new SpawnerEsp());
        modules.add(new TanukiEgapFinder());
        modules.add(new TntFuseEsp());
        modules.add(new WurstGlide());

        Log("Adding HUD modules...");
        Hud hud = Systems.get(Hud.class);
        hud.register(ItemCounter.INFO);
        hud.register(LavaWarning.INFO);
        hud.register(TextPresets.INFO);
        hud.register(TextRadarHud.INFO);

        Log("Adding Commands...");
        Commands.add(new ClearChat());
        Commands.add(new CoordinateConverter());
        Commands.add(new ExportSelectedMap());
        Commands.add(new ExportSelectedMaps());
        Commands.add(new HandMapExport());
        Commands.add(new InventoryMapExport());
        Commands.add(new ItemCounts());
        Commands.add(new LinkedInventoryMapExport());

        Log("Adding Tabs...");
        Tabs.add(new QuickSettingsTab());

        Log("Adding Themes...");
        GuiThemes.add(new GuiPlusTheme());

        Log("Initialized successfully!");
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "cqb13.NumbyHack";
    }

    public static void Log(String text) {
        LOGGER.info(text);
    }
}
