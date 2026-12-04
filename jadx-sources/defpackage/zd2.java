package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zd2 {
    public int a;
    public final vd2 b;
    public final ArrayList c;
    public final int d;
    public final c5 e;
    public final c9 f;
    public final int g;
    public final int h;
    public final int i;

    public zd2(vd2 vd2Var, ArrayList arrayList, int i, c5 c5Var, c9 c9Var, int i2, int i3, int i4) {
        this.b = vd2Var;
        this.c = arrayList;
        this.d = i;
        this.e = c5Var;
        this.f = c9Var;
        this.g = i2;
        this.h = i3;
        this.i = i4;
    }

    public static zd2 a(zd2 zd2Var, int i, c5 c5Var, c9 c9Var, int i2) {
        if ((i2 & 1) != 0) {
            i = zd2Var.d;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            c5Var = zd2Var.e;
        }
        c5 c5Var2 = c5Var;
        if ((i2 & 4) != 0) {
            c9Var = zd2Var.f;
        }
        c9 c9Var2 = c9Var;
        int i4 = zd2Var.g;
        int i5 = zd2Var.h;
        int i6 = zd2Var.i;
        c9Var2.getClass();
        return new zd2(zd2Var.b, zd2Var.c, i3, c5Var2, c9Var2, i4, i5, i6);
    }

    public final xi2 b(c9 c9Var) {
        c9Var.getClass();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = this.d;
        if (i >= size) {
            w82.r("Check failed.");
            return null;
        }
        this.a++;
        c5 c5Var = this.e;
        if (c5Var != null) {
            hf0 hf0Var = (hf0) c5Var.d;
            sw0 sw0Var = (sw0) c9Var.j;
            hf0Var.getClass();
            sw0Var.getClass();
            sw0 sw0Var2 = hf0Var.h.a;
            if (sw0Var.f != sw0Var2.f || !a21.h(sw0Var.e, sw0Var2.e)) {
                w82.f((i11) arrayList.get(i - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.a != 1) {
                w82.f((i11) arrayList.get(i - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i2 = i + 1;
        zd2 a = a(this, i2, null, c9Var, 58);
        i11 i11Var = (i11) arrayList.get(i);
        xi2 a2 = i11Var.a(a);
        if (a2 == null) {
            throw new NullPointerException("interceptor " + i11Var + " returned null");
        }
        if (c5Var != null && i2 < arrayList.size() && a.a != 1) {
            w82.f(i11Var, " must call proceed() exactly once", "network interceptor ");
            return null;
        }
        if (a2.o != null) {
            return a2;
        }
        w82.f(i11Var, " returned a response with no body", "interceptor ");
        return null;
    }
}
