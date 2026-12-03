package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.ig;
import defpackage.jm0;
import defpackage.t32;
import defpackage.tv;
import defpackage.ye3;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class Flow extends ye3 {
    public final jm0 q;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new int[32];
        this.n = new HashMap();
        this.j = context;
        super.g(attributeSet);
        jm0 jm0Var = new jm0();
        jm0Var.r0 = 0;
        jm0Var.s0 = 0;
        jm0Var.t0 = 0;
        jm0Var.u0 = 0;
        jm0Var.v0 = 0;
        jm0Var.w0 = 0;
        jm0Var.x0 = false;
        jm0Var.y0 = 0;
        jm0Var.z0 = 0;
        jm0Var.A0 = new ig();
        jm0Var.B0 = null;
        jm0Var.C0 = -1;
        jm0Var.D0 = -1;
        jm0Var.E0 = -1;
        jm0Var.F0 = -1;
        jm0Var.G0 = -1;
        jm0Var.H0 = -1;
        jm0Var.I0 = 0.5f;
        jm0Var.J0 = 0.5f;
        jm0Var.K0 = 0.5f;
        jm0Var.L0 = 0.5f;
        jm0Var.M0 = 0.5f;
        jm0Var.N0 = 0.5f;
        jm0Var.O0 = 0;
        jm0Var.P0 = 0;
        jm0Var.Q0 = 2;
        jm0Var.R0 = 2;
        jm0Var.S0 = 0;
        jm0Var.T0 = -1;
        jm0Var.U0 = 0;
        jm0Var.V0 = new ArrayList();
        jm0Var.W0 = null;
        jm0Var.X0 = null;
        jm0Var.Y0 = null;
        jm0Var.a1 = 0;
        this.q = jm0Var;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, t32.b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.q.U0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    jm0 jm0Var2 = this.q;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    jm0Var2.r0 = dimensionPixelSize;
                    jm0Var2.s0 = dimensionPixelSize;
                    jm0Var2.t0 = dimensionPixelSize;
                    jm0Var2.u0 = dimensionPixelSize;
                } else if (index == 18) {
                    jm0 jm0Var3 = this.q;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    jm0Var3.t0 = dimensionPixelSize2;
                    jm0Var3.v0 = dimensionPixelSize2;
                    jm0Var3.w0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.q.u0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.q.v0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.q.r0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.q.w0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.q.s0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.q.S0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.q.C0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.q.D0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.q.E0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.q.G0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.q.F0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.q.H0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.q.I0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.q.K0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.q.M0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.q.L0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.q.N0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.q.J0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.q.Q0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.q.R0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.q.O0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.q.P0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.q.T0 = obtainStyledAttributes.getInt(index, -1);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.k = this.q;
        i();
    }

    @Override // defpackage.gv
    public final void h(tv tvVar, boolean z) {
        jm0 jm0Var = this.q;
        int i = jm0Var.t0;
        if (i > 0 || jm0Var.u0 > 0) {
            if (z) {
                jm0Var.v0 = jm0Var.u0;
                jm0Var.w0 = i;
            } else {
                jm0Var.v0 = i;
                jm0Var.w0 = jm0Var.u0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0560  */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v7 */
    @Override // defpackage.ye3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(defpackage.jm0 r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 1396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Flow.j(jm0, int, int):void");
    }

    @Override // defpackage.gv, android.view.View
    public final void onMeasure(int i, int i2) {
        j(this.q, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.q.K0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.q.E0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.q.L0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.q.F0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.q.Q0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.q.I0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.q.O0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.q.C0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.q.T0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.q.U0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        jm0 jm0Var = this.q;
        jm0Var.r0 = i;
        jm0Var.s0 = i;
        jm0Var.t0 = i;
        jm0Var.u0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.q.s0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.q.v0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.q.w0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.q.r0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.q.R0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.q.J0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.q.P0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.q.D0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.q.S0 = i;
        requestLayout();
    }
}
