package defpackage;

import java.util.Collection;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d91 extends i81 {
    public static final /* synthetic */ int k = 0;
    public final Class i;
    public final Lazy j;

    public d91(Class cls) {
        cls.getClass();
        this.i = cls;
        this.j = n20.N(xe1.i, new z81(this, 0));
    }

    @Override // defpackage.wp
    public final Class a() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d91) {
            return a21.h(this.i, ((d91) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override // defpackage.i81
    public final Collection p() {
        return zc0.h;
    }

    @Override // defpackage.i81
    public final Collection q(gp1 gp1Var) {
        zg2 zg2Var = ((c91) this.j.getValue()).d;
        v91 v91Var = c91.g[1];
        Object invoke = zg2Var.invoke();
        invoke.getClass();
        return ((sl1) invoke).b(gp1Var, hs1.i);
    }

    @Override // defpackage.i81
    public final r02 r(int i) {
        v53 v53Var = (v53) ((c91) this.j.getValue()).f.getValue();
        if (v53Var == null) {
            return null;
        }
        h61 h61Var = (h61) v53Var.h;
        c22 c22Var = (c22) v53Var.i;
        kn1 kn1Var = (kn1) v53Var.j;
        it0 it0Var = b71.n;
        it0Var.getClass();
        g22 g22Var = (g22) zk2.n(c22Var, it0Var, i);
        if (g22Var == null) {
            return null;
        }
        w22 w22Var = c22Var.n;
        w22Var.getClass();
        return (r02) ma3.f(this.i, g22Var, h61Var, new vn0(w22Var), kn1Var, k.x);
    }

    @Override // defpackage.i81
    public final Class t() {
        Class cls = (Class) ((c91) this.j.getValue()).e.getValue();
        return cls == null ? this.i : cls;
    }

    public final String toString() {
        return "file class " + tf2.a(this.i).a();
    }

    @Override // defpackage.i81
    public final Collection u(gp1 gp1Var) {
        zg2 zg2Var = ((c91) this.j.getValue()).d;
        v91 v91Var = c91.g[1];
        Object invoke = zg2Var.invoke();
        invoke.getClass();
        return ((sl1) invoke).c(gp1Var, hs1.i);
    }
}
