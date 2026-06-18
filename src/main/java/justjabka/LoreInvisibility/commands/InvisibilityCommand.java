package justjabka.LoreInvisibility.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.command.brigadier.argument.ArgumentTypes;
import io.papermc.paper.command.brigadier.argument.resolvers.selector.PlayerSelectorArgumentResolver;
import justjabka.LoreInvisibility.LoreInvisibility;
import justjabka.LoreInvisibility.managers.InvisibilityManager;
import org.bukkit.entity.Player;

public class InvisibilityCommand {
    public static void register(Commands registrar) {
        registrar.register(
                Commands.literal("invisibility")
                        .requires(stack -> stack.getSender().hasPermission("%s.admin".formatted(LoreInvisibility.NAMESPACE)))
                        .then(Commands.argument("state", BoolArgumentType.bool())
                                .then(Commands.argument("target", ArgumentTypes.player())
                                        .executes(InvisibilityCommand::changeState)
                                )
                        ).build()
        );
    }

    private static int changeState(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        final PlayerSelectorArgumentResolver targetResolver = ctx.getArgument("target", PlayerSelectorArgumentResolver.class);
        final Player target = targetResolver.resolve(ctx.getSource()).getFirst();

        boolean state = ctx.getArgument("state", boolean.class);

        InvisibilityManager.changeInvisibilityStatus(target, state);

        return Command.SINGLE_SUCCESS;
    }
}
