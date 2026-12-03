package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hh1 {
    public static final hh1 b = new hh1(new ih1(new LocaleList(new Locale[0])));
    public final ih1 a;

    public hh1(ih1 ih1Var) {
        this.a = ih1Var;
    }

    public static hh1 a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = Locale.forLanguageTag(split[i]);
        }
        return new hh1(new ih1(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hh1) {
            return this.a.equals(((hh1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
