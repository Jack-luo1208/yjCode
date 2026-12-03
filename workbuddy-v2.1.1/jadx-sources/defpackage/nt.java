package defpackage;

import android.graphics.Color;
import com.facebook.imageutils.JfifUtil;
import com.swmansion.worklets.networking.Utf8Validator;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class nt {
    public static final LinkedHashMap a;
    public static final gh2 b;
    public static final gh2 c;
    public static final gh2 d;
    public static final gh2 e;
    public static final gh2 f;
    public static final gh2 g;
    public static final gh2 h;
    public static final gh2 i;

    static {
        Pair pair = new Pair("aliceblue", new Integer[]{240, 248, 255, 255});
        Pair pair2 = new Pair("antiquewhite", new Integer[]{250, 235, Integer.valueOf(JfifUtil.MARKER_RST7), 255});
        Pair pair3 = new Pair("aqua", new Integer[]{0, 255, 255, 255});
        Pair pair4 = new Pair("aquamarine", new Integer[]{127, 255, 212, 255});
        Pair pair5 = new Pair("azure", new Integer[]{240, 255, 255, 255});
        Pair pair6 = new Pair("beige", new Integer[]{245, 245, 220, 255});
        Pair pair7 = new Pair("bisque", new Integer[]{255, 228, 196, 255});
        Pair pair8 = new Pair("black", new Integer[]{0, 0, 0, 255});
        Pair pair9 = new Pair("blanchedalmond", new Integer[]{255, 235, 205, 255});
        Pair pair10 = new Pair("blue", new Integer[]{0, 0, 255, 255});
        Pair pair11 = new Pair("blueviolet", new Integer[]{138, 43, 226, 255});
        Pair pair12 = new Pair("brown", new Integer[]{165, 42, 42, 255});
        Pair pair13 = new Pair("burlywood", new Integer[]{222, 184, 135, 255});
        Pair pair14 = new Pair("cadetblue", new Integer[]{95, 158, 160, 255});
        Pair pair15 = new Pair("chartreuse", new Integer[]{127, 255, 0, 255});
        Pair pair16 = new Pair("chocolate", new Integer[]{210, 105, 30, 255});
        Pair pair17 = new Pair("coral", new Integer[]{255, 127, 80, 255});
        Pair pair18 = new Pair("cornflowerblue", new Integer[]{100, 149, 237, 255});
        Pair pair19 = new Pair("cornsilk", new Integer[]{255, 248, 220, 255});
        Pair pair20 = new Pair("crimson", new Integer[]{220, 20, 60, 255});
        Pair pair21 = new Pair("cyan", new Integer[]{0, 255, 255, 255});
        Pair pair22 = new Pair("darkblue", new Integer[]{0, 0, 139, 255});
        Pair pair23 = new Pair("darkcyan", new Integer[]{0, 139, 139, 255});
        Pair pair24 = new Pair("darkgoldenrod", new Integer[]{184, 134, 11, 255});
        Pair pair25 = new Pair("darkgray", new Integer[]{169, 169, 169, 255});
        Pair pair26 = new Pair("darkgreen", new Integer[]{0, 100, 0, 255});
        Pair pair27 = new Pair("darkgrey", new Integer[]{169, 169, 169, 255});
        Pair pair28 = new Pair("darkkhaki", new Integer[]{189, 183, 107, 255});
        Pair pair29 = new Pair("darkmagenta", new Integer[]{139, 0, 139, 255});
        Pair pair30 = new Pair("darkolivegreen", new Integer[]{85, 107, 47, 255});
        Pair pair31 = new Pair("darkorange", new Integer[]{255, 140, 0, 255});
        Pair pair32 = new Pair("darkorchid", new Integer[]{153, 50, 204, 255});
        Pair pair33 = new Pair("darkred", new Integer[]{139, 0, 0, 255});
        Pair pair34 = new Pair("darksalmon", new Integer[]{233, 150, 122, 255});
        Pair pair35 = new Pair("darkseagreen", new Integer[]{143, 188, 143, 255});
        Pair pair36 = new Pair("darkslateblue", new Integer[]{72, 61, 139, 255});
        Pair pair37 = new Pair("darkslategray", new Integer[]{47, 79, 79, 255});
        Pair pair38 = new Pair("darkslategrey", new Integer[]{47, 79, 79, 255});
        Pair pair39 = new Pair("darkturquoise", new Integer[]{0, 206, 209, 255});
        Pair pair40 = new Pair("darkviolet", new Integer[]{148, 0, 211, 255});
        Pair pair41 = new Pair("deeppink", new Integer[]{255, 20, 147, 255});
        Pair pair42 = new Pair("deepskyblue", new Integer[]{0, Integer.valueOf(Utf8Validator.CONTINUATION_UPPER), 255, 255});
        Pair pair43 = new Pair("dimgray", new Integer[]{105, 105, 105, 255});
        Pair pair44 = new Pair("dimgrey", new Integer[]{105, 105, 105, 255});
        Pair pair45 = new Pair("dodgerblue", new Integer[]{30, 144, 255, 255});
        Pair pair46 = new Pair("firebrick", new Integer[]{178, 34, 34, 255});
        Pair pair47 = new Pair("floralwhite", new Integer[]{255, 250, 240, 255});
        Pair pair48 = new Pair("forestgreen", new Integer[]{34, 139, 34, 255});
        Pair pair49 = new Pair("fuchsia", new Integer[]{255, 0, 255, 255});
        Pair pair50 = new Pair("gainsboro", new Integer[]{220, 220, 220, 255});
        Pair pair51 = new Pair("ghostwhite", new Integer[]{248, 248, 255, 255});
        Pair pair52 = new Pair("gold", new Integer[]{255, Integer.valueOf(JfifUtil.MARKER_RST7), 0, 255});
        Pair pair53 = new Pair("goldenrod", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOS), 165, 32, 255});
        Pair pair54 = new Pair("gray", new Integer[]{128, 128, 128, 255});
        Pair pair55 = new Pair("green", new Integer[]{0, 128, 0, 255});
        Pair pair56 = new Pair("greenyellow", new Integer[]{173, 255, 47, 255});
        Pair pair57 = new Pair("grey", new Integer[]{128, 128, 128, 255});
        Pair pair58 = new Pair("honeydew", new Integer[]{240, 255, 240, 255});
        Pair pair59 = new Pair("hotpink", new Integer[]{255, 105, 180, 255});
        Pair pair60 = new Pair("indianred", new Integer[]{205, 92, 92, 255});
        Pair pair61 = new Pair("indigo", new Integer[]{75, 0, 130, 255});
        Pair pair62 = new Pair("ivory", new Integer[]{255, 255, 240, 255});
        Pair pair63 = new Pair("khaki", new Integer[]{240, 230, 140, 255});
        Pair pair64 = new Pair("lavender", new Integer[]{230, 230, 250, 255});
        Pair pair65 = new Pair("lavenderblush", new Integer[]{255, 240, 245, 255});
        Pair pair66 = new Pair("lawngreen", new Integer[]{124, 252, 0, 255});
        Pair pair67 = new Pair("lemonchiffon", new Integer[]{255, 250, 205, 255});
        Pair pair68 = new Pair("lightblue", new Integer[]{173, Integer.valueOf(JfifUtil.MARKER_SOI), 230, 255});
        Pair pair69 = new Pair("lightcoral", new Integer[]{240, 128, 128, 255});
        Pair pair70 = new Pair("lightcyan", new Integer[]{224, 255, 255, 255});
        Pair pair71 = new Pair("lightgoldenrodyellow", new Integer[]{250, 250, 210, 255});
        Pair pair72 = new Pair("lightgray", new Integer[]{211, 211, 211, 255});
        Pair pair73 = new Pair("lightgreen", new Integer[]{144, 238, 144, 255});
        Pair pair74 = new Pair("lightgrey", new Integer[]{211, 211, 211, 255});
        Pair pair75 = new Pair("lightpink", new Integer[]{255, 182, 193, 255});
        Pair pair76 = new Pair("lightsalmon", new Integer[]{255, 160, 122, 255});
        Pair pair77 = new Pair("lightseagreen", new Integer[]{32, 178, 170, 255});
        Pair pair78 = new Pair("lightskyblue", new Integer[]{135, 206, 250, 255});
        Pair pair79 = new Pair("lightslategray", new Integer[]{119, 136, 153, 255});
        Pair pair80 = new Pair("lightslategrey", new Integer[]{119, 136, 153, 255});
        Pair pair81 = new Pair("lightsteelblue", new Integer[]{176, 196, 222, 255});
        Pair pair82 = new Pair("lightyellow", new Integer[]{255, 255, 224, 255});
        Pair pair83 = new Pair("lime", new Integer[]{0, 255, 0, 255});
        Pair pair84 = new Pair("limegreen", new Integer[]{50, 205, 50, 255});
        Pair pair85 = new Pair("linen", new Integer[]{250, 240, 230, 255});
        Pair pair86 = new Pair("magenta", new Integer[]{255, 0, 255, 255});
        Pair pair87 = new Pair("maroon", new Integer[]{128, 0, 0, 255});
        Pair pair88 = new Pair("mediumaquamarine", new Integer[]{102, 205, 170, 255});
        Pair pair89 = new Pair("mediumblue", new Integer[]{0, 0, 205, 255});
        Pair pair90 = new Pair("mediumorchid", new Integer[]{186, 85, 211, 255});
        Integer valueOf = Integer.valueOf(WorkletsWebSocket.RSV_BITS);
        Pair pair91 = new Pair("mediumpurple", new Integer[]{147, valueOf, 219, 255});
        Pair pair92 = new Pair("mediumseagreen", new Integer[]{60, 179, 113, 255});
        Pair pair93 = new Pair("mediumslateblue", new Integer[]{123, 104, 238, 255});
        Pair pair94 = new Pair("mediumspringgreen", new Integer[]{0, 250, 154, 255});
        Pair pair95 = new Pair("mediumturquoise", new Integer[]{72, 209, 204, 255});
        Pair pair96 = new Pair("mediumvioletred", new Integer[]{199, 21, 133, 255});
        Pair pair97 = new Pair("midnightblue", new Integer[]{25, 25, valueOf, 255});
        Pair pair98 = new Pair("mintcream", new Integer[]{245, 255, 250, 255});
        Pair pair99 = new Pair("mistyrose", new Integer[]{255, 228, Integer.valueOf(JfifUtil.MARKER_APP1), 255});
        Pair pair100 = new Pair("moccasin", new Integer[]{255, 228, 181, 255});
        Pair pair101 = new Pair("navajowhite", new Integer[]{255, 222, 173, 255});
        Pair pair102 = new Pair("navy", new Integer[]{0, 0, 128, 255});
        Pair pair103 = new Pair("oldlace", new Integer[]{253, 245, 230, 255});
        Pair pair104 = new Pair("olive", new Integer[]{128, 128, 0, 255});
        Pair pair105 = new Pair("olivedrab", new Integer[]{107, 142, 35, 255});
        Pair pair106 = new Pair("orange", new Integer[]{255, 165, 0, 255});
        Pair pair107 = new Pair("orangered", new Integer[]{255, 69, 0, 255});
        Pair pair108 = new Pair("orchid", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOS), valueOf, 214, 255});
        Pair pair109 = new Pair("palegoldenrod", new Integer[]{238, 232, 170, 255});
        Pair pair110 = new Pair("palegreen", new Integer[]{152, 251, 152, 255});
        Pair pair111 = new Pair("paleturquoise", new Integer[]{175, 238, 238, 255});
        Pair pair112 = new Pair("palevioletred", new Integer[]{219, valueOf, 147, 255});
        Pair pair113 = new Pair("papayawhip", new Integer[]{255, 239, 213, 255});
        Pair pair114 = new Pair("peachpuff", new Integer[]{255, Integer.valueOf(JfifUtil.MARKER_SOS), 185, 255});
        Pair pair115 = new Pair("peru", new Integer[]{205, 133, 63, 255});
        Integer valueOf2 = Integer.valueOf(JfifUtil.MARKER_SOFn);
        Map n0 = tj1.n0(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, pair24, pair25, pair26, pair27, pair28, pair29, pair30, pair31, pair32, pair33, pair34, pair35, pair36, pair37, pair38, pair39, pair40, pair41, pair42, pair43, pair44, pair45, pair46, pair47, pair48, pair49, pair50, pair51, pair52, pair53, pair54, pair55, pair56, pair57, pair58, pair59, pair60, pair61, pair62, pair63, pair64, pair65, pair66, pair67, pair68, pair69, pair70, pair71, pair72, pair73, pair74, pair75, pair76, pair77, pair78, pair79, pair80, pair81, pair82, pair83, pair84, pair85, pair86, pair87, pair88, pair89, pair90, pair91, pair92, pair93, pair94, pair95, pair96, pair97, pair98, pair99, pair100, pair101, pair102, pair103, pair104, pair105, pair106, pair107, pair108, pair109, pair110, pair111, pair112, pair113, pair114, pair115, new Pair("pink", new Integer[]{255, valueOf2, 203, 255}), new Pair("plum", new Integer[]{221, 160, 221, 255}), new Pair("powderblue", new Integer[]{176, 224, 230, 255}), new Pair("purple", new Integer[]{128, 0, 128, 255}), new Pair("rebeccapurple", new Integer[]{102, 51, 153, 255}), new Pair("red", new Integer[]{255, 0, 0, 255}), new Pair("rosybrown", new Integer[]{188, 143, 143, 255}), new Pair("royalblue", new Integer[]{65, 105, Integer.valueOf(JfifUtil.MARKER_APP1), 255}), new Pair("saddlebrown", new Integer[]{139, 69, 19, 255}), new Pair("salmon", new Integer[]{250, 128, 114, 255}), new Pair("sandybrown", new Integer[]{244, 164, 96, 255}), new Pair("seagreen", new Integer[]{46, 139, 87, 255}), new Pair("seashell", new Integer[]{255, 245, 238, 255}), new Pair("sienna", new Integer[]{160, 82, 45, 255}), new Pair("silver", new Integer[]{valueOf2, valueOf2, valueOf2, 255}), new Pair("skyblue", new Integer[]{135, 206, 235, 255}), new Pair("slateblue", new Integer[]{106, 90, 205, 255}), new Pair("slategray", new Integer[]{valueOf, 128, 144, 255}), new Pair("slategrey", new Integer[]{valueOf, 128, 144, 255}), new Pair("snow", new Integer[]{255, 250, 250, 255}), new Pair("springgreen", new Integer[]{0, 255, 127, 255}), new Pair("steelblue", new Integer[]{70, 130, 180, 255}), new Pair("tan", new Integer[]{210, 180, 140, 255}), new Pair("teal", new Integer[]{0, 128, 128, 255}), new Pair("thistle", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOI), Integer.valueOf(Utf8Validator.CONTINUATION_UPPER), Integer.valueOf(JfifUtil.MARKER_SOI), 255}), new Pair("tomato", new Integer[]{255, 99, 71, 255}), new Pair("transparent", new Integer[]{0, 0, 0, 0}), new Pair("turquoise", new Integer[]{64, 224, Integer.valueOf(JfifUtil.MARKER_RST0), 255}), new Pair("violet", new Integer[]{238, 130, 238, 255}), new Pair("wheat", new Integer[]{245, 222, 179, 255}), new Pair("white", new Integer[]{255, 255, 255, 255}), new Pair("whitesmoke", new Integer[]{245, 245, 245, 255}), new Pair("yellow", new Integer[]{255, 255, 0, 255}), new Pair("yellowgreen", new Integer[]{154, 205, 50, 255}));
        LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(n0.size()));
        for (Map.Entry entry : n0.entrySet()) {
            Object key = entry.getKey();
            Integer[] numArr = (Integer[]) entry.getValue();
            ArrayList arrayList = new ArrayList(numArr.length);
            for (Integer num : numArr) {
                arrayList.add(Float.valueOf(num.intValue() / 255.0f));
            }
            linkedHashMap.put(key, arrayList);
        }
        a = linkedHashMap;
        b = new gh2("rgba?\\(\\s*([-+]?\\d*\\.?\\d+%?)\\s*,\\s*([-+]?\\d*\\.?\\d+%?)\\s*,\\s*([-+]?\\d*\\.?\\d+%?)\\s*(?:,\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        c = new gh2("rgba?\\(\\s*([-+]?\\d*\\.?\\d+%?)\\s+([-+]?\\d*\\.?\\d+%?)\\s+([-+]?\\d*\\.?\\d+%?)\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        d = new gh2("hsla?\\(\\s*([-+]?\\d*\\.?\\d+)\\s*,\\s*([-+]?\\d*\\.?\\d+)%\\s*,\\s*([-+]?\\d*\\.?\\d+)%\\s*(?:,\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        e = new gh2("hsla?\\(\\s*([-+]?\\d*\\.?\\d+)\\s+([-+]?\\d*\\.?\\d+)%\\s+([-+]?\\d*\\.?\\d+)%\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        f = new gh2("hwb\\(\\s*([-+]?\\d*\\.?\\d+)\\s+([-+]?\\d*\\.?\\d+)%\\s+([-+]?\\d*\\.?\\d+)%\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", 0);
        g = new gh2("^#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])$");
        h = new gh2("^#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])$");
        i = new gh2("^#([0-9a-fA-F]{8})$");
    }

    public static final Color a(float f2, float f3, float f4, float f5) {
        float b2;
        float b3;
        float f6 = (((f2 % 360.0f) + 360.0f) % 360.0f) / 360.0f;
        if (f3 == 0.0f) {
            b3 = f4;
            b2 = b3;
        } else {
            float f7 = f4 < 0.5f ? (f3 + 1.0f) * f4 : (f4 + f3) - (f3 * f4);
            float f8 = (f4 * 2.0f) - f7;
            float b4 = b(f8, f7, f6 + 0.33333334f);
            b2 = b(f8, f7, f6);
            b3 = b(f8, f7, f6 - 0.33333334f);
            f4 = b4;
        }
        dt dtVar = et.a;
        return f73.k0(a21.k(f4), a21.k(b2), a21.k(b3), f5);
    }

    public static final float b(float f2, float f3, float f4) {
        if (f4 < 0.0f) {
            f4 += 1.0f;
        } else if (f4 > 1.0f) {
            f4 -= 1.0f;
        }
        if (f4 < 0.16666667f) {
            return ((f3 - f2) * 6.0f * f4) + f2;
        }
        if (f4 < 0.5f) {
            return f3;
        }
        if (f4 >= 0.6666667f) {
            return f2;
        }
        return ((0.6666667f - f4) * (f3 - f2) * 6.0f) + f2;
    }

    public static final float c(String str) {
        if (str == null) {
            return 1.0f;
        }
        return a21.k(str.endsWith("%") ? Float.parseFloat(yx2.G0(1, str)) / 100.0f : Float.parseFloat(str));
    }

    public static final float d(String str) {
        float parseFloat;
        float f2;
        if (gy2.w0(str, "%")) {
            parseFloat = Float.parseFloat(yx2.G0(1, str));
            f2 = 100.0f;
        } else {
            parseFloat = Float.parseFloat(str);
            f2 = 255.0f;
        }
        return a21.k(parseFloat / f2);
    }
}
