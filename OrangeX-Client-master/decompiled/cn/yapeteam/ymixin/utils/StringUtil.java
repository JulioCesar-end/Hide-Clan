package cn.yapeteam.ymixin.utils;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

public class StringUtil {
    public static String[] split(@NotNull String str, String splitter) {
        if (!str.contains(splitter)) {
            return new String[0];
        }
        ArrayList<String> result = new ArrayList<String>();
        int startIndex = 0;
        int splitterLength = splitter.length();
        while (true) {
            int index;
            if ((index = str.indexOf(splitter, startIndex)) == -1) break;
            result.add(str.substring(startIndex, index));
            startIndex = index + splitterLength;
        }
        result.add(str.substring(startIndex));
        return result.toArray(new String[0]);
    }
}
