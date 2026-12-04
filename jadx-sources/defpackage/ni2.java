package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ni2 {
    public static final ni2 a = new ni2();
    public static final HashMap b = new HashMap();

    public static final Drawable a(Context context, String str) {
        int b2 = b(context, str);
        if (b2 <= 0) {
            return null;
        }
        Resources resources = context.getResources();
        ThreadLocal threadLocal = ui2.a;
        return resources.getDrawable(b2, null);
    }

    public static final int b(Context context, String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String B0 = gy2.B0(lowerCase, "-", "_");
        try {
            return Integer.parseInt(B0);
        } catch (NumberFormatException unused) {
            synchronized (a) {
                try {
                    HashMap hashMap = b;
                    Integer num = (Integer) hashMap.get(B0);
                    if (num != null) {
                        return num.intValue();
                    }
                    int identifier = context.getResources().getIdentifier(B0, "drawable", context.getPackageName());
                    hashMap.put(B0, Integer.valueOf(identifier));
                    return identifier;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
