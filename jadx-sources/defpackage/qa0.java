package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qa0 implements zp2, ra0 {
    public final zp2 a;
    public final int b;

    public qa0(zp2 zp2Var, int i) {
        zp2Var.getClass();
        this.a = zp2Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        ya.c(i, 46, "count must be non-negative, but was ");
        throw null;
    }

    @Override // defpackage.ra0
    public final zp2 a(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new qa0(this, i) : new qa0(this.a, i2);
    }

    @Override // defpackage.zp2
    public final Iterator iterator() {
        return new pa0(this);
    }
}
