package defpackage;

import android.icu.util.ULocale;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jh1 {
    public ULocale a;
    public ULocale.Builder b = null;
    public boolean c = false;

    public jh1(ULocale uLocale) {
        this.a = uLocale;
    }

    public final void a() {
        if (this.c) {
            try {
                this.a = this.b.build();
                this.c = false;
            } catch (RuntimeException e) {
                throw new n70(e.getMessage(), 4);
            }
        }
    }

    public final HashMap b() {
        a();
        HashMap hashMap = new HashMap();
        Iterator<String> keywords = this.a.getKeywords();
        if (keywords != null) {
            while (keywords.hasNext()) {
                String next = keywords.next();
                l93 l93Var = m93.b;
                hashMap.put(l93Var.containsKey(next) ? (String) l93Var.get(next) : next, this.a.getKeywordValue(next));
            }
        }
        return hashMap;
    }

    public final void c(String str, ArrayList arrayList) {
        a();
        if (this.b == null) {
            this.b = new ULocale.Builder().setLocale(this.a);
        }
        try {
            this.b.setUnicodeLocaleKeyword(str, TextUtils.join("-", arrayList));
            this.c = true;
        } catch (RuntimeException e) {
            throw new n70(e.getMessage(), 4);
        }
    }
}
