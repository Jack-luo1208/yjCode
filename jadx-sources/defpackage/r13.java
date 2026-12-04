package defpackage;

import android.graphics.Typeface;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r13 extends zk2 {
    public final /* synthetic */ aq1 h;
    public final /* synthetic */ t13 i;

    public r13(t13 t13Var, aq1 aq1Var) {
        this.i = t13Var;
        this.h = aq1Var;
    }

    @Override // defpackage.zk2
    public final void A(Typeface typeface) {
        t13 t13Var = this.i;
        Typeface create = Typeface.create(typeface, t13Var.d);
        t13Var.p = create;
        t13Var.n = true;
        this.h.V(create, false);
    }

    @Override // defpackage.zk2
    public final void z(int i) {
        this.i.n = true;
        this.h.U(i);
    }
}
