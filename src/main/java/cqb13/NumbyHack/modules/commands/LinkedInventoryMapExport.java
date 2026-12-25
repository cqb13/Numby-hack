package cqb13.NumbyHack.modules.commands;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import cqb13.NumbyHack.utils.ExportUtils;
import meteordevelopment.meteorclient.commands.Command;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

public class LinkedInventoryMapExport extends Command {
    public LinkedInventoryMapExport() {
        super("export-linked-inventory-maps", "Exports connected maps in your inventory");
    }

    @Override
    public void build(LiteralArgumentBuilder<SuggestionContext> builder) {
        builder.then(argument("name", StringArgumentType.string())
                .executes(context -> {
                    String baseName = ExportUtils.sanitizeMapName(context.getArgument("name", String.class));
                    if (mc.player == null) {
                        return 0;
                    }

                    Map<String, byte[]> maps = new HashMap<>();

                    int minCol = 9, maxCol = -1;
                    int minRow = 4, maxRow = -1;

                    for (int slot = 0; slot < 36; slot++) {
                        ItemStack stack = mc.player.getInventory().getItem(slot);

                        if (!(stack.getItem() instanceof MapItem))
                            continue;

                        MapItemSavedData mapState = MapItem.getSavedData(stack, mc.player.level());
                        if (mapState == null) {
                            continue;
                        }

                        int col = slot % 9;
                        int row;

                        // needed so hotbar row is at bottom
                        if (slot < 9) {
                            row = 3;
                        } else if (slot < 18) {
                            row = 0;
                        } else if (slot < 27) {
                            row = 1;
                        } else {
                            row = 2;
                        }

                        maps.put(row + "," + col, mapState.colors.clone());

                        if (col < minCol)
                            minCol = col;
                        if (col > maxCol)
                            maxCol = col;
                        if (row < minRow)
                            minRow = row;
                        if (row > maxRow)
                            maxRow = row;
                    }

                    if (maps.isEmpty()) {
                        ChatUtils.sendMsg(ChatFormatting.RED, "No maps found in inventory.");
                        return 0;
                    }

                    try {
                        ExportUtils.saveCompositeImage(baseName, maps, true);
                    } catch (IOException e) {
                        ChatUtils.sendMsg(ChatFormatting.RED, "Failed to save export: " + e.getMessage());
                        return 0;
                    }

                    ChatUtils.sendMsg(ChatFormatting.GREEN, "Export complete.");
                    return 1;
                }));
    }
}
