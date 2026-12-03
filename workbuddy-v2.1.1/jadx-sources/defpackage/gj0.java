package defpackage;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class gj0 {
    public static final String a = fj0.class.getSimpleName();

    public static final String a(String str) {
        if (str == null) {
            return null;
        }
        return gy2.D0(str, "file:///", false) ? str : Pattern.compile("^file:/*").matcher(str).replaceAll("file:///");
    }
}
