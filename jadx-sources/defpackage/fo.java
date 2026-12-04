package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fo implements h73 {
    public final h73 h;
    public final dr i;
    public final int j;

    public fo(h73 h73Var, dr drVar, int i) {
        this.h = h73Var;
        this.i = drVar;
        this.j = i;
    }

    @Override // defpackage.h73
    public final boolean D() {
        return true;
    }

    @Override // defpackage.h73
    public final boolean E() {
        return this.h.E();
    }

    @Override // defpackage.cr
    public final ks2 J() {
        ks2 J = this.h.J();
        J.getClass();
        return J;
    }

    @Override // defpackage.h73
    public final ib3 R() {
        ib3 R = this.h.R();
        R.getClass();
        return R;
    }

    @Override // defpackage.cr, defpackage.k00
    public final cr a() {
        return this.h.a();
    }

    @Override // defpackage.h73, defpackage.cr, defpackage.k00
    public final h73 a() {
        return this.h.a();
    }

    @Override // defpackage.k00
    public final k00 a() {
        return this.h.a();
    }

    @Override // defpackage.m00
    public final xt2 d() {
        xt2 d = this.h.d();
        d.getClass();
        return d;
    }

    @Override // defpackage.d6
    public final w6 getAnnotations() {
        return this.h.getAnnotations();
    }

    @Override // defpackage.h73
    public final int getIndex() {
        return this.h.getIndex() + this.j;
    }

    @Override // defpackage.k00
    public final gp1 getName() {
        gp1 name = this.h.getName();
        name.getClass();
        return name;
    }

    @Override // defpackage.h73
    public final List getUpperBounds() {
        List upperBounds = this.h.getUpperBounds();
        upperBounds.getClass();
        return upperBounds;
    }

    @Override // defpackage.k00
    public final k00 i() {
        return this.i;
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        return this.h.q(tw2Var, obj);
    }

    @Override // defpackage.cr
    public final k63 s() {
        k63 s = this.h.s();
        s.getClass();
        return s;
    }

    public final String toString() {
        return this.h + "[inner-copy]";
    }

    @Override // defpackage.h73
    public final sh1 u() {
        sh1 u = this.h.u();
        u.getClass();
        return u;
    }
}
