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

package ua.nanit.limbo.configuration.serializers;

import org.spongepowered.configurate.ConfigurationNode;
import org.spongepowered.configurate.serialize.SerializationException;
import org.spongepowered.configurate.serialize.TypeSerializer;
import ua.nanit.limbo.server.data.EffectType;
import ua.nanit.limbo.server.data.PlayerEffect;

import java.lang.reflect.Type;
import java.util.Locale;

public class PlayerEffectSerializer implements TypeSerializer<PlayerEffect> {

    @Override
    public PlayerEffect deserialize(Type type, ConfigurationNode node) throws SerializationException {
        ConfigurationNode typeNode = node.node("type");
        String name = typeNode.getString("").trim().toUpperCase(Locale.ROOT);
        if (name.startsWith("MINECRAFT:")) {
            name = name.substring("MINECRAFT:".length());
        }
        // The vanilla effect was called "unluck" before being renamed to "bad_luck".
        if (name.equals("UNLUCK")) {
            name = "BAD_LUCK";
        }

        EffectType effectType;
        try {
            effectType = EffectType.valueOf(name);
        } catch (IllegalArgumentException e) {
            throw new SerializationException(typeNode, String.class, "Unknown player effect type: " + name);
        }

        ConfigurationNode levelNode = node.node("level");
        int level = levelNode.get(Integer.class, 1);
        if (level < 1 || level > 256) {
            throw new SerializationException(levelNode, Integer.class, "Effect level must be between 1 and 256");
        }

        return new PlayerEffect(effectType, level,
                node.node("particles").get(Boolean.class, false),
                node.node("icon").get(Boolean.class, false));
    }

    @Override
    public void serialize(Type type, PlayerEffect effect, ConfigurationNode node) throws SerializationException {
        if (effect == null) {
            node.raw(null);
            return;
        }
        node.node("type").set(effect.type().name());
        node.node("level").set(effect.level());
        node.node("particles").set(effect.particles());
        node.node("icon").set(effect.icon());
    }
}
