package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uw2 extends ra3 implements fm1 {
    public Context k;
    public ActionBarContextView l;
    public m9 m;
    public WeakReference n;
    public boolean o;
    public hm1 p;

    @Override // defpackage.ra3
    public final void b() {
        if (this.o) {
            return;
        }
        this.o = true;
        this.m.D(this);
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
        return this.p;
    }

    @Override // defpackage.ra3
    public final MenuInflater f() {
        return new wy2(this.l.getContext());
    }

    @Override // defpackage.ra3
    public final CharSequence g() {
        return this.l.getSubtitle();
    }

    @Override // defpackage.fm1
    public final boolean h(hm1 hm1Var, MenuItem menuItem) {
        return ((l) this.m.i).B(this, menuItem);
    }

    @Override // defpackage.ra3
    public final CharSequence i() {
        return this.l.getTitle();
    }

    @Override // defpackage.ra3
    public final void j() {
        this.m.E(this, this.p);
    }

    @Override // defpackage.ra3
    public final boolean k() {
        return this.l.z;
    }

    @Override // defpackage.ra3
    public final void m(View view) {
        this.l.setCustomView(view);
        this.n = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.ra3
    public final void n(int i) {
        o(this.k.getString(i));
    }

    @Override // defpackage.ra3
    public final void o(CharSequence charSequence) {
        this.l.setSubtitle(charSequence);
    }

    @Override // defpackage.ra3
    public final void p(int i) {
        q(this.k.getString(i));
    }

    @Override // defpackage.ra3
    public final void q(CharSequence charSequence) {
        this.l.setTitle(charSequence);
    }

    @Override // defpackage.ra3
    public final void r(boolean z) {
        this.j = z;
        this.l.setTitleOptional(z);
    }

    @Override // defpackage.fm1
    public final void x(hm1 hm1Var) {
        j();
        b3 b3Var = this.l.k;
        if (b3Var != null) {
            b3Var.n();
        }
    }
}
