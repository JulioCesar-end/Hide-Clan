package net.raphimc.minecraftauth.util;

public class StringUtil {
    public static String emptyToNull(String s) {
        if (s == null || s.isEmpty() || s.trim().isEmpty()) {
            return null;
        }
        return s;
    }
}
