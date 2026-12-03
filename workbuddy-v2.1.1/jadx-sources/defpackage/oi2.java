package defpackage;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oi2 {
    public static final oi2 a = new oi2();
    public static final LinkedHashMap b = new LinkedHashMap();

    public final int a(Context context, String str, String str2) {
        if (str.length() == 0) {
            return -1;
        }
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        String B0 = gy2.B0(lowerCase, "-", "_");
        String k = st2.k(str2, "/", B0);
        synchronized (this) {
            LinkedHashMap linkedHashMap = b;
            Integer num = (Integer) linkedHashMap.get(k);
            if (num != null) {
                return num.intValue();
            }
            int identifier = context.getResources().getIdentifier(B0, str2, context.getPackageName());
            linkedHashMap.put(k, Integer.valueOf(identifier));
            return identifier;
        }
    }
}
