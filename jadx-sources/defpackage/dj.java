package defpackage;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dj extends zi {
    public final Boolean a;
    public final wh3 b;
    public Window c;
    public boolean d;

    public dj(View view, wh3 wh3Var) {
        this.b = wh3Var;
        zk1 zk1Var = BottomSheetBehavior.D(view).i;
        ColorStateList backgroundTintList = zk1Var != null ? zk1Var.i.d : view.getBackgroundTintList();
        if (backgroundTintList != null) {
            this.a = Boolean.valueOf(ij.z(backgroundTintList.getDefaultColor()));
            return;
        }
        ColorStateList E = f00.E(view.getBackground());
        Integer valueOf = E != null ? Integer.valueOf(E.getDefaultColor()) : null;
        if (valueOf != null) {
            this.a = Boolean.valueOf(ij.z(valueOf.intValue()));
        } else {
            this.a = null;
        }
    }

    @Override // defpackage.zi
    public final void a(View view) {
        d(view);
    }

    @Override // defpackage.zi
    public final void b(View view, float f) {
        d(view);
    }

    @Override // defpackage.zi
    public final void c(View view, int i) {
        d(view);
    }

    public final void d(View view) {
        int top = view.getTop();
        wh3 wh3Var = this.b;
        if (top < wh3Var.d()) {
            Window window = this.c;
            if (window != null) {
                Boolean bool = this.a;
                boolean booleanValue = bool == null ? this.d : bool.booleanValue();
                uz1 uz1Var = new uz1(window.getDecorView());
                int i = Build.VERSION.SDK_INT;
                (i >= 35 ? new ai3(window, uz1Var) : i >= 30 ? new zh3(window, uz1Var) : i >= 26 ? new yh3(window, uz1Var) : new xh3(window, uz1Var)).U(booleanValue);
            }
            view.setPadding(view.getPaddingLeft(), wh3Var.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.c;
            if (window2 != null) {
                boolean z = this.d;
                uz1 uz1Var2 = new uz1(window2.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                (i2 >= 35 ? new ai3(window2, uz1Var2) : i2 >= 30 ? new zh3(window2, uz1Var2) : i2 >= 26 ? new yh3(window2, uz1Var2) : new xh3(window2, uz1Var2)).U(z);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.c == window) {
            return;
        }
        this.c = window;
        if (window != null) {
            this.d = ((f73) new uz1(window, window.getDecorView()).i).J();
        }
    }
}
