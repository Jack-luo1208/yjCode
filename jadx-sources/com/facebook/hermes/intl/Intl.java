package com.facebook.hermes.intl;

import android.icu.lang.UCharacter;
import defpackage.aq1;
import defpackage.bq1;
import defpackage.jh1;
import defpackage.n70;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class Intl {
    public static List<String> getCanonicalLocales(List<String> list) {
        if (list.size() == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str == null) {
                throw new n70("Incorrect locale information provided", 4);
            }
            if (str.isEmpty()) {
                throw new n70("Incorrect locale information provided", 4);
            }
            jh1 l = bq1.l(str);
            l.a();
            String languageTag = l.a.toLanguageTag();
            if (!languageTag.isEmpty() && !arrayList.contains(languageTag)) {
                arrayList.add(languageTag);
            }
        }
        return arrayList;
    }

    public static String toLocaleLowerCase(List<String> list, String str) {
        jh1 jh1Var = (jh1) aq1.j((String[]) list.toArray(new String[list.size()])).i;
        jh1Var.a();
        return UCharacter.toLowerCase(jh1Var.a, str);
    }

    public static String toLocaleUpperCase(List<String> list, String str) {
        jh1 jh1Var = (jh1) aq1.j((String[]) list.toArray(new String[list.size()])).i;
        jh1Var.a();
        return UCharacter.toUpperCase(jh1Var.a, str);
    }
}
