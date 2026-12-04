package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y00 implements oz1 {
    public final mt0 a;
    public final Executor b;
    public final ey0 c;
    public final uz1 d;
    public final h90 e;
    public final boolean f;
    public final oz1 g;
    public final int h;
    public final tw2 i;

    public y00(mt0 mt0Var, Executor executor, ey0 ey0Var, uz1 uz1Var, h90 h90Var, boolean z, oz1 oz1Var, int i, tw2 tw2Var) {
        executor.getClass();
        ey0Var.getClass();
        uz1Var.getClass();
        h90Var.getClass();
        oz1Var.getClass();
        tw2Var.getClass();
        this.a = mt0Var;
        this.b = executor;
        this.c = ey0Var;
        this.d = uz1Var;
        this.e = h90Var;
        this.f = z;
        this.g = oz1Var;
        this.h = i;
        this.i = tw2Var;
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        y00 y00Var;
        tf tfVar2;
        lf u00Var;
        lfVar.getClass();
        tfVar.getClass();
        ir0.d0();
        xy0 xy0Var = tfVar.a;
        if (ha3.c(xy0Var.b) || yy0.c(xy0Var.b)) {
            y00Var = this;
            tfVar2 = tfVar;
            u00Var = new u00(y00Var, lfVar, tfVar2, new f02(this.a), this.d, this.h);
        } else {
            u00Var = new t00(this, lfVar, tfVar, this.h);
            y00Var = this;
            tfVar2 = tfVar;
        }
        y00Var.g.b(u00Var, tfVar2);
    }
}
