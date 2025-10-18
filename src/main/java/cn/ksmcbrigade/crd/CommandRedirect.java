package cn.ksmcbrigade.crd;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.logging.LogUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import org.slf4j.Logger;

import java.util.Map;

@Mod(CommandRedirect.MOD_ID)
public class CommandRedirect {

    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "cred";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public CommandRedirect() {
        MinecraftForge.EVENT_BUS.register(this);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT,Config.CLIENT_SPEC);
    }
    
    @SubscribeEvent
    public void registerCommands(RegisterCommandsEvent event){
        register(Config.COMMANDS,event.getDispatcher());
    }

    @SubscribeEvent
    public void registerClientCommands(RegisterClientCommandsEvent event){
        register(Config.CLIENT_COMMANDS,event.getDispatcher());
    }

    private void register(ForgeConfigSpec.ConfigValue<String> config, CommandDispatcher<CommandSourceStack> dispatcher){
        Map<String,String> map = Config.getCommandRedirectMap(config);
        for (String string : map.keySet()) {
            CommandNode<CommandSourceStack> command = dispatcher.getRoot().getChild(string);
            if(command!=null){
                dispatcher.register(Commands.literal(map.get(string)).requires(command.getRequirement()).redirect(command));
            }
            else{
                LOGGER.warn("Can't find the command: {}",string);
            }
        }
    }
}
