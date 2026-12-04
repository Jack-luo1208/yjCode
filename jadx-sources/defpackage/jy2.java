package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class jy2 extends hm1 implements SubMenu {
    public final lm1 A;
    public final hm1 z;

    public jy2(Context context, hm1 hm1Var, lm1 lm1Var) {
        super(context);
        this.z = hm1Var;
        this.A = lm1Var;
    }

    @Override // defpackage.hm1
    public final boolean d(lm1 lm1Var) {
        return this.z.d(lm1Var);
    }

    @Override // defpackage.hm1
    public final boolean e(hm1 hm1Var, MenuItem menuItem) {
        return super.e(hm1Var, menuItem) || this.z.e(hm1Var, menuItem);
    }

    @Override // defpackage.hm1
    public final boolean f(lm1 lm1Var) {
        return this.z.f(lm1Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.hm1
    public final String j() {
        lm1 lm1Var = this.A;
        int i = lm1Var != null ? lm1Var.a : 0;
        if (i == 0) {
            return null;
        }
        return jv1.d(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.hm1
    public final hm1 k() {
        return this.z.k();
    }

    @Override // defpackage.hm1
    public final boolean m() {
        return this.z.m();
    }

    @Override // defpackage.hm1
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.hm1
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.hm1, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.hm1, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }
}
