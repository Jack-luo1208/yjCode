package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y6 implements w6 {
    public final /* synthetic */ int h;
    public final Object i;

    public /* synthetic */ y6(int i, List list) {
        this.h = i;
        this.i = list;
    }

    public y6(xo0 xo0Var) {
        this.h = 2;
        xo0Var.getClass();
        this.i = xo0Var;
    }

    public y6(w6[] w6VarArr) {
        this.h = 1;
        this.i = mc.C0(w6VarArr);
    }

    @Override // defpackage.w6
    public final boolean b(xo0 xo0Var) {
        switch (this.h) {
            case 1:
                xo0Var.getClass();
                Iterator it = ((Iterable) us.b0((List) this.i).b).iterator();
                while (it.hasNext()) {
                    if (((w6) it.next()).b(xo0Var)) {
                        break;
                    }
                }
                break;
        }
        return a21.F(this, xo0Var);
    }

    @Override // defpackage.w6
    public final l6 i(xo0 xo0Var) {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                return a21.u(this, xo0Var);
            case 1:
                xo0Var.getClass();
                return (l6) bq2.Q(bq2.T(us.b0((List) obj), new eu(xo0Var, 0)));
            default:
                xo0Var.getClass();
                if (xo0Var.equals((xo0) obj)) {
                    return ld0.a;
                }
                return null;
        }
    }

    @Override // defpackage.w6
    public final boolean isEmpty() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                return ((List) obj).isEmpty();
            case 1:
                List list = (List) obj;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!((w6) it.next()).isEmpty()) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                return false;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                return ((List) obj).iterator();
            case 1:
                return new sa0(new qk0(us.b0((List) obj), k6.v, fq2.h));
            default:
                return yc0.h;
        }
    }

    public String toString() {
        switch (this.h) {
            case 0:
                return ((List) this.i).toString();
            default:
                return super.toString();
        }
    }
}
