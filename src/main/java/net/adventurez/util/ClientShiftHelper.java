package net.adventurez.util;

import net.neoforged.fml.loading.FMLEnvironment;

public final class ClientShiftHelper {

    private ClientShiftHelper() {
    }

    public static boolean hasShiftDown() {
        return FMLEnvironment.dist.isClient() && ClientAccess.hasShiftDown();
    }

    private static final class ClientAccess {
        private static boolean hasShiftDown() {
            return net.minecraft.client.gui.screens.Screen.hasShiftDown();
        }
    }
}
