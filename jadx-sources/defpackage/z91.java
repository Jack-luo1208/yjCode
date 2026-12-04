package defpackage;

import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class z91 extends x91 implements j91, k81 {
    public static final /* synthetic */ v91[] p = {ah2.a.f(new v02(z91.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};
    public final zg2 n = a21.L(null, new y91(this, 0));
    public final Lazy o = n20.N(xe1.i, new y91(this, 1));

    public final boolean equals(Object obj) {
        return (obj instanceof z91) && a21.h(w(), ((z91) obj).w());
    }

    @Override // defpackage.k71
    public final String getName() {
        return st2.n(new StringBuilder("<get-"), w().o, '>');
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
        return (u02) invoke;
    }

    public final String toString() {
        return "getter of " + w();
    }

    @Override // defpackage.x91
    public final l02 v() {
        v91 v91Var = p[0];
        Object invoke = this.n.invoke();
        invoke.getClass();
        return (u02) invoke;
    }
}
