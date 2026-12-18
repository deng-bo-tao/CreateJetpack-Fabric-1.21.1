package com.possible_triangle.create_jetpack.config

import com.possible_triangle.create_jetpack.CJConstants
import fuzs.forgeconfigapiport.fabric.api.forge.v4.ForgeConfigRegistry
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking
import net.minecraft.server.level.ServerPlayer
import net.minecraftforge.common.ForgeConfigSpec
import net.minecraftforge.fml.config.ModConfig

object Configs {
    @Suppress("ktlint:standard:property-naming")
    var SERVER_SPEC: ForgeConfigSpec
        private set

    @Suppress("ktlint:standard:property-naming")
    private var LOCAL_SERVER: ServerConfig

    @Suppress("ktlint:standard:property-naming")
    internal var SYNCED_SERVER: IServerConfig? = null

    val SERVER: IServerConfig
        get() = SYNCED_SERVER ?: LOCAL_SERVER

    @Suppress("ktlint:standard:property-naming")
    var CLIENT_SPEC: ForgeConfigSpec
        private set

    @Suppress("ktlint:standard:property-naming")
    var CLIENT: ClientConfig
        private set

    init {
        with(ForgeConfigSpec.Builder().configure { ServerConfig(it) }) {
            LOCAL_SERVER = left
            SERVER_SPEC = right
        }

        with(ForgeConfigSpec.Builder().configure { ClientConfig(it) }) {
            CLIENT = left
            CLIENT_SPEC = right
        }
    }

    private fun syncConfig(player: ServerPlayer) {
        CJConstants.LOGGER.debug("Sending server config to ${player.scoreboardName}")
        Network.send(SyncConfigMessage(LOCAL_SERVER), player)
    }

    @JvmStatic
    fun register() {
        PayloadTypeRegistry.playS2C().register(SyncConfigMessage.TYPE, SyncConfigMessage.STREAM_CODEC)
        ForgeConfigRegistry.INSTANCE.register(CJConstants.MOD_ID, ModConfig.Type.COMMON, SERVER_SPEC)
        ForgeConfigRegistry.INSTANCE.register(CJConstants.MOD_ID, ModConfig.Type.CLIENT, CLIENT_SPEC)

        ServerPlayConnectionEvents.JOIN.register { handler, _, _ ->
            syncConfig(handler.player)
        }
    }

    object Network {
        fun send(
            message: SyncConfigMessage,
            player: ServerPlayer,
        ) {
            ServerPlayNetworking.send(player, message)
        }

        fun registerReceiver() {
            ClientPlayNetworking.registerGlobalReceiver(SyncConfigMessage.TYPE) { message, context ->
                context.client().execute { message.handle() }
            }
        }
    }
}
