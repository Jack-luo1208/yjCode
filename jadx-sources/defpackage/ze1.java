package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ze1 extends m83 {
    public final /* synthetic */ int f;
    public final SideSheetBehavior g;

    public /* synthetic */ ze1(SideSheetBehavior sideSheetBehavior, int i) {
        this.f = i;
        this.g = sideSheetBehavior;
    }

    @Override // defpackage.m83
    public final int B() {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                return sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }

    @Override // defpackage.m83
    public final int C() {
        switch (this.f) {
            case 0:
                return -this.g.l;
            default:
                return v();
        }
    }

    @Override // defpackage.m83
    public final int D(View view) {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                return view.getRight() + sideSheetBehavior.o;
            default:
                return view.getLeft() - sideSheetBehavior.o;
        }
    }

    @Override // defpackage.m83
    public final int E(CoordinatorLayout coordinatorLayout) {
        switch (this.f) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // defpackage.m83
    public final int F() {
        switch (this.f) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // defpackage.m83
    public final boolean I(float f) {
        switch (this.f) {
            case 0:
                if (f > 0.0f) {
                }
                break;
            default:
                if (f < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.m83
    public final boolean J(View view) {
        switch (this.f) {
            case 0:
                if (view.getRight() < (v() - y()) / 2) {
                    break;
                }
                break;
            default:
                if (view.getLeft() > (v() + this.g.m) / 2) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.m83
    public final boolean L(float f, float f2) {
        switch (this.f) {
            case 0:
                if (Math.abs(f) <= Math.abs(f2) || Math.abs(f) <= 500.0f) {
                }
                break;
            default:
                if (Math.abs(f) <= Math.abs(f2) || Math.abs(f) <= 500.0f) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.m83
    public final boolean a0(View view, float f) {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                if (Math.abs((f * sideSheetBehavior.k) + view.getLeft()) > 0.5f) {
                    break;
                }
                break;
            default:
                if (Math.abs((f * sideSheetBehavior.k) + view.getRight()) > 0.5f) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.m83
    public final int f(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // defpackage.m83
    public final void f0(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        switch (this.f) {
            case 0:
                marginLayoutParams.leftMargin = i;
                break;
            default:
                marginLayoutParams.rightMargin = i;
                break;
        }
    }

    @Override // defpackage.m83
    public final float g(int i) {
        switch (this.f) {
            case 0:
                float y = y();
                return (i - y) / (v() - y);
            default:
                float f = this.g.m;
                return (f - i) / (f - v());
        }
    }

    @Override // defpackage.m83
    public final void g0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        int i3 = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i3) {
            case 0:
                if (i <= sideSheetBehavior.m) {
                    marginLayoutParams.leftMargin = i2;
                    break;
                }
                break;
            default:
                int i4 = sideSheetBehavior.m;
                if (i <= i4) {
                    marginLayoutParams.rightMargin = i4 - i;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.m83
    public final int t(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // defpackage.m83
    public final int v() {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                return Math.max(0, sideSheetBehavior.n + sideSheetBehavior.o);
            default:
                return Math.max(0, (sideSheetBehavior.m - sideSheetBehavior.l) - sideSheetBehavior.o);
        }
    }

    @Override // defpackage.m83
    public final int y() {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                return (-sideSheetBehavior.l) - sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }
}
