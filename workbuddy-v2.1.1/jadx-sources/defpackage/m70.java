package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m70 {
    public final int a;
    public final String b;
    public final e10 c;
    public final long d;
    public final long e;
    public final long f;
    public final js1 g;
    public final is1 h;
    public final js1 i;
    public final Context j;

    public m70(rz rzVar) {
        is1 is1Var;
        js1 js1Var;
        Context context = (Context) rzVar.k;
        this.j = context;
        e10 e10Var = (e10) rzVar.i;
        int i = 0;
        if (!((e10Var == null && context == null) ? false : true)) {
            w82.r("Either a non-null context or a base directory path or supplier must be provided.");
            throw null;
        }
        if (e10Var == null && context != null) {
            rzVar.i = new e10(1, this);
        }
        this.a = 1;
        this.b = "image_cache";
        e10 e10Var2 = (e10) rzVar.i;
        e10Var2.getClass();
        this.c = e10Var2;
        this.d = 41943040L;
        this.e = 10485760L;
        this.f = 2097152L;
        this.g = (js1) rzVar.j;
        synchronized (is1.class) {
            try {
                if (is1.i == null) {
                    is1.i = new is1(i);
                }
                is1Var = is1.i;
            } finally {
            }
        }
        this.h = is1Var;
        synchronized (js1.class) {
            try {
                if (js1.i == null) {
                    js1.i = new js1(i);
                }
                js1Var = js1.i;
            } finally {
            }
        }
        this.i = js1Var;
    }
}
