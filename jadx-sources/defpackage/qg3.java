package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qg3 extends ra3 implements fm1 {
    public final Context k;
    public final hm1 l;
    public m9 m;
    public WeakReference n;
    public final /* synthetic */ rg3 o;

    public qg3(rg3 rg3Var, Context context, m9 m9Var) {
        this.o = rg3Var;
        this.k = context;
        this.m = m9Var;
        hm1 hm1Var = new hm1(context);
        hm1Var.l = 1;
        this.l = hm1Var;
        hm1Var.e = this;
    }

    @Override // defpackage.ra3
    public final void b() {
        rg3 rg3Var = this.o;
        if (rg3Var.n != this) {
            return;
        }
        if (rg3Var.u) {
            rg3Var.o = this;
            rg3Var.p = this.m;
        } else {
            this.m.D(this);
        }
        this.m = null;
        rg3Var.F0(false);
        ActionBarContextView actionBarContextView = rg3Var.k;
        if (actionBarContextView.r == null) {
            actionBarContextView.e();
        }
        rg3Var.h.setHideOnContentScrollEnabled(rg3Var.z);
        rg3Var.n = null;
    }

    @Override // defpackage.ra3
    public final View c() {
        WeakReference weakReference = this.n;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.ra3
    public final hm1 e() {
        return this.l;
    }

    @Override // defpackage.ra3
    public final MenuInflater f() {
        return new wy2(this.k);
    }

    @Override // defpackage.ra3
    public final CharSequence g() {
        return this.o.k.getSubtitle();
    }

    @Override // defpackage.fm1
    public final boolean h(hm1 hm1Var, MenuItem menuItem) {
        m9 m9Var = this.m;
        if (m9Var != null) {
            return ((l) m9Var.i).B(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.ra3
    public final CharSequence i() {
        return this.o.k.getTitle();
    }

    @Override // defpackage.ra3
    public final void j() {
        if (this.o.n != this) {
            return;
        }
        hm1 hm1Var = this.l;
        hm1Var.w();
        try {
            this.m.E(this, hm1Var);
        } finally {
            hm1Var.v();
        }
    }

    @Override // defpackage.ra3
    public final boolean k() {
        return this.o.k.z;
    }

    @Override // defpackage.ra3
    public final void m(View view) {
        this.o.k.setCustomView(view);
        this.n = new WeakReference(view);
    }

    @Override // defpackage.ra3
    public final void n(int i) {
        o(this.o.f.getResources().getString(i));
    }

    @Override // defpackage.ra3
    public final void o(CharSequence charSequence) {
        this.o.k.setSubtitle(charSequence);
    }

    @Override // defpackage.ra3
    public final void p(int i) {
        q(this.o.f.getResources().getString(i));
    }

    @Override // defpackage.ra3
    public final void q(CharSequence charSequence) {
        this.o.k.setTitle(charSequence);
    }

    @Override // defpackage.ra3
    public final void r(boolean z) {
        this.j = z;
        this.o.k.setTitleOptional(z);
    }

    @Override // defpackage.fm1
    public final void x(hm1 hm1Var) {
        if (this.m == null) {
            return;
        }
        j();
        b3 b3Var = this.o.k.k;
        if (b3Var != null) {
            b3Var.n();
        }
    }
}
