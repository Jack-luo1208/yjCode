package defpackage;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class lj2 implements ap {
    public final Function1 a;
    public final String b;

    public lj2(String str, Function1 function1) {
        this.a = function1;
        this.b = "must return ".concat(str);
    }

    @Override // defpackage.ap
    public final String b() {
        return this.b;
    }

    @Override // defpackage.ap
    public final boolean c(r31 r31Var) {
        return a21.h(r31Var.n, this.a.invoke(t40.e(r31Var)));
    }

    @Override // defpackage.ap
    public final String d(r31 r31Var) {
        return ij.y(this, r31Var);
    }
}
