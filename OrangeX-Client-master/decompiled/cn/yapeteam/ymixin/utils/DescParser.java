package cn.yapeteam.ymixin.utils;

import cn.yapeteam.ymixin.utils.Mapper;
import cn.yapeteam.ymixin.utils.StringUtil;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DescParser {
    public static String mapDesc(String content) {
        if (content.contains("(")) {
            return new LMethodDesc(content).map();
        }
        return new LFieldDesc(content).map();
    }

    public static String replaceFirst(String string, CharSequence target, CharSequence replacement) {
        return Pattern.compile(target.toString(), 16).matcher(string).replaceFirst(Matcher.quoteReplacement(replacement.toString()));
    }

    public static String cutBetween(String content, char start, char end) {
        char[] chars = content.toCharArray();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < chars.length; ++i) {
            char c = chars[i];
            if (c != start) continue;
            ++i;
            while (chars[i] != end) {
                builder.append(chars[i]);
                ++i;
            }
            return builder.toString();
        }
        return "";
    }

    public static String[] parseType(String content) {
        char[] chars = content.toCharArray();
        ArrayList<String> types = new ArrayList<String>();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < chars.length; ++i) {
            char c = chars[i];
            if (c != 'L') continue;
            ++i;
            while (chars[i] != ';') {
                builder.append(chars[i]);
                ++i;
            }
            types.add(builder.toString());
            builder = new StringBuilder();
        }
        return types.toArray(new String[0]);
    }

    static class LFieldDesc {
        String source;
        String type;

        public LFieldDesc(String content) {
            this.source = content;
            String[] values = DescParser.parseType(content);
            this.type = values.length > 0 ? values[0] : "";
        }

        public String map() {
            return this.source.replace(this.type, Mapper.map(null, this.type, null, Mapper.Type.Class));
        }
    }

    static class LMethodDesc {
        String source;
        String[] paramTypes;
        String returnType;

        public LMethodDesc(String content) {
            this.source = content;
            this.paramTypes = DescParser.parseType(DescParser.cutBetween(content, '(', ')'));
            String[] returnType = DescParser.parseType(StringUtil.split(content, ")")[1]);
            this.returnType = returnType.length > 0 ? returnType[0] : "";
        }

        public String map() {
            String result = this.source;
            for (String paramType : this.paramTypes) {
                result = DescParser.replaceFirst(result, paramType, Mapper.map(null, paramType, null, Mapper.Type.Class));
            }
            result = result.replace(this.returnType, Mapper.map(null, this.returnType, null, Mapper.Type.Class));
            return result;
        }
    }
}
