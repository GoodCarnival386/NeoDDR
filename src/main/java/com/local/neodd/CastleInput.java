package com.local.neodd;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.game.ClientboundStopSoundPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

import java.util.function.Supplier;

public record CastleInput(int key) implements CustomPacketPayload {
    public static final Type<CastleInput> TYPE = new Type<>(NeoDDR.id("castle_input"));
    private static final StreamCodec<RegistryFriendlyByteBuf, CastleInput> CODEC =
            StreamCodec.composite(ByteBufCodecs.VAR_INT, CastleInput::key, CastleInput::new);
    private static final int[] SEQUENCE = {0, 0, 1, 1, 2, 3, 2, 3, 4, 5, 6};
    private static final Supplier<AttachmentType<InputState>> STATE = RegrowthProgress.ATTACHMENTS.register("castle_input",
            () -> AttachmentType.builder(InputState::new).build());

    public static void registerEvents(net.neoforged.bus.api.IEventBus modBus) {
        modBus.addListener(CastleInput::register);
    }

    private static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(TYPE, CODEC, (payload, context) -> {
            if (context.player() instanceof ServerPlayer player) handle(player, payload.key());
        });
    }

    static void reset(ServerPlayer player) {
        player.removeData(STATE);
        player.connection.send(new ClientboundStopSoundPacket(NeoDDR.id("castle"), SoundSource.RECORDS));
    }

    public static void handle(ServerPlayer player, int key) {
        if (key < 0 || key > 6 || !player.isAlive() || player.isSpectator()
                || !player.getMainHandItem().is(ModItems.CASTLE.get())) return;
        var state = player.getData(STATE);
        long now = player.level().getGameTime();
        if (state.lastKey == now) return;
        if (now - state.lastKey > 200 || player.getMainHandItem() != state.stack) state.next = 0;
        state.lastKey = now;
        state.stack = player.getMainHandItem();
        state.next = key == SEQUENCE[state.next] ? state.next + 1 : key == SEQUENCE[0] ? 1 : 0;
        if (state.next == SEQUENCE.length) {
            state.next = 0;
            player.level().playSound(null, player.blockPosition(), ModSounds.CASTLE.get(), SoundSource.RECORDS, 1F, 1F);
            player.displayClientMessage(Component.translatable("item.neoddr.castle.playing"), true);
            RegrowthProgress.award(player, "cracked_code");
        }
    }

    @Override
    public Type<CastleInput> type() { return TYPE; }

    private static final class InputState {
        int next;
        long lastKey = -201;
        net.minecraft.world.item.ItemStack stack;
    }
}