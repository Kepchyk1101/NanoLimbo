/*
 * Copyright (C) 2020 Nan1t
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package ua.nanit.limbo.protocol.packets.play;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import ua.nanit.limbo.protocol.ByteMessage;
import ua.nanit.limbo.protocol.PacketOut;
import ua.nanit.limbo.protocol.registry.Version;

@AllArgsConstructor
@NoArgsConstructor
public class PacketEmptyChunkLegacy implements PacketOut {

    private static final CompoundBinaryTag HEIGHTMAPS = CompoundBinaryTag.builder()
            .putLongArray("MOTION_BLOCKING", new long[37])
            .putLongArray("WORLD_SURFACE", new long[37])
            .build();

    private int x;
    private int z;

    @Override
    public void encode(@NonNull ByteMessage msg, @NonNull Version version) {
        msg.writeInt(x);
        msg.writeInt(z);
        msg.writeBoolean(true); // Full chunk, so the client creates a loaded chunk.
        msg.writeVarInt(0); // No non-empty block sections.
        msg.writeCompoundTag(HEIGHTMAPS, version);
        msg.writeVarInt(1024); // 4 x 4 biome cells over 64 vertical layers.
        for (int i = 0; i < 1024; i++) {
            msg.writeVarInt(0);
        }
        msg.writeVarInt(0); // No section data.
        msg.writeVarInt(0); // No block entities.
    }
}
