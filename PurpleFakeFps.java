
package gracix52.purple;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

import java.util.Random;

public class PurpleFakeFps implements ClientModInitializer {

    private static final Random RANDOM = new Random();
    private static int fakeFps = 2750;
    private static long lastUpdate = 0L;

    @Override
    public void onInitializeClient() {

        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath(
                "purple_fakefps",
                "fake_fps"
            ),
            (graphics, deltaTracker) -> {

                Minecraft mc = Minecraft.getInstance();

                long now = System.currentTimeMillis();

                if (now - lastUpdate >= 900L) {
                    fakeFps = 2500 + RANDOM.nextInt(501);
                    lastUpdate = now;
                }

                graphics.drawString(
                    mc.font,
                    "Boost FPS: " + fakeFps,
                    5,
                    5,
                    0xFFB05CFF,
                    true
                );

                graphics.drawString(
                    mc.font,
                    "GRACIX52",
                    5,
                    16,
                    0xFFD8B5FF,
                    true
                );
            }
        );
    }
}
