package defpackage;

import java.util.Locale;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class gl1 {
    public static final Map a = tj1.n0(new Pair("mkv", "video/x-matroska"), new Pair("glb", "model/gltf-binary"));

    public static final String a(String str) {
        str.getClass();
        int O0 = yx2.O0(str, '.', 0, 6);
        String substring = (O0 < 0 || O0 == str.length() + (-1)) ? null : str.substring(O0 + 1);
        if (substring == null) {
            return null;
        }
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = substring.toLowerCase(locale);
        lowerCase.getClass();
        String str2 = (String) ln1.b.get(lowerCase);
        if (str2 == null) {
            str2 = ln1.a.getMimeTypeFromExtension(lowerCase);
        }
        return str2 == null ? (String) a.get(lowerCase) : str2;
    }
}
