package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g0 extends h0 implements RandomAccess {
    public final h0 h;
    public final int i;
    public final int j;

    public g0(h0 h0Var, int i, int i2) {
        this.h = h0Var;
        this.i = i;
        wa2.f(i, i2, h0Var.c());
        this.j = i2 - i;
    }

    @Override // defpackage.h0
    public final int c() {
        return this.j;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.j;
        if (i < 0 || i >= i2) {
            ya.q(st2.e(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.h.get(this.i + i);
    }

    @Override // defpackage.h0, java.util.List
    public final List subList(int i, int i2) {
        wa2.f(i, i2, this.j);
        int i3 = this.i;
        return new g0(this.h, i + i3, i3 + i2);
    }
}
