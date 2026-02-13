package com.lices.nocheattp;

import org.slf4j.Logger;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.logging.LogUtils;

import net.minecraft.commands.CommandSourceStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

import java.lang.reflect.Field;
import java.util.function.Predicate;

@Mod(LicesNoCheatTP.MODID)
public class LicesNoCheatTP {
    public static final String MODID = "licesnocheattp";
    public static final Logger LOGGER = LogUtils.getLogger();

    public LicesNoCheatTP(IEventBus modEventBus, ModContainer modContainer) {
        NeoForge.EVENT_BUS.register(this);
        LOGGER.info("Lice's No Cheat TP carregado!");
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        removePermissionRequirement(dispatcher, "tp");
        removePermissionRequirement(dispatcher, "teleport");
        
        LOGGER.info("Comandos /tp e /teleport liberados sem cheats!");
    }

    private void removePermissionRequirement(CommandDispatcher<CommandSourceStack> dispatcher, String commandName) {
        CommandNode<CommandSourceStack> node = dispatcher.getRoot().getChild(commandName);
        if (node != null) {
            try {
                Field requirementField = CommandNode.class.getDeclaredField("requirement");
                requirementField.setAccessible(true);
                requirementField.set(node, (Predicate<CommandSourceStack>) source -> true);
                LOGGER.info("Permissão removida do comando /{}", commandName);
            } catch (Exception e) {
                LOGGER.error("Erro ao remover permissão do comando /{}: {}", commandName, e.getMessage());
            }
        }
    }
}
