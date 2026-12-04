package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class y21 {
    public static final Pattern a = Pattern.compile("\\b((?:seg-\\d+(?:_\\d+)?|\\d+)\\.js)");

    public static final String a(String str, ReadableArray readableArray) {
        String str2;
        String string;
        readableArray.getClass();
        StringBuilder sb = new StringBuilder(str);
        sb.append(", stack:\n");
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = readableArray.getMap(i);
            if (map != null) {
                sb.append(map.getString("methodName"));
                sb.append("@");
                if (map.hasKey("file") && !map.isNull("file") && map.getType("file") == ReadableType.String && (string = map.getString("file")) != null) {
                    Matcher matcher = a.matcher(string);
                    if (matcher.find()) {
                        str2 = matcher.group(1) + ":";
                        sb.append(str2);
                        if (map.hasKey("lineNumber") || map.isNull("lineNumber") || map.getType("lineNumber") != ReadableType.Number) {
                            sb.append(-1);
                        } else {
                            sb.append(map.getInt("lineNumber"));
                        }
                        if (map.hasKey("column") && !map.isNull("column") && map.getType("column") == ReadableType.Number) {
                            sb.append(":");
                            sb.append(map.getInt("column"));
                        }
                        sb.append("\n");
                    }
                }
                str2 = "";
                sb.append(str2);
                if (map.hasKey("lineNumber")) {
                }
                sb.append(-1);
                if (map.hasKey("column")) {
                    sb.append(":");
                    sb.append(map.getInt("column"));
                }
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
