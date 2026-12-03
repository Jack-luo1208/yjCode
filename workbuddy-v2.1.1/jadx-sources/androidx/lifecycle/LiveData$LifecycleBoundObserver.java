package androidx.lifecycle;

import defpackage.dp0;
import defpackage.hf1;
import defpackage.if1;
import defpackage.lf1;
import defpackage.nf1;
import defpackage.rt1;
import defpackage.wg1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
class LiveData$LifecycleBoundObserver extends wg1 implements lf1 {
    public final dp0 l;
    public final /* synthetic */ b m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveData$LifecycleBoundObserver(b bVar, dp0 dp0Var, rt1 rt1Var) {
        super(bVar, rt1Var);
        this.m = bVar;
        this.l = dp0Var;
    }

    @Override // defpackage.wg1
    public final void c() {
        this.l.W.f(this);
    }

    @Override // defpackage.lf1
    public final void d(nf1 nf1Var, hf1 hf1Var) {
        dp0 dp0Var = this.l;
        if1 if1Var = dp0Var.W.d;
        if (if1Var == if1.h) {
            b.a("removeObserver");
            wg1 wg1Var = (wg1) this.m.b.h(this.h);
            if (wg1Var == null) {
                return;
            }
            wg1Var.c();
            wg1Var.a(false);
            return;
        }
        if1 if1Var2 = null;
        while (if1Var2 != if1Var) {
            a(f());
            if1Var2 = if1Var;
            if1Var = dp0Var.W.d;
        }
    }

    @Override // defpackage.wg1
    public final boolean e(dp0 dp0Var) {
        return this.l == dp0Var;
    }

    @Override // defpackage.wg1
    public final boolean f() {
        return this.l.W.d.compareTo(if1.k) >= 0;
    }
}
