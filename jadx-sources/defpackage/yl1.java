package defpackage;

import android.util.SparseIntArray;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class yl1 extends rf {
    public final int[] q;

    public yl1(dm1 dm1Var, gy1 gy1Var, hy1 hy1Var) {
        super(dm1Var, gy1Var, hy1Var);
        SparseIntArray sparseIntArray = gy1Var.a;
        sparseIntArray.getClass();
        this.q = new int[sparseIntArray.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.q;
            if (i >= iArr.length) {
                this.i.getClass();
                this.p.getClass();
                return;
            } else {
                iArr[i] = sparseIntArray.keyAt(i);
                i++;
            }
        }
    }

    @Override // defpackage.rf
    public final void c(Object obj) {
        xl1 xl1Var = (xl1) obj;
        xl1Var.getClass();
        xl1Var.close();
    }

    @Override // defpackage.rf
    public final int e(int i) {
        if (i <= 0) {
            throw new qf(Integer.valueOf(i));
        }
        for (int i2 : this.q) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    @Override // defpackage.rf
    public final int f(Object obj) {
        xl1 xl1Var = (xl1) obj;
        xl1Var.getClass();
        return xl1Var.D();
    }

    @Override // defpackage.rf
    public final int g(int i) {
        return i;
    }

    @Override // defpackage.rf
    public final boolean i(Object obj) {
        ((xl1) obj).getClass();
        return !r1.isClosed();
    }
}
