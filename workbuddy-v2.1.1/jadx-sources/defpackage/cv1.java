package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cv1 extends pf {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cv1(ve2 ve2Var, int i) {
        super(ve2Var);
        this.d = i;
    }

    @Override // defpackage.pf
    public final int f(View view) {
        int right;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                we2 we2Var = (we2) view.getLayoutParams();
                ((ve2) obj).getClass();
                right = view.getRight() + ((we2) view.getLayoutParams()).b.right;
                i = ((ViewGroup.MarginLayoutParams) we2Var).rightMargin;
                break;
            default:
                we2 we2Var2 = (we2) view.getLayoutParams();
                ((ve2) obj).getClass();
                right = view.getBottom() + ((we2) view.getLayoutParams()).b.bottom;
                i = ((ViewGroup.MarginLayoutParams) we2Var2).bottomMargin;
                break;
        }
        return right + i;
    }

    @Override // defpackage.pf
    public final int g(View view) {
        int A;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                we2 we2Var = (we2) view.getLayoutParams();
                ((ve2) obj).getClass();
                A = ve2.A(view) + ((ViewGroup.MarginLayoutParams) we2Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) we2Var).rightMargin;
                break;
            default:
                we2 we2Var2 = (we2) view.getLayoutParams();
                ((ve2) obj).getClass();
                A = ve2.z(view) + ((ViewGroup.MarginLayoutParams) we2Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) we2Var2).bottomMargin;
                break;
        }
        return A + i;
    }

    @Override // defpackage.pf
    public final int h(View view) {
        int z;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                we2 we2Var = (we2) view.getLayoutParams();
                ((ve2) obj).getClass();
                z = ve2.z(view) + ((ViewGroup.MarginLayoutParams) we2Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) we2Var).bottomMargin;
                break;
            default:
                we2 we2Var2 = (we2) view.getLayoutParams();
                ((ve2) obj).getClass();
                z = ve2.A(view) + ((ViewGroup.MarginLayoutParams) we2Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) we2Var2).rightMargin;
                break;
        }
        return z + i;
    }

    @Override // defpackage.pf
    public final int i(View view) {
        int left;
        int i;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                we2 we2Var = (we2) view.getLayoutParams();
                ((ve2) obj).getClass();
                left = view.getLeft() - ((we2) view.getLayoutParams()).b.left;
                i = ((ViewGroup.MarginLayoutParams) we2Var).leftMargin;
                break;
            default:
                we2 we2Var2 = (we2) view.getLayoutParams();
                ((ve2) obj).getClass();
                left = view.getTop() - ((we2) view.getLayoutParams()).b.top;
                i = ((ViewGroup.MarginLayoutParams) we2Var2).topMargin;
                break;
        }
        return left - i;
    }

    @Override // defpackage.pf
    public final int j() {
        switch (this.d) {
            case 0:
                return ((ve2) this.b).n;
            default:
                return ((ve2) this.b).o;
        }
    }

    @Override // defpackage.pf
    public final int k() {
        int i;
        int F;
        int i2 = this.d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ve2 ve2Var = (ve2) obj;
                i = ve2Var.n;
                F = ve2Var.F();
                break;
            default:
                ve2 ve2Var2 = (ve2) obj;
                i = ve2Var2.o;
                F = ve2Var2.D();
                break;
        }
        return i - F;
    }

    @Override // defpackage.pf
    public final int l() {
        switch (this.d) {
            case 0:
                return ((ve2) this.b).F();
            default:
                return ((ve2) this.b).D();
        }
    }

    @Override // defpackage.pf
    public final int m() {
        switch (this.d) {
            case 0:
                return ((ve2) this.b).l;
            default:
                return ((ve2) this.b).m;
        }
    }

    @Override // defpackage.pf
    public final int n() {
        switch (this.d) {
            case 0:
                return ((ve2) this.b).m;
            default:
                return ((ve2) this.b).l;
        }
    }

    @Override // defpackage.pf
    public final int o() {
        switch (this.d) {
            case 0:
                return ((ve2) this.b).E();
            default:
                return ((ve2) this.b).G();
        }
    }

    @Override // defpackage.pf
    public final int p() {
        int E;
        int F;
        int i = this.d;
        Object obj = this.b;
        switch (i) {
            case 0:
                ve2 ve2Var = (ve2) obj;
                E = ve2Var.n - ve2Var.E();
                F = ve2Var.F();
                break;
            default:
                ve2 ve2Var2 = (ve2) obj;
                E = ve2Var2.o - ve2Var2.G();
                F = ve2Var2.D();
                break;
        }
        return E - F;
    }

    @Override // defpackage.pf
    public final int q(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((ve2) obj2).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((ve2) obj2).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override // defpackage.pf
    public final int r(View view) {
        int i = this.d;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((ve2) obj2).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((ve2) obj2).K(view, rect2);
                return rect2.top;
        }
    }

    @Override // defpackage.pf
    public final void s(int i) {
        switch (this.d) {
            case 0:
                ((ve2) this.b).O(i);
                break;
            default:
                ((ve2) this.b).P(i);
                break;
        }
    }
}
