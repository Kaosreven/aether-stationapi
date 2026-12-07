package io.github.kaosreven.aether.util;

import io.github.kaosreven.aether.entity.living.EntityFlyingCow;
import io.github.kaosreven.aether.entity.living.EntityMoa;
import io.github.kaosreven.aether.entity.living.EntityPhyg;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.util.ScreenScaler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.ClientPlayerEntity;
import org.lwjgl.opengl.GL11;

public class JumpsDisplay {
    static int jumps;
    static int maxJumps;
    public static void gui(Minecraft client, InGameHud hud) {
        ScreenScaler screenScaler = new ScreenScaler(client.options, client.displayWidth, client.displayHeight);

        ClientPlayerEntity player = client.player;
        Entity vehicle = player.vehicle;

        if (vehicle instanceof EntityMoa moa) {
            maxJumps = moa.colour.jumps;
            jumps = maxJumps - moa.jrem;
        } else if (vehicle instanceof EntityPhyg phyg) {
            maxJumps = phyg.jumps;
            jumps = maxJumps - phyg.jrem;
        } else if (vehicle instanceof EntityFlyingCow cow) {
            maxJumps = cow.jumps;
            jumps = maxJumps - cow.jrem;
        } else {
            return;
        }

        GL11.glBindTexture(3553, client.textureManager.getTextureId("aether:stationapi/textures/gui/jumps.png"));

        int offset = 1;
        if (player.getTotalArmorDurability() == 0) {
            offset--;
        }
        for (int position = 0; position < maxJumps; ++position) {
            int yOffset = screenScaler.getScaledHeight() - 32 - ((offset) * 10) - 2;
            int xOffset = screenScaler.getScaledWidth() / 2 + 12 + (10 * (8 - maxJumps)) + (position * 10);
            if (position < jumps) {
                hud.drawTexture(xOffset, yOffset, 10, 0, 10, 11); // can't Jump
            } else {
                hud.drawTexture(xOffset, yOffset, 0, 0, 10, 11); // canJump
            }
        }
        GL11.glBindTexture(3553, client.textureManager.getTextureId("/gui/icons.png"));
    }
}
