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

package ua.nanit.limbo.server.data;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import ua.nanit.limbo.protocol.registry.Version;

/** Vanilla mob-effect registry IDs for Minecraft 1.21 and newer. */
@Getter
@RequiredArgsConstructor
public enum EffectType {
    SPEED(0),
    SLOWNESS(1),
    HASTE(2),
    MINING_FATIGUE(3),
    STRENGTH(4),
    INSTANT_HEALTH(5),
    INSTANT_DAMAGE(6),
    JUMP_BOOST(7),
    NAUSEA(8),
    REGENERATION(9),
    RESISTANCE(10),
    FIRE_RESISTANCE(11),
    WATER_BREATHING(12),
    INVISIBILITY(13),
    BLINDNESS(14),
    NIGHT_VISION(15),
    HUNGER(16),
    WEAKNESS(17),
    POISON(18),
    WITHER(19),
    HEALTH_BOOST(20),
    ABSORPTION(21),
    SATURATION(22),
    GLOWING(23),
    LEVITATION(24),
    LUCK(25),
    BAD_LUCK(26),
    SLOW_FALLING(27),
    CONDUIT_POWER(28),
    DOLPHINS_GRACE(29),
    BAD_OMEN(30),
    HERO_OF_THE_VILLAGE(31),
    DARKNESS(32),
    TRIAL_OMEN(33),
    RAID_OMEN(34),
    WIND_CHARGED(35),
    WEAVING(36),
    OOZING(37),
    INFESTED(38),
    BREATH_OF_THE_NAUTILUS(39);

    private final int id;

    public boolean isSupported(Version version) {
        if (version == Version.V1_16_4) {
            return id <= HERO_OF_THE_VILLAGE.id;
        }
        return version.moreOrEqual(this == BREATH_OF_THE_NAUTILUS ? Version.V1_21_11 : Version.V1_21);
    }
}
