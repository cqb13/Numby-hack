package cqb13.NumbyHack.modules.commands;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import cqb13.NumbyHack.modules.general.MapartSelector;
import cqb13.NumbyHack.modules.general.MapartSelector.SelectedMapEntry;
import cqb13.NumbyHack.utils.ExportUtils;
import meteordevelopment.meteorclient.commands.Command;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

public class ExportSelectedMap extends Command {
    public ExportSelectedMap() {
        super("export-selected-map", "Exports and links maps selected via the Mapart Selector module");
    }

    @Override
    public void build(LiteralArgumentBuilder<SuggestionContext> builder) {
        builder.then(argument("name", StringArgumentType.string())
                .executes(context -> {
                    String baseName = context.getArgument("name", String.class);

                    MapartSelector module = Modules.get().get(MapartSelector.class);
                    if (module == null || !module.isActive()) {
                        ChatUtils.sendMsg(ChatFormatting.RED, "Mapart Selector module is not enabled.");
                        return 0;
                    }

                    Map<UUID, SelectedMapEntry> selected = module.getSelectedMaps();
                    if (selected.isEmpty()) {
                        ChatUtils.sendMsg(ChatFormatting.RED,
                                "No maps selected. Middle-click maps in item frames to select them.");
                        return 0;
                    }

                    Map<UUID, int[]> gridCoords = module.getGridCoords();
                    String sanitized = ExportUtils.sanitizeMapName(baseName);

                    Map<String, byte[]> maps = new java.util.HashMap<>();

                    for (SelectedMapEntry entry : selected.values()) {
                        int[] coords = gridCoords.get(entry.frame.getUUID());
                        if (coords == null)
                            continue;

                        MapItemSavedData mapState = MapItem.getSavedData(entry.frame.getItem(), mc.level);
                        if (mapState == null) {
                            ChatUtils.sendMsg(ChatFormatting.YELLOW,
                                    "Skipping " + entry.name + " (no map data available)");
                            continue;
                        }

                        byte[] mapColors = mapState.colors.clone();
                        if (module.shouldApplyFrameRotation()) {
                            mapColors = ExportUtils.rotateMapColors(mapColors, entry.frame.getRotation() % 4);
                        }
                        maps.put(coords[0] + "," + coords[1], mapColors);
                    }

                    if (maps.isEmpty()) {
                        ChatUtils.sendMsg(ChatFormatting.RED, "No valid selected maps to export.");
                        return 0;
                    }

                    try {
                        if (maps.size() == 1) {
                            java.util.Map.Entry<String, byte[]> e = maps.entrySet().iterator().next();
                            String[] parts = e.getKey().split(",");
                            String filename = sanitized + "-" + parts[0] + "-" + parts[1];
                            ExportUtils.saveImageFromMapColors(e.getValue(), filename, true);
                        } else {
                            ExportUtils.saveCompositeImage(sanitized, maps, true);
                        }
                    } catch (IOException e) {
                        ChatUtils.sendMsg(ChatFormatting.RED, "Failed to save export: " + e.getMessage());
                        return 0;
                    }

                    module.clearSelection();
                    ChatUtils.sendMsg(ChatFormatting.GREEN, "Export complete. Selection cleared.");
                    return 1;
                }));
    }
}
