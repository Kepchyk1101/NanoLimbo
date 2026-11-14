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

import lombok.Getter;
import lombok.NonNull;
import ua.nanit.limbo.connection.ClientConnection;
import ua.nanit.limbo.protocol.ByteMessage;
import ua.nanit.limbo.protocol.PacketIn;
import ua.nanit.limbo.protocol.registry.Version;
import ua.nanit.limbo.server.LimboServer;

@Getter
public class PacketChatInput implements PacketIn {

    private String message;

    @Override
    public void decode(@NonNull ByteMessage msg, @NonNull Version version) {
        message = msg.readString(256);
        if (version == Version.V1_16_4) {
            return; // Legacy chat contains only the message, without signing fields.
        }
        // Consume signing and acknowledgement fields; the message is not broadcast.
        msg.skipBytes(Long.BYTES * 2); // Timestamp and salt.
        if (msg.readBoolean()) {
            msg.skipBytes(256); // Optional message signature.
        }
        msg.readVarInt(); // Last-seen message offset.
        msg.skipBytes(3); // Acknowledged messages bit set (20 bits).
        if (version.moreOrEqual(Version.V1_21_5)) {
            msg.skipBytes(1); // Last-seen messages checksum.
        }
    }

    @Override
    public void handle(@NonNull ClientConnection conn, @NonNull LimboServer server) {
        server.getPacketHandler().handle(conn, this);
    }
}
