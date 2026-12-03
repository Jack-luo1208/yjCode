package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nl2 extends ol2 implements Iterator {
    public ml2 h;
    public boolean i = true;
    public final /* synthetic */ pl2 j;

    public nl2(pl2 pl2Var) {
        this.j = pl2Var;
    }

    @Override // defpackage.ol2
    public final void a(ml2 ml2Var) {
        ml2 ml2Var2 = this.h;
        if (ml2Var == ml2Var2) {
            ml2 ml2Var3 = ml2Var2.k;
            this.h = ml2Var3;
            this.i = ml2Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.i) {
            return this.j.h != null;
        }
        ml2 ml2Var = this.h;
        return (ml2Var == null || ml2Var.j == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.i) {
            this.i = false;
            this.h = this.j.h;
        } else {
            ml2 ml2Var = this.h;
            this.h = ml2Var != null ? ml2Var.j : null;
        }
        return this.h;
    }
}
