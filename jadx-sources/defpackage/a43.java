package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a43 extends pa3 {
    public final c43 f;
    public final Window.Callback g;
    public final z33 h;
    public boolean i;
    public boolean j;
    public boolean k;
    public final ArrayList l = new ArrayList();
    public final a5 m = new a5(25, this);

    public a43(Toolbar toolbar, CharSequence charSequence, t8 t8Var) {
        z33 z33Var = new z33(this);
        toolbar.getClass();
        c43 c43Var = new c43(toolbar, false);
        this.f = c43Var;
        t8Var.getClass();
        this.g = t8Var;
        c43Var.k = t8Var;
        toolbar.setOnMenuItemClickListener(z33Var);
        if (!c43Var.g) {
            c43Var.h = charSequence;
            if ((c43Var.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (c43Var.g) {
                    tc3.q(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.h = new z33(this);
    }

    @Override // defpackage.pa3
    public final int C() {
        return this.f.b;
    }

    public final Menu F0() {
        boolean z = this.j;
        c43 c43Var = this.f;
        if (!z) {
            xi xiVar = new xi(6, this);
            z33 z33Var = new z33(this);
            Toolbar toolbar = c43Var.a;
            toolbar.U = xiVar;
            toolbar.V = z33Var;
            ActionMenuView actionMenuView = toolbar.h;
            if (actionMenuView != null) {
                actionMenuView.B = xiVar;
                actionMenuView.C = z33Var;
            }
            this.j = true;
        }
        return c43Var.a.getMenu();
    }

    @Override // defpackage.pa3
    public final Context L() {
        return this.f.a.getContext();
    }

    @Override // defpackage.pa3
    public final boolean Q() {
        c43 c43Var = this.f;
        Toolbar toolbar = c43Var.a;
        a5 a5Var = this.m;
        toolbar.removeCallbacks(a5Var);
        Toolbar toolbar2 = c43Var.a;
        WeakHashMap weakHashMap = tc3.a;
        toolbar2.postOnAnimation(a5Var);
        return true;
    }

    @Override // defpackage.pa3
    public final void a0() {
    }

    @Override // defpackage.pa3
    public final void b0() {
        this.f.a.removeCallbacks(this.m);
    }

    @Override // defpackage.pa3
    public final boolean c0(int i, KeyEvent keyEvent) {
        Menu F0 = F0();
        if (F0 == null) {
            return false;
        }
        F0.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return F0.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.pa3
    public final boolean d0(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            e0();
        }
        return true;
    }

    @Override // defpackage.pa3
    public final boolean e0() {
        return this.f.a.u();
    }

    @Override // defpackage.pa3
    public final boolean h() {
        b3 b3Var;
        ActionMenuView actionMenuView = this.f.a.h;
        return (actionMenuView == null || (b3Var = actionMenuView.A) == null || !b3Var.c()) ? false : true;
    }

    @Override // defpackage.pa3
    public final boolean j() {
        lm1 lm1Var;
        v33 v33Var = this.f.a.T;
        if (v33Var == null || (lm1Var = v33Var.i) == null) {
            return false;
        }
        if (v33Var == null) {
            lm1Var = null;
        }
        if (lm1Var == null) {
            return true;
        }
        lm1Var.collapseActionView();
        return true;
    }

    @Override // defpackage.pa3
    public final void o0(boolean z) {
    }

    @Override // defpackage.pa3
    public final void p0(boolean z) {
        int i = z ? 4 : 0;
        c43 c43Var = this.f;
        c43Var.a((i & 4) | (c43Var.b & (-5)));
    }

    @Override // defpackage.pa3
    public final void r0(Drawable drawable) {
        c43 c43Var = this.f;
        c43Var.f = drawable;
        int i = c43Var.b & 4;
        Toolbar toolbar = c43Var.a;
        if (i == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        if (drawable == null) {
            drawable = c43Var.o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // defpackage.pa3
    public final void s0(boolean z) {
    }

    @Override // defpackage.pa3
    public final void t(boolean z) {
        if (z == this.k) {
            return;
        }
        this.k = z;
        ArrayList arrayList = this.l;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        ya.a();
    }

    @Override // defpackage.pa3
    public final void t0(CharSequence charSequence) {
        c43 c43Var = this.f;
        c43Var.g = true;
        Toolbar toolbar = c43Var.a;
        c43Var.h = charSequence;
        if ((c43Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c43Var.g) {
                tc3.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.pa3
    public final void v0(CharSequence charSequence) {
        c43 c43Var = this.f;
        if (c43Var.g) {
            return;
        }
        Toolbar toolbar = c43Var.a;
        c43Var.h = charSequence;
        if ((c43Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c43Var.g) {
                tc3.q(toolbar.getRootView(), charSequence);
            }
        }
    }
}
