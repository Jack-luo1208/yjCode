package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class q8 {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static hh1 b(Configuration configuration) {
        return hh1.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(hh1 hh1Var) {
        LocaleList.setDefault(LocaleList.forLanguageTags(hh1Var.a.a.toLanguageTags()));
    }

    public static void d(Configuration configuration, hh1 hh1Var) {
        configuration.setLocales(LocaleList.forLanguageTags(hh1Var.a.a.toLanguageTags()));
    }
}
