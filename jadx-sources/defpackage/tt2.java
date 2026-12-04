package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tt2 implements Comparable {
    public boolean h;
    public float l;
    public int s;
    public int i = -1;
    public int j = -1;
    public int k = 0;
    public boolean m = false;
    public final float[] n = new float[9];
    public final float[] o = new float[9];
    public ic[] p = new ic[16];
    public int q = 0;
    public int r = 0;

    public tt2(int i) {
        this.s = i;
    }

    public final void a(ic icVar) {
        int i = 0;
        while (true) {
            int i2 = this.q;
            ic[] icVarArr = this.p;
            if (i >= i2) {
                if (i2 >= icVarArr.length) {
                    this.p = (ic[]) Arrays.copyOf(icVarArr, icVarArr.length * 2);
                }
                ic[] icVarArr2 = this.p;
                int i3 = this.q;
                icVarArr2[i3] = icVar;
                this.q = i3 + 1;
                return;
            }
            if (icVarArr[i] == icVar) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void b(ic icVar) {
        int i = this.q;
        int i2 = 0;
        while (i2 < i) {
            if (this.p[i2] == icVar) {
                while (i2 < i - 1) {
                    ic[] icVarArr = this.p;
                    int i3 = i2 + 1;
                    icVarArr[i2] = icVarArr[i3];
                    i2 = i3;
                }
                this.q--;
                return;
            }
            i2++;
        }
    }

    public final void c() {
        this.s = 5;
        this.k = 0;
        this.i = -1;
        this.j = -1;
        this.l = 0.0f;
        this.m = false;
        int i = this.q;
        for (int i2 = 0; i2 < i; i2++) {
            this.p[i2] = null;
        }
        this.q = 0;
        this.r = 0;
        this.h = false;
        Arrays.fill(this.o, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.i - ((tt2) obj).i;
    }

    public final void d(cg1 cg1Var, float f) {
        this.l = f;
        this.m = true;
        int i = this.q;
        this.j = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.p[i2].h(cg1Var, this, false);
        }
        this.q = 0;
    }

    public final void e(cg1 cg1Var, ic icVar) {
        int i = this.q;
        for (int i2 = 0; i2 < i; i2++) {
            this.p[i2].i(cg1Var, icVar, false);
        }
        this.q = 0;
    }

    public final String toString() {
        return "" + this.i;
    }
}
