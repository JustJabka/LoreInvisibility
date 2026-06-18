package justjabka.LoreInvisibility;

import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import justjabka.LoreInvisibility.commands.InvisibilityCommand;

@SuppressWarnings("UnstableApiUsage")
class LoreInvisibilityBootstrap implements PluginBootstrap {

    @Override
    public void bootstrap(final BootstrapContext context) {
        context.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, commands -> {
            Commands registrar = commands.registrar();

            InvisibilityCommand.register(registrar);
        });
    }
}
