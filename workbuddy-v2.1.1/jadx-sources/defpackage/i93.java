package defpackage;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i93 extends l30 {
    public final Object a;
    public final n63 b;
    public final WeakReference c;
    public Object d;

    public i93(Object obj, n63 n63Var, xa xaVar) {
        n63Var.getClass();
        this.a = obj;
        this.b = n63Var;
        this.c = new WeakReference(xaVar);
    }

    public final Object a() {
        if (this.d == null) {
            xa xaVar = (xa) this.c.get();
            if (xaVar == null) {
                throw new bs(11);
            }
            this.d = this.b.a(this.a, xaVar, true);
        }
        Object obj = this.d;
        obj.getClass();
        return obj;
    }
}
