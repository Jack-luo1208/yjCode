package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f70 extends zi {
    public final pm2 a;
    public final View b;
    public float c;
    public float d;
    public float e;
    public final ValueAnimator f;

    public f70(pm2 pm2Var, d70 d70Var, float f) {
        d70Var.getClass();
        this.a = pm2Var;
        this.b = d70Var;
        this.c = d(pm2Var.getSheetLargestUndimmedDetentIndex());
        float d = d(a21.l(pm2Var.getSheetLargestUndimmedDetentIndex() + 1, 0, pm2Var.getSheetDetents().a.size() - 1));
        this.d = d;
        this.e = d - this.c;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, f);
        ofFloat.setDuration(1L);
        ofFloat.addUpdateListener(new e70(0, this));
        this.f = ofFloat;
    }

    @Override // defpackage.zi
    public final void b(View view, float f) {
        float f2 = this.c;
        if (f2 >= f || f >= this.d) {
            return;
        }
        this.f.setCurrentFraction((f - f2) / this.e);
    }

    @Override // defpackage.zi
    public final void c(View view, int i) {
        if (i == 1 || i == 2) {
            pm2 pm2Var = this.a;
            this.c = d(pm2Var.getSheetLargestUndimmedDetentIndex());
            float d = d(a21.l(pm2Var.getSheetLargestUndimmedDetentIndex() + 1, 0, pm2Var.getSheetDetents().a.size() - 1));
            this.d = d;
            this.e = d - this.c;
        }
    }

    public final float d(int i) {
        pm2 pm2Var = this.a;
        int size = pm2Var.getSheetDetents().a.size();
        if (size == 1) {
            return (i == -1 || i != 0) ? -1.0f : 1.0f;
        }
        if (size == 2) {
            if (i == -1) {
                return -1.0f;
            }
            if (i != 0) {
                return i != 1 ? -1.0f : 1.0f;
            }
            return 0.0f;
        }
        if (size != 3 || i == -1) {
            return -1.0f;
        }
        if (i == 0) {
            return 0.0f;
        }
        if (i != 1) {
            return i != 2 ? -1.0f : 1.0f;
        }
        BottomSheetBehavior<pm2> sheetBehavior = pm2Var.getSheetBehavior();
        sheetBehavior.getClass();
        return sheetBehavior.F;
    }
}
