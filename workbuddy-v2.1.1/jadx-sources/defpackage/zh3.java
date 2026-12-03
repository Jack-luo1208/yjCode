package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import io.github.expo.kolibri.binary.StringScratchKt;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class zh3 extends f73 {
    public final WindowInsetsController e;
    public final uz1 f;
    public final Window g;

    public zh3(Window window, uz1 uz1Var) {
        WindowInsetsController insetsController;
        insetsController = window.getInsetsController();
        this.e = insetsController;
        this.f = uz1Var;
        this.g = window;
    }

    @Override // defpackage.f73
    public final void E(int i) {
        if ((i & 8) != 0) {
            ((uz1) this.f.i).l();
        }
        this.e.hide(i & (-9));
    }

    @Override // defpackage.f73
    public boolean J() {
        int systemBarsAppearance;
        Window window = this.g;
        if (window != null) {
            return (window.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }
        this.e.setSystemBarsAppearance(0, 0);
        systemBarsAppearance = this.e.getSystemBarsAppearance();
        return (systemBarsAppearance & 8) != 0;
    }

    @Override // defpackage.f73
    public void T(boolean z) {
        Window window = this.g;
        if (window != null) {
            if (!z) {
                n0(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.e;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(16, 16);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // defpackage.f73
    public void U(boolean z) {
        Window window = this.g;
        if (window != null) {
            if (!z) {
                n0(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.e;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // defpackage.f73
    public void X() {
        Window window = this.g;
        if (window == null) {
            this.e.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        n0(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | StringScratchKt.MAX_RETAINED_STRING_UNITS);
    }

    @Override // defpackage.f73
    public final void Y(int i) {
        if ((i & 8) != 0) {
            ((uz1) this.f.i).q();
        }
        this.e.show(i & (-9));
    }

    public final void n0(int i) {
        View decorView = this.g.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
