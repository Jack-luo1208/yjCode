package com.facebook.soloader;

import android.os.Trace;
import defpackage.st2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
class Api18TraceUtils {
    public static void a(String str, String str2, String str3) {
        String k = st2.k(str, str2, str3);
        if (k.length() > 127 && str2 != null) {
            k = str + str2.substring(0, (127 - str.length()) - str3.length()) + str3;
        }
        Trace.beginSection(k);
    }
}
