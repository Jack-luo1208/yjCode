package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xk0 implements w6 {
    public final w6 h;
    public final tj0 i;

    public xk0(w6 w6Var, tj0 tj0Var) {
        this.h = w6Var;
        this.i = tj0Var;
    }

    @Override // defpackage.w6
    public final boolean b(xo0 xo0Var) {
        xo0Var.getClass();
        if (((Boolean) this.i.invoke(xo0Var)).booleanValue()) {
            return this.h.b(xo0Var);
        }
        return false;
    }

    @Override // defpackage.w6
    public final l6 i(xo0 xo0Var) {
        xo0Var.getClass();
        if (((Boolean) this.i.invoke(xo0Var)).booleanValue()) {
            return this.h.i(xo0Var);
        }
        return null;
    }

    @Override // defpackage.w6
    public final boolean isEmpty() {
        w6 w6Var = this.h;
        if ((w6Var instanceof Collection) && ((Collection) w6Var).isEmpty()) {
            return false;
        }
        Iterator it = w6Var.iterator();
        while (it.hasNext()) {
            xo0 e = ((l6) it.next()).e();
            if (e != null && ((Boolean) this.i.invoke(e)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.h) {
            xo0 e = ((l6) obj).e();
            if (e != null && ((Boolean) this.i.invoke(e)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }
}
