package cqb13.NumbyHack.modules.commands;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import meteordevelopment.meteorclient.commands.Command;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class ItemCounts extends Command {
    public ItemCounts() {
        super("item-counts", "Gives you the number of stacks and leftover blocks given a number of blocks", "ic");
    }

    @Override
    public void build(LiteralArgumentBuilder<SuggestionContext> builder) {
        builder.then(argument("items", IntegerArgumentType.integer(0, 2147483647))
                .executes(context -> {
                    int items = context.getArgument("items", Integer.class);

                    int stacks = items / 64;
                    int leftover = items % 64;

                    MutableComponent text = Component
                            .literal(String.format("Stacks: %d | Items: %d.", stacks, leftover));
                    info(text);
                    return SINGLE_SUCCESS;
                }));
    }
}
