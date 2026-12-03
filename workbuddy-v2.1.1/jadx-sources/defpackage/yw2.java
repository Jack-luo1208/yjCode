package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yw2 extends qm1 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public boolean A;
    public final Context i;
    public final hm1 j;
    public final em1 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final wm1 o;
    public PopupWindow.OnDismissListener r;
    public View s;
    public View t;
    public xm1 u;
    public ViewTreeObserver v;
    public boolean w;
    public boolean x;
    public int y;
    public final t9 p = new t9(3, this);
    public final ko q = new ko(5, this);
    public int z = 0;

    public yw2(Context context, hm1 hm1Var, View view, int i, boolean z) {
        this.i = context;
        this.j = hm1Var;
        this.l = z;
        this.k = new em1(hm1Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.n = i;
        Resources resources = context.getResources();
        this.m = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.s = view;
        this.o = new wm1(context, null, i, 0);
        hm1Var.b(this, context);
    }

    @Override // defpackage.xr2
    public final void a() {
        View view;
        if (c()) {
            return;
        }
        if (this.w || (view = this.s) == null) {
            w82.r("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.t = view;
        wm1 wm1Var = this.o;
        l9 l9Var = wm1Var.G;
        l9 l9Var2 = wm1Var.G;
        l9Var.setOnDismissListener(this);
        wm1Var.w = this;
        wm1Var.F = true;
        l9Var2.setFocusable(true);
        View view2 = this.t;
        boolean z = this.v == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.v = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.p);
        }
        view2.addOnAttachStateChangeListener(this.q);
        wm1Var.v = view2;
        wm1Var.s = this.z;
        boolean z2 = this.x;
        Context context = this.i;
        em1 em1Var = this.k;
        if (!z2) {
            this.y = qm1.o(em1Var, context, this.m);
            this.x = true;
        }
        wm1Var.r(this.y);
        l9Var2.setInputMethodMode(2);
        Rect rect = this.h;
        wm1Var.E = rect != null ? new Rect(rect) : null;
        wm1Var.a();
        oa0 oa0Var = wm1Var.j;
        oa0Var.setOnKeyListener(this);
        if (this.A) {
            hm1 hm1Var = this.j;
            if (hm1Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) oa0Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(hm1Var.m);
                }
                frameLayout.setEnabled(false);
                oa0Var.addHeaderView(frameLayout, null, false);
            }
        }
        wm1Var.q(em1Var);
        wm1Var.a();
    }

    @Override // defpackage.ym1
    public final void b(hm1 hm1Var, boolean z) {
        if (hm1Var != this.j) {
            return;
        }
        dismiss();
        xm1 xm1Var = this.u;
        if (xm1Var != null) {
            xm1Var.b(hm1Var, z);
        }
    }

    @Override // defpackage.xr2
    public final boolean c() {
        return !this.w && this.o.G.isShowing();
    }

    @Override // defpackage.xr2
    public final void dismiss() {
        if (c()) {
            this.o.dismiss();
        }
    }

    @Override // defpackage.ym1
    public final void e(Parcelable parcelable) {
    }

    @Override // defpackage.ym1
    public final void f(xm1 xm1Var) {
        this.u = xm1Var;
    }

    @Override // defpackage.xr2
    public final oa0 h() {
        return this.o.j;
    }

    @Override // defpackage.ym1
    public final void j(boolean z) {
        this.x = false;
        em1 em1Var = this.k;
        if (em1Var != null) {
            em1Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.ym1
    public final boolean k(jy2 jy2Var) {
        boolean z;
        if (jy2Var.hasVisibleItems()) {
            sm1 sm1Var = new sm1(this.i, jy2Var, this.t, this.l, this.n, 0);
            xm1 xm1Var = this.u;
            sm1Var.h = xm1Var;
            qm1 qm1Var = sm1Var.i;
            if (qm1Var != null) {
                qm1Var.f(xm1Var);
            }
            int size = jy2Var.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = jy2Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            sm1Var.g = z;
            qm1 qm1Var2 = sm1Var.i;
            if (qm1Var2 != null) {
                qm1Var2.q(z);
            }
            sm1Var.j = this.r;
            this.r = null;
            this.j.c(false);
            wm1 wm1Var = this.o;
            int i2 = wm1Var.m;
            int o = wm1Var.o();
            if ((Gravity.getAbsoluteGravity(this.z, this.s.getLayoutDirection()) & 7) == 5) {
                i2 += this.s.getWidth();
            }
            if (!sm1Var.b()) {
                if (sm1Var.e != null) {
                    sm1Var.d(i2, o, true, true);
                }
            }
            xm1 xm1Var2 = this.u;
            if (xm1Var2 != null) {
                xm1Var2.r(jy2Var);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ym1
    public final boolean l() {
        return false;
    }

    @Override // defpackage.ym1
    public final Parcelable m() {
        return null;
    }

    @Override // defpackage.qm1
    public final void n(hm1 hm1Var) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.w = true;
        this.j.c(true);
        ViewTreeObserver viewTreeObserver = this.v;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.v = this.t.getViewTreeObserver();
            }
            this.v.removeGlobalOnLayoutListener(this.p);
            this.v = null;
        }
        this.t.removeOnAttachStateChangeListener(this.q);
        PopupWindow.OnDismissListener onDismissListener = this.r;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.qm1
    public final void p(View view) {
        this.s = view;
    }

    @Override // defpackage.qm1
    public final void q(boolean z) {
        this.k.j = z;
    }

    @Override // defpackage.qm1
    public final void r(int i) {
        this.z = i;
    }

    @Override // defpackage.qm1
    public final void s(int i) {
        this.o.m = i;
    }

    @Override // defpackage.qm1
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.r = onDismissListener;
    }

    @Override // defpackage.qm1
    public final void u(boolean z) {
        this.A = z;
    }

    @Override // defpackage.qm1
    public final void v(int i) {
        this.o.k(i);
    }
}
