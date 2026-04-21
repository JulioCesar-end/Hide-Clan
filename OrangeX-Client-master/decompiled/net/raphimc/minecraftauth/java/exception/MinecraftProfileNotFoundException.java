package net.raphimc.minecraftauth.java.exception;

import net.raphimc.minecraftauth.java.exception.MinecraftServicesRequestException;

public class MinecraftProfileNotFoundException
extends MinecraftServicesRequestException {
    public MinecraftProfileNotFoundException(MinecraftServicesRequestException e) {
        super(e.getResponse(), e.getError(), "Your account doesn't have a Minecraft profile. Please log in to Minecraft and set up your profile.");
    }
}
