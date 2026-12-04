package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sd1 implements w6 {
    public final l h;
    public final e31 i;
    public final boolean j;
    public final ji0 k;

    public sd1(l lVar, e31 e31Var, boolean z) {
        lVar.getClass();
        e31Var.getClass();
        this.h = lVar;
        this.i = e31Var;
        this.j = z;
        this.k = ((v31) lVar.i).a.c(new j(18, this));
    }

    @Override // defpackage.w6
    public final boolean b(xo0 xo0Var) {
        return a21.F(this, xo0Var);
    }

    @Override // defpackage.w6
    public final l6 i(xo0 xo0Var) {
        l6 l6Var;
        xo0Var.getClass();
        e31 e31Var = this.i;
        uf2 a = e31Var.a(xo0Var);
        if (a != null && (l6Var = (l6) this.k.invoke(a)) != null) {
            return l6Var;
        }
        gp1 gp1Var = d31.a;
        return d31.a(xo0Var, e31Var, this.h);
    }

    @Override // defpackage.w6
    public final boolean isEmpty() {
        return this.i.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        e31 e31Var = this.i;
        pc b0 = us.b0(e31Var.getAnnotations());
        ji0 ji0Var = this.k;
        ji0Var.getClass();
        d53 d53Var = new d53(b0, ji0Var);
        gp1 gp1Var = d31.a;
        return new sa0(new bl0(bq2.R(mc.a0(new zp2[]{d53Var, new pc(4, d31.a(zw2.m, e31Var, this.h))})), false, new xp(28)));
    }
}
