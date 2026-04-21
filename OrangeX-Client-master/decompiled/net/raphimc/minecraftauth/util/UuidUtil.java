package net.raphimc.minecraftauth.util;

import java.util.UUID;

public class UuidUtil {
    private static final String UNDASHED_UUID_REGEX = "(\\p{XDigit}{8})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}{4})(\\p{XDigit}+)";
    private static final String DASHED_UUID_REGEX = "(\\p{XDigit}{8})-(\\p{XDigit}{4})-(\\p{XDigit}{4})-(\\p{XDigit}{4})-(\\p{XDigit}+)";

    public static UUID fromUndashedString(String s) {
        if (s != null) {
            return UUID.fromString(s.replaceFirst(UNDASHED_UUID_REGEX, "$1-$2-$3-$4-$5"));
        }
        return null;
    }

    public static String toUndashedString(UUID uuid) {
        if (uuid != null) {
            return uuid.toString().replace("-", "");
        }
        return null;
    }

    public static boolean isUndashedUuid(String s) {
        return s.matches(UNDASHED_UUID_REGEX);
    }

    public static boolean isDashedUuid(String s) {
        return s.matches(DASHED_UUID_REGEX);
    }
}
