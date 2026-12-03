package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class c31 implements oy1 {
    public static final /* synthetic */ v91[] e = {ah2.a.f(new v02(c31.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};
    public final xo0 a;
    public final xt2 b;
    public final qh1 c;
    public final vf2 d;

    public c31(l lVar, uf2 uf2Var, xo0 xo0Var) {
        xt2 xt2Var;
        lVar.getClass();
        v31 v31Var = (v31) lVar.i;
        xo0Var.getClass();
        this.a = xo0Var;
        if (uf2Var != null) {
            v31Var.j.getClass();
            xt2Var = ks1.o(uf2Var);
        } else {
            xt2Var = xt2.f;
        }
        this.b = xt2Var;
        sh1 sh1Var = v31Var.a;
        d1 d1Var = new d1(lVar, this, 7, false);
        sh1Var.getClass();
        this.c = new qh1(sh1Var, d1Var);
        this.d = uf2Var != null ? (vf2) us.j0(uf2Var.b()) : null;
    }

    @Override // defpackage.l6
    public final xt2 d() {
        return this.b;
    }

    @Override // defpackage.l6
    public final xo0 e() {
        return this.a;
    }

    @Override // defpackage.l6
    public Map f() {
        return ad0.h;
    }

    @Override // defpackage.l6
    public final ed1 getType() {
        return (ks2) pa3.N(this.c, e[0]);
    }
}
