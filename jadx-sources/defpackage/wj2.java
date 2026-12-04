package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wj2 implements Iterator {
    public final vj2 h;
    public tg1 i;
    public int j;

    public wj2(xj2 xj2Var) {
        vj2 vj2Var = new vj2(xj2Var);
        this.h = vj2Var;
        this.i = new tg1(vj2Var.next());
        this.j = xj2Var.i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.j > 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.i.hasNext()) {
            this.i = new tg1(this.h.next());
        }
        this.j--;
        return Byte.valueOf(this.i.a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
