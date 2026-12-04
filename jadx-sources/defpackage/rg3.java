package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rg3 extends pa3 implements q2 {
    public static final AccelerateInterpolator D = new AccelerateInterpolator();
    public static final DecelerateInterpolator E = new DecelerateInterpolator();
    public final pg3 A;
    public final pg3 B;
    public final uz1 C;
    public Context f;
    public Context g;
    public ActionBarOverlayLayout h;
    public ActionBarContainer i;
    public z00 j;
    public ActionBarContextView k;
    public final View l;
    public boolean m;
    public qg3 n;
    public qg3 o;
    public m9 p;
    public boolean q;
    public final ArrayList r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public ni0 x;
    public boolean y;
    public boolean z;

    public rg3(Activity activity, boolean z) {
        new ArrayList();
        this.r = new ArrayList();
        this.s = 0;
        this.t = true;
        this.w = true;
        this.A = new pg3(this, 0);
        this.B = new pg3(this, 1);
        this.C = new uz1(25, this);
        View decorView = activity.getWindow().getDecorView();
        G0(decorView);
        if (z) {
            return;
        }
        this.l = decorView.findViewById(R.id.content);
    }

    public rg3(Dialog dialog) {
        new ArrayList();
        this.r = new ArrayList();
        this.s = 0;
        this.t = true;
        this.w = true;
        this.A = new pg3(this, 0);
        this.B = new pg3(this, 1);
        this.C = new uz1(25, this);
        G0(dialog.getWindow().getDecorView());
    }

    @Override // defpackage.pa3
    public final ra3 A0(m9 m9Var) {
        qg3 qg3Var = this.n;
        if (qg3Var != null) {
            qg3Var.b();
        }
        this.h.setHideOnContentScrollEnabled(false);
        this.k.e();
        qg3 qg3Var2 = new qg3(this, this.k.getContext(), m9Var);
        hm1 hm1Var = qg3Var2.l;
        hm1Var.w();
        try {
            if (!((l) qg3Var2.m.i).C(qg3Var2, hm1Var)) {
                return null;
            }
            this.n = qg3Var2;
            qg3Var2.j();
            this.k.c(qg3Var2);
            F0(true);
            return qg3Var2;
        } finally {
            hm1Var.v();
        }
    }

    @Override // defpackage.pa3
    public final int C() {
        return ((c43) this.j).b;
    }

    public final void F0(boolean z) {
        he3 i;
        he3 he3Var;
        boolean z2 = this.v;
        if (z) {
            if (!z2) {
                this.v = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.h;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                I0(false);
            }
        } else if (z2) {
            this.v = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.h;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            I0(false);
        }
        boolean isLaidOut = this.i.isLaidOut();
        z00 z00Var = this.j;
        if (!isLaidOut) {
            if (z) {
                ((c43) z00Var).a.setVisibility(4);
                this.k.setVisibility(0);
                return;
            } else {
                ((c43) z00Var).a.setVisibility(0);
                this.k.setVisibility(8);
                return;
            }
        }
        if (z) {
            c43 c43Var = (c43) z00Var;
            i = tc3.b(c43Var.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new b43(c43Var, 4));
            he3Var = this.k.i(0, 200L);
        } else {
            c43 c43Var2 = (c43) z00Var;
            he3 b = tc3.b(c43Var2.a);
            b.a(1.0f);
            b.c(200L);
            b.d(new b43(c43Var2, 0));
            i = this.k.i(8, 100L);
            he3Var = b;
        }
        ni0 ni0Var = new ni0();
        ArrayList arrayList = (ArrayList) ni0Var.j;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) he3Var.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(he3Var);
        ni0Var.b();
    }

    public final void G0(View view) {
        z00 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(ai.workbuddy.mobile.R.id.decor_content_parent);
        this.h = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(ai.workbuddy.mobile.R.id.action_bar);
        if (findViewById instanceof z00) {
            wrapper = (z00) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.j = wrapper;
        this.k = (ActionBarContextView) view.findViewById(ai.workbuddy.mobile.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(ai.workbuddy.mobile.R.id.action_bar_container);
        this.i = actionBarContainer;
        z00 z00Var = this.j;
        if (z00Var == null || this.k == null || actionBarContainer == null) {
            w82.r(rg3.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((c43) z00Var).a.getContext();
        this.f = context;
        if ((((c43) this.j).b & 4) != 0) {
            this.m = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.j.getClass();
        H0(context.getResources().getBoolean(ai.workbuddy.mobile.R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f.obtainStyledAttributes(null, b42.a, ai.workbuddy.mobile.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.h;
            if (!actionBarOverlayLayout2.n) {
                w82.r("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.z = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.i;
            WeakHashMap weakHashMap = tc3.a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void H0(boolean z) {
        if (z) {
            this.i.setTabContainer(null);
            ((c43) this.j).getClass();
        } else {
            ((c43) this.j).getClass();
            this.i.setTabContainer(null);
        }
        this.j.getClass();
        ((c43) this.j).a.setCollapsible(false);
        this.h.setHasNonEmbeddedTabs(false);
    }

    public final void I0(boolean z) {
        int i = 1;
        boolean z2 = this.v || !this.u;
        boolean z3 = this.w;
        uz1 uz1Var = this.C;
        View view = this.l;
        if (!z2) {
            if (z3) {
                this.w = false;
                ni0 ni0Var = this.x;
                if (ni0Var != null) {
                    ni0Var.a();
                }
                int i2 = this.s;
                pg3 pg3Var = this.A;
                if (i2 != 0 || (!this.y && !z)) {
                    pg3Var.a();
                    return;
                }
                this.i.setAlpha(1.0f);
                this.i.setTransitioning(true);
                ni0 ni0Var2 = new ni0();
                ArrayList arrayList = (ArrayList) ni0Var2.j;
                float f = -this.i.getHeight();
                if (z) {
                    this.i.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                he3 b = tc3.b(this.i);
                b.e(f);
                View view2 = (View) b.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(uz1Var != null ? new n7(uz1Var, i, view2) : null);
                }
                if (!ni0Var2.i) {
                    arrayList.add(b);
                }
                if (this.t && view != null) {
                    he3 b2 = tc3.b(view);
                    b2.e(f);
                    if (!ni0Var2.i) {
                        arrayList.add(b2);
                    }
                }
                boolean z4 = ni0Var2.i;
                if (!z4) {
                    ni0Var2.k = D;
                }
                if (!z4) {
                    ni0Var2.h = 250L;
                }
                if (!z4) {
                    ni0Var2.l = pg3Var;
                }
                this.x = ni0Var2;
                ni0Var2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.w = true;
        ni0 ni0Var3 = this.x;
        if (ni0Var3 != null) {
            ni0Var3.a();
        }
        this.i.setVisibility(0);
        int i3 = this.s;
        pg3 pg3Var2 = this.B;
        if (i3 == 0 && (this.y || z)) {
            this.i.setTranslationY(0.0f);
            float f2 = -this.i.getHeight();
            if (z) {
                this.i.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.i.setTranslationY(f2);
            ni0 ni0Var4 = new ni0();
            ArrayList arrayList2 = (ArrayList) ni0Var4.j;
            he3 b3 = tc3.b(this.i);
            b3.e(0.0f);
            View view3 = (View) b3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(uz1Var != null ? new n7(uz1Var, i, view3) : null);
            }
            if (!ni0Var4.i) {
                arrayList2.add(b3);
            }
            if (this.t && view != null) {
                view.setTranslationY(f2);
                he3 b4 = tc3.b(view);
                b4.e(0.0f);
                if (!ni0Var4.i) {
                    arrayList2.add(b4);
                }
            }
            boolean z5 = ni0Var4.i;
            if (!z5) {
                ni0Var4.k = E;
            }
            if (!z5) {
                ni0Var4.h = 250L;
            }
            if (!z5) {
                ni0Var4.l = pg3Var2;
            }
            this.x = ni0Var4;
            ni0Var4.b();
        } else {
            this.i.setAlpha(1.0f);
            this.i.setTranslationY(0.0f);
            if (this.t && view != null) {
                view.setTranslationY(0.0f);
            }
            pg3Var2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.h;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = tc3.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    @Override // defpackage.pa3
    public final Context L() {
        if (this.g == null) {
            TypedValue typedValue = new TypedValue();
            this.f.getTheme().resolveAttribute(ai.workbuddy.mobile.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.g = new ContextThemeWrapper(this.f, i);
            } else {
                this.g = this.f;
            }
        }
        return this.g;
    }

    @Override // defpackage.pa3
    public final void a0() {
        H0(this.f.getResources().getBoolean(ai.workbuddy.mobile.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // defpackage.pa3
    public final boolean c0(int i, KeyEvent keyEvent) {
        hm1 hm1Var;
        qg3 qg3Var = this.n;
        if (qg3Var == null || (hm1Var = qg3Var.l) == null) {
            return false;
        }
        hm1Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return hm1Var.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.pa3
    public final boolean j() {
        v33 v33Var;
        z00 z00Var = this.j;
        if (z00Var == null || (v33Var = ((c43) z00Var).a.T) == null || v33Var.i == null) {
            return false;
        }
        v33 v33Var2 = ((c43) z00Var).a.T;
        lm1 lm1Var = v33Var2 == null ? null : v33Var2.i;
        if (lm1Var == null) {
            return true;
        }
        lm1Var.collapseActionView();
        return true;
    }

    @Override // defpackage.pa3
    public final void o0(boolean z) {
        if (this.m) {
            return;
        }
        p0(z);
    }

    @Override // defpackage.pa3
    public final void p0(boolean z) {
        int i = z ? 4 : 0;
        c43 c43Var = (c43) this.j;
        int i2 = c43Var.b;
        this.m = true;
        c43Var.a((i & 4) | (i2 & (-5)));
    }

    @Override // defpackage.pa3
    public final void r0(Drawable drawable) {
        c43 c43Var = (c43) this.j;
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
        ni0 ni0Var;
        this.y = z;
        if (z || (ni0Var = this.x) == null) {
            return;
        }
        ni0Var.a();
    }

    @Override // defpackage.pa3
    public final void t(boolean z) {
        if (z == this.q) {
            return;
        }
        this.q = z;
        ArrayList arrayList = this.r;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        ya.a();
    }

    @Override // defpackage.pa3
    public final void t0(CharSequence charSequence) {
        c43 c43Var = (c43) this.j;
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
        c43 c43Var = (c43) this.j;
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
