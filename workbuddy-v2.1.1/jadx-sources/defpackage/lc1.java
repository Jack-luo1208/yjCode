package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lc1 {
    public final int a;
    public tx2 b;
    public final ArrayList c = new ArrayList(0);
    public lc1 d;
    public lc1 e;
    public hc1 f;
    public final ArrayList g;

    public lc1(int i) {
        this.a = i;
        gn1.a.getClass();
        List a = fn1.a();
        ArrayList arrayList = new ArrayList(ws.T(a));
        Iterator it = a.iterator();
        while (it.hasNext()) {
            ((g61) ((gn1) it.next())).getClass();
            arrayList.add(new h71());
        }
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!lc1.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        lc1 lc1Var = (lc1) obj;
        if (this.a != lc1Var.a) {
            return false;
        }
        tx2 tx2Var = this.b;
        if (tx2Var == null) {
            a21.Z("classifier");
            throw null;
        }
        tx2 tx2Var2 = lc1Var.b;
        if (tx2Var2 != null) {
            return tx2Var.equals(tx2Var2) && a21.h(this.c, lc1Var.c) && a21.h(this.e, lc1Var.e) && a21.h(this.d, lc1Var.d) && a21.h(this.f, lc1Var.f) && a21.h(this.g, lc1Var.g);
        }
        a21.Z("classifier");
        throw null;
    }

    public final int hashCode() {
        int i = this.a * 31;
        tx2 tx2Var = this.b;
        if (tx2Var != null) {
            return this.c.hashCode() + ((tx2Var.hashCode() + i) * 31);
        }
        a21.Z("classifier");
        throw null;
    }
}
