package defpackage;

import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xf1 {
    public pf a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public xf1() {
        c();
    }

    public final void a() {
        boolean z = this.d;
        pf pfVar = this.a;
        this.c = z ? pfVar.k() : pfVar.o();
    }

    public final void b(View view, int i) {
        pf pfVar = this.a;
        int p = Integer.MIN_VALUE == pfVar.a ? 0 : pfVar.p() - pfVar.a;
        if (p >= 0) {
            boolean z = this.d;
            pf pfVar2 = this.a;
            if (z) {
                int f = pfVar2.f(view);
                pf pfVar3 = this.a;
                this.c = (Integer.MIN_VALUE != pfVar3.a ? pfVar3.p() - pfVar3.a : 0) + f;
            } else {
                this.c = pfVar2.i(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        pf pfVar4 = this.a;
        if (!z2) {
            int i2 = pfVar4.i(view);
            int o = i2 - this.a.o();
            this.c = i2;
            if (o > 0) {
                int k = (this.a.k() - Math.min(0, (this.a.k() - p) - this.a.f(view))) - (this.a.g(view) + i2);
                if (k < 0) {
                    this.c -= Math.min(o, -k);
                    return;
                }
                return;
            }
            return;
        }
        int k2 = (pfVar4.k() - p) - this.a.f(view);
        this.c = this.a.k() - k2;
        if (k2 > 0) {
            int g = this.c - this.a.g(view);
            int o2 = this.a.o();
            int min = g - (Math.min(this.a.i(view) - o2, 0) + o2);
            if (min < 0) {
                this.c = Math.min(k2, -min) + this.c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = Integer.MIN_VALUE;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
