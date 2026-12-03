package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uo extends m53 {
    public boolean a = false;
    public final ViewGroup b;

    public uo(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // defpackage.m53, defpackage.k53
    public final void c() {
        fr0.H(this.b, false);
    }

    @Override // defpackage.m53, defpackage.k53
    public final void d() {
        fr0.H(this.b, true);
    }

    @Override // defpackage.m53, defpackage.k53
    public final void e(l53 l53Var) {
        if (!this.a) {
            fr0.H(this.b, false);
        }
        l53Var.C(this);
    }

    @Override // defpackage.m53, defpackage.k53
    public final void g(l53 l53Var) {
        fr0.H(this.b, false);
        this.a = true;
    }
}
