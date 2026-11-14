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
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import ua.nanit.limbo.protocol.ByteMessage;
import ua.nanit.limbo.protocol.PacketOut;
import ua.nanit.limbo.protocol.registry.Version;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PacketEntityEffect implements PacketOut {

    private int entityId;
    private int effectId;
    private int amplifier;
    private boolean particles;
    private boolean icon;

    @Override
    public void encode(@NonNull ByteMessage msg, @NonNull Version version) {
        msg.writeVarInt(entityId);
        if (version == Version.V1_16_4) {
            // 1.16.4/1.16.5 use one-based effect IDs and byte-sized amplifiers.
            msg.writeByte(effectId + 1);
            msg.writeByte(amplifier);
            msg.writeVarInt(Integer.MAX_VALUE); // About 3.4 years; -1 is not infinite here.
        } else {
            msg.writeVarInt(effectId);
            msg.writeVarInt(amplifier);
            msg.writeVarInt(-1); // Infinite duration.
        }
        msg.writeByte((particles ? 0x02 : 0) | (icon ? 0x04 : 0));
    }
}
