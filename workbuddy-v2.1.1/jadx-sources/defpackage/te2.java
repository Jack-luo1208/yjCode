package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class te2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ve2 b;

    public /* synthetic */ te2(ve2 ve2Var, int i) {
        this.a = i;
        this.b = ve2Var;
    }

    public final int a(View view) {
        int right;
        int i;
        switch (this.a) {
            case 0:
                we2 we2Var = (we2) view.getLayoutParams();
                right = view.getRight() + ((we2) view.getLayoutParams()).b.right;
                i = ((ViewGroup.MarginLayoutParams) we2Var).rightMargin;
                break;
            default:
                we2 we2Var2 = (we2) view.getLayoutParams();
                right = view.getBottom() + ((we2) view.getLayoutParams()).b.bottom;
                i = ((ViewGroup.MarginLayoutParams) we2Var2).bottomMargin;
                break;
        }
        return right + i;
    }

    public final int b(View view) {
        int left;
        int i;
        switch (this.a) {
            case 0:
                we2 we2Var = (we2) view.getLayoutParams();
                left = view.getLeft() - ((we2) view.getLayoutParams()).b.left;
                i = ((ViewGroup.MarginLayoutParams) we2Var).leftMargin;
                break;
            default:
                we2 we2Var2 = (we2) view.getLayoutParams();
                left = view.getTop() - ((we2) view.getLayoutParams()).b.top;
                i = ((ViewGroup.MarginLayoutParams) we2Var2).topMargin;
                break;
        }
        return left - i;
    }

    public final int c() {
        int i;
        int F;
        int i2 = this.a;
        ve2 ve2Var = this.b;
        switch (i2) {
            case 0:
                i = ve2Var.n;
                F = ve2Var.F();
                break;
            default:
                i = ve2Var.o;
                F = ve2Var.D();
                break;
        }
        return i - F;
    }

    public final int d() {
        int i = this.a;
        ve2 ve2Var = this.b;
        switch (i) {
            case 0:
                return ve2Var.E();
            default:
                return ve2Var.G();
        }
    }
}
