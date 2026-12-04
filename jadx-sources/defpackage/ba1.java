package defpackage;

import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ba1 extends x91 implements j91, k81 {
    public static final /* synthetic */ v91[] p = {ah2.a.f(new v02(ba1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};
    public final zg2 n = a21.L(null, new aa1(this, 0));
    public final Lazy o = n20.N(xe1.i, new aa1(this, 1));

    public final boolean equals(Object obj) {
        return (obj instanceof ba1) && a21.h(w(), ((ba1) obj).w());
    }

    @Override // defpackage.k71
    public final String getName() {
        return st2.n(new StringBuilder("<set-"), w().o, '>');
    }

    public final int hashCode() {
        return w().hashCode();
    }

    @Override // defpackage.o71
    public final um o() {
        return (um) this.o.getValue();
    }

    @Override // defpackage.o71
    public final om r() {
        v91 v91Var = p[0];
        Object invoke = this.n.invoke();
        invoke.getClass();
        return (x02) invoke;
    }

    public final String toString() {
        return "setter of " + w();
    }

    @Override // defpackage.x91
    public final l02 v() {
        v91 v91Var = p[0];
        Object invoke = this.n.invoke();
        invoke.getClass();
        return (x02) invoke;
    }
}
