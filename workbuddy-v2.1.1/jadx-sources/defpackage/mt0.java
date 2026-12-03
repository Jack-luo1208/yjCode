package defpackage;

import android.util.SparseIntArray;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class mt0 extends rf {
    public final int[] q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt0(dm1 dm1Var, gy1 gy1Var, ms1 ms1Var) {
        super(dm1Var, gy1Var, ms1Var);
        dm1Var.getClass();
        gy1Var.getClass();
        ms1Var.getClass();
        SparseIntArray sparseIntArray = gy1Var.a;
        if (sparseIntArray != null) {
            this.q = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i = 0; i < size; i++) {
                this.q[i] = sparseIntArray.keyAt(i);
            }
        } else {
            this.q = new int[0];
        }
        this.i.getClass();
        this.p.getClass();
    }

    @Override // defpackage.rf
    public final Object b(int i) {
        return new byte[i];
    }

    @Override // defpackage.rf
    public final void c(Object obj) {
        ((byte[]) obj).getClass();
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
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.rf
    public final int g(int i) {
        return i;
    }
}
