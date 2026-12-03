package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jv {
    public final ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final /* synthetic */ ConstraintLayout h;

    public jv(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.a = constraintLayout2;
    }

    public static boolean a(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }

    public final void b(tv tvVar, ig igVar) {
        int makeMeasureSpec;
        int makeMeasureSpec2;
        int max;
        int max2;
        boolean z;
        int baseline;
        int i;
        if (tvVar == null) {
            return;
        }
        ev evVar = tvVar.J;
        ev evVar2 = tvVar.H;
        if (tvVar.f0 == 8) {
            igVar.e = 0;
            igVar.f = 0;
            igVar.g = 0;
            return;
        }
        if (tvVar.S == null) {
            return;
        }
        int i2 = igVar.a;
        int i3 = igVar.b;
        int i4 = igVar.c;
        int i5 = igVar.d;
        int i6 = this.b + this.c;
        int i7 = this.d;
        View view = tvVar.e0;
        int x = st2.x(i2);
        if (x == 0) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else if (x == 1) {
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i7, -2);
        } else if (x == 2) {
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i7, -2);
            boolean z2 = tvVar.q == 1;
            int i8 = igVar.j;
            if (i8 == 1 || i8 == 2) {
                boolean z3 = view.getMeasuredHeight() == tvVar.k();
                if (igVar.j == 2 || !z2 || ((z2 && z3) || tvVar.x())) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(tvVar.n(), 1073741824);
                }
            }
        } else if (x != 3) {
            makeMeasureSpec = 0;
        } else {
            int i9 = this.f;
            int i10 = evVar2 != null ? evVar2.g : 0;
            if (evVar != null) {
                i10 += evVar.g;
            }
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(i9, i7 + i10, -1);
        }
        int x2 = st2.x(i3);
        if (x2 == 0) {
            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        } else if (x2 == 1) {
            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i6, -2);
        } else if (x2 == 2) {
            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i6, -2);
            boolean z4 = tvVar.r == 1;
            int i11 = igVar.j;
            if (i11 == 1 || i11 == 2) {
                boolean z5 = view.getMeasuredWidth() == tvVar.n();
                if (igVar.j == 2 || !z4 || ((z4 && z5) || tvVar.y())) {
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(tvVar.k(), 1073741824);
                }
            }
        } else if (x2 != 3) {
            makeMeasureSpec2 = 0;
        } else {
            int i12 = this.g;
            int i13 = evVar2 != null ? tvVar.I.g : 0;
            if (evVar != null) {
                i13 += tvVar.K.g;
            }
            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, i6 + i13, -1);
        }
        uv uvVar = (uv) tvVar.S;
        ConstraintLayout constraintLayout = this.h;
        if (uvVar != null && pa3.u(constraintLayout.p, 256) && view.getMeasuredWidth() == tvVar.n() && view.getMeasuredWidth() < uvVar.n() && view.getMeasuredHeight() == tvVar.k() && view.getMeasuredHeight() < uvVar.k() && view.getBaseline() == tvVar.Z && !tvVar.w() && a(tvVar.F, makeMeasureSpec, tvVar.n()) && a(tvVar.G, makeMeasureSpec2, tvVar.k())) {
            igVar.e = tvVar.n();
            igVar.f = tvVar.k();
            igVar.g = tvVar.Z;
            return;
        }
        boolean z6 = i2 == 3;
        boolean z7 = i3 == 3;
        boolean z8 = i3 == 4 || i3 == 1;
        boolean z9 = i2 == 4 || i2 == 1;
        boolean z10 = z6 && tvVar.V > 0.0f;
        boolean z11 = z7 && tvVar.V > 0.0f;
        if (view == null) {
            return;
        }
        iv ivVar = (iv) view.getLayoutParams();
        int i14 = igVar.j;
        if (i14 != 1 && i14 != 2 && z6 && tvVar.q == 0 && z7 && tvVar.r == 0) {
            i = -1;
            z = false;
            baseline = 0;
            max2 = 0;
            max = 0;
        } else {
            if ((view instanceof ye3) && (tvVar instanceof jm0)) {
                ((ye3) view).j((jm0) tvVar, makeMeasureSpec, makeMeasureSpec2);
            } else {
                view.measure(makeMeasureSpec, makeMeasureSpec2);
            }
            tvVar.F = makeMeasureSpec;
            tvVar.G = makeMeasureSpec2;
            tvVar.g = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i15 = tvVar.t;
            max = i15 > 0 ? Math.max(i15, measuredWidth) : measuredWidth;
            int i16 = tvVar.u;
            if (i16 > 0) {
                max = Math.min(i16, max);
            }
            int i17 = tvVar.w;
            max2 = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
            int i18 = makeMeasureSpec2;
            int i19 = tvVar.x;
            if (i19 > 0) {
                max2 = Math.min(i19, max2);
            }
            if (!pa3.u(constraintLayout.p, 1)) {
                if (z10 && z8) {
                    max = (int) ((max2 * tvVar.V) + 0.5f);
                } else if (z11 && z9) {
                    max2 = (int) ((max / tvVar.V) + 0.5f);
                }
            }
            if (measuredWidth == max && measuredHeight == max2) {
                baseline = baseline2;
                i = -1;
                z = false;
            } else {
                if (measuredWidth != max) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
                }
                int makeMeasureSpec3 = measuredHeight != max2 ? View.MeasureSpec.makeMeasureSpec(max2, 1073741824) : i18;
                view.measure(makeMeasureSpec, makeMeasureSpec3);
                tvVar.F = makeMeasureSpec;
                tvVar.G = makeMeasureSpec3;
                z = false;
                tvVar.g = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                max = measuredWidth2;
                max2 = measuredHeight2;
                i = -1;
            }
        }
        boolean z12 = baseline != i ? true : z;
        igVar.i = (max == igVar.c && max2 == igVar.d) ? z : true;
        boolean z13 = ivVar.b0 ? true : z12;
        if (z13 && baseline != -1 && tvVar.Z != baseline) {
            igVar.i = true;
        }
        igVar.e = max;
        igVar.f = max2;
        igVar.h = z13;
        igVar.g = baseline;
    }
}
