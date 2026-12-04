package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ll2 extends ol2 implements Iterator {
    public ml2 h;
    public ml2 i;
    public final /* synthetic */ int j;

    public ll2(ml2 ml2Var, ml2 ml2Var2, int i) {
        this.j = i;
        this.h = ml2Var2;
        this.i = ml2Var;
    }

    @Override // defpackage.ol2
    public final void a(ml2 ml2Var) {
        ml2 ml2Var2;
        ml2 ml2Var3 = null;
        if (this.h == ml2Var && ml2Var == this.i) {
            this.i = null;
            this.h = null;
        }
        ml2 ml2Var4 = this.h;
        if (ml2Var4 == ml2Var) {
            switch (this.j) {
                case 0:
                    ml2Var2 = ml2Var4.k;
                    break;
                default:
                    ml2Var2 = ml2Var4.j;
                    break;
            }
            this.h = ml2Var2;
        }
        ml2 ml2Var5 = this.i;
        if (ml2Var5 == ml2Var) {
            ml2 ml2Var6 = this.h;
            if (ml2Var5 != ml2Var6 && ml2Var6 != null) {
                ml2Var3 = b(ml2Var5);
            }
            this.i = ml2Var3;
        }
    }

    public final ml2 b(ml2 ml2Var) {
        switch (this.j) {
            case 0:
                return ml2Var.j;
            default:
                return ml2Var.k;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ml2 ml2Var = this.i;
        ml2 ml2Var2 = this.h;
        this.i = (ml2Var == ml2Var2 || ml2Var2 == null) ? null : b(ml2Var);
        return ml2Var;
    }
}
