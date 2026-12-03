package defpackage;

import ai.workbuddy.mobile.R;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wn0 extends b9 {
    public BottomSheetBehavior m;
    public FrameLayout n;
    public CoordinatorLayout o;
    public FrameLayout p;
    public boolean q;
    public boolean r;
    public boolean s;
    public dj t;
    public boolean u;
    public rz v;
    public cj w;

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.m == null) {
            g();
        }
        super.cancel();
    }

    public final void g() {
        if (this.n == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.n = frameLayout;
            this.o = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.n.findViewById(R.id.design_bottom_sheet);
            this.p = frameLayout2;
            BottomSheetBehavior D = BottomSheetBehavior.D(frameLayout2);
            this.m = D;
            D.w(this.w);
            this.m.N(this.q);
            this.v = new rz(this.m, this.p);
        }
    }

    public final void i() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.u && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.o;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            zk2.G(window, !z);
            dj djVar = this.t;
            if (djVar != null) {
                djVar.e(window);
            }
        }
        rz rzVar = this.v;
        if (rzVar == null) {
            return;
        }
        View view = (View) rzVar.k;
        boolean z2 = this.q;
        ak1 ak1Var = (ak1) rzVar.i;
        if (z2) {
            if (ak1Var != null) {
                ak1Var.b((zj1) rzVar.j, view, false);
            }
        } else if (ak1Var != null) {
            ak1Var.c(view);
        }
    }

    public final void j(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    public final FrameLayout k(View view, int i, ViewGroup.LayoutParams layoutParams) {
        g();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.n.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        int i2 = 2;
        if (this.u) {
            FrameLayout frameLayout = this.n;
            o7 o7Var = new o7(i2, this);
            WeakHashMap weakHashMap = tc3.a;
            lc3.c(frameLayout, o7Var);
        }
        this.p.removeAllViews();
        FrameLayout frameLayout2 = this.p;
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new n2(i2, this));
        tc3.p(this.p, new bb2(i2, this));
        this.p.setOnTouchListener(new zf(1));
        return this.n;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        i();
        Window window = getWindow();
        if (window == null) {
            return;
        }
        zk2.G(window, false);
        View findViewById = findViewById(R.id.container);
        if (findViewById != null) {
            findViewById.setFitsSystemWindows(false);
        }
        View findViewById2 = findViewById(R.id.coordinator);
        if (findViewById2 != null) {
            findViewById2.setFitsSystemWindows(false);
        }
    }

    @Override // defpackage.b9, defpackage.du, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        j(bundle);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(2);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setWindowAnimations(0);
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.design_bottom_sheet);
        if (frameLayout == null || (layoutParams = frameLayout.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = -1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        ak1 ak1Var;
        dj djVar = this.t;
        if (djVar != null) {
            djVar.e(null);
        }
        rz rzVar = this.v;
        if (rzVar == null || (ak1Var = (ak1) rzVar.i) == null) {
            return;
        }
        ak1Var.c((View) rzVar.k);
    }

    @Override // defpackage.du, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.m;
        if (bottomSheetBehavior == null || bottomSheetBehavior.N != 5) {
            return;
        }
        bottomSheetBehavior.P(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        rz rzVar;
        super.setCancelable(z);
        if (this.q != z) {
            this.q = z;
            BottomSheetBehavior bottomSheetBehavior = this.m;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.N(z);
            }
            if (getWindow() == null || (rzVar = this.v) == null) {
                return;
            }
            View view = (View) rzVar.k;
            boolean z2 = this.q;
            ak1 ak1Var = (ak1) rzVar.i;
            if (z2) {
                if (ak1Var != null) {
                    ak1Var.b((zj1) rzVar.j, view, false);
                }
            } else if (ak1Var != null) {
                ak1Var.c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.q) {
            this.q = true;
        }
        this.r = z;
        this.s = true;
    }

    @Override // defpackage.b9, defpackage.du, android.app.Dialog
    public final void setContentView(int i) {
        super.setContentView(k(null, i, null));
    }

    @Override // defpackage.b9, defpackage.du, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(k(view, 0, null));
    }

    @Override // defpackage.b9, defpackage.du, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(k(view, 0, layoutParams));
    }
}
