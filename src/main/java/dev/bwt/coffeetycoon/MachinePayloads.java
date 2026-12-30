package dev.bwt.coffeetycoon;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public final class MachinePayloads {
    private MachinePayloads() {}

    public record OpenMachineS2C(BlockPos pos) implements CustomPayload {
        public static final Id<OpenMachineS2C> ID = new Id<>(Identifier.of(BwtCoffeeTycoon.MOD_ID, "open_machine"));
        public static final PacketCodec<RegistryByteBuf, OpenMachineS2C> CODEC =
                PacketCodec.tuple(BlockPos.PACKET_CODEC, OpenMachineS2C::pos, OpenMachineS2C::new);
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }

    public record MachineActionC2S(BlockPos pos, int action) implements CustomPayload {
        public static final Id<MachineActionC2S> ID = new Id<>(Identifier.of(BwtCoffeeTycoon.MOD_ID, "machine_action"));
        public static final PacketCodec<RegistryByteBuf, MachineActionC2S> CODEC =
                PacketCodec.tuple(BlockPos.PACKET_CODEC, MachineActionC2S::pos,
                        PacketCodecs.VAR_INT, MachineActionC2S::action, MachineActionC2S::new);
        @Override public Id<? extends CustomPayload> getId() { return ID; }
    }
}
