package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class be1 implements cw1 {
    public final l a;
    public final nh1 b;

    public be1(v31 v31Var) {
        this.a = new l(v31Var, ms1.u, new pm(1));
        sh1 sh1Var = v31Var.a;
        sh1Var.getClass();
        this.b = new nh1(sh1Var, new ConcurrentHashMap(3, 1.0f, 2), new tj0(25), 0);
    }

    @Override // defpackage.cw1
    public final boolean a(xo0 xo0Var) {
        xo0Var.getClass();
        ((v31) this.a.i).b.getClass();
        return false;
    }

    @Override // defpackage.cw1
    public final void b(xo0 xo0Var, ArrayList arrayList) {
        xo0Var.getClass();
        arrayList.add(c(xo0Var));
    }

    public final ae1 c(xo0 xo0Var) {
        ((v31) this.a.i).b.getClass();
        xo0Var.getClass();
        d1 d1Var = new d1(this, new pg2(xo0Var), 14, false);
        nh1 nh1Var = this.b;
        nh1Var.getClass();
        Object invoke = nh1Var.invoke(new oh1(xo0Var, d1Var));
        if (invoke != null) {
            return (ae1) invoke;
        }
        nh1.c(3);
        throw null;
    }

    @Override // defpackage.cw1
    public final Collection f(xo0 xo0Var, Function1 function1) {
        xo0Var.getClass();
        List list = (List) c(xo0Var).r.invoke();
        return list == null ? zc0.h : list;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + ((v31) this.a.i).o;
    }
}
