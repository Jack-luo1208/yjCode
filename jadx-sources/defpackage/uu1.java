package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uu1 extends ec {
    public final z6 h;
    public final int i;

    public uu1(int i, z6 z6Var) {
        this.h = z6Var;
        this.i = i;
    }

    @Override // defpackage.ec
    public final int c() {
        return 1;
    }

    @Override // defpackage.ec
    public final Object get(int i) {
        if (i == this.i) {
            return this.h;
        }
        return null;
    }

    @Override // defpackage.ec
    public final void h(int i, z6 z6Var) {
        throw new IllegalStateException();
    }

    @Override // defpackage.ec, java.lang.Iterable
    public final Iterator iterator() {
        return new dq2(2, this);
    }
}
