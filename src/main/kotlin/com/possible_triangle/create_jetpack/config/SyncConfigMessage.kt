package com.possible_triangle.create_jetpack.config

import com.possible_triangle.create_jetpack.CJConstants
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.network.RegistryFriendlyByteBuf
import net.minecraft.network.codec.StreamCodec
import net.minecraft.network.protocol.common.custom.CustomPacketPayload
import net.minecraft.resources.ResourceLocation

class SyncConfigMessage(
    private val config: IServerConfig,
) : CustomPacketPayload {
    override fun type(): CustomPacketPayload.Type<SyncConfigMessage> = TYPE

    companion object {
        val TYPE =
            CustomPacketPayload.Type<SyncConfigMessage>(
                ResourceLocation.fromNamespaceAndPath(CJConstants.MOD_ID, "sync_config"),
            )

        val STREAM_CODEC: StreamCodec<RegistryFriendlyByteBuf, SyncConfigMessage> =
            StreamCodec.of(
                { buf, message -> message.encode(buf) },
                { buf -> decode(buf) },
            )

        fun decode(buf: FriendlyByteBuf): SyncConfigMessage {
            val config =
                SyncedConfig(
                    secondsPerTank = buf.readInt(),
                    secondsPerTankHover = buf.readInt(),
                    horizontalSpeed = buf.readDouble(),
                    verticalSpeed = buf.readDouble(),
                    acceleration = buf.readDouble(),
                    hoverSpeed = buf.readDouble(),
                    swimModifier = buf.readDouble(),
                    elytraBoost = buf.readDouble(),
                    heightAboveGroundLimit = if (buf.readBoolean()) buf.readVarInt() else null,
                    enchantments =
                        EnchantmentConfig(
                            buf.readList(FriendlyByteBuf::readUtf),
                            buf.readBoolean(),
                        ),
                )
            return SyncConfigMessage(config)
        }
    }

    fun encode(buf: FriendlyByteBuf) {
        buf.writeInt(config.secondsPerTank)
        buf.writeInt(config.secondsPerTankHover)
        buf.writeDouble(config.horizontalSpeed)
        buf.writeDouble(config.verticalSpeed)
        buf.writeDouble(config.acceleration)
        buf.writeDouble(config.hoverSpeed)
        buf.writeDouble(config.swimModifier)
        buf.writeDouble(config.elytraBoost)
        buf.writeBoolean(config.heightAboveGroundLimit != null)
        config.heightAboveGroundLimit?.let(buf::writeVarInt)
        config.enchantments.let {
            buf.writeCollection(it.ids, FriendlyByteBuf::writeUtf)
            buf.writeBoolean(it.isBlacklist)
        }
    }

    fun handle() {
        CJConstants.LOGGER.debug("Hover speed: ${config.hoverSpeed}")
        Configs.SYNCED_SERVER = config
    }
}
