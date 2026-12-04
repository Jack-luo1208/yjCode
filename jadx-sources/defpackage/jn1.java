package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jn1 {
    public final SparseArray a;
    public i83 b;

    public jn1(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(i83 i83Var, int i, int i2) {
        int a = i83Var.a(i);
        SparseArray sparseArray = this.a;
        jn1 jn1Var = sparseArray == null ? null : (jn1) sparseArray.get(a);
        if (jn1Var == null) {
            jn1Var = new jn1(1);
            sparseArray.put(i83Var.a(i), jn1Var);
        }
        if (i2 > i) {
            jn1Var.a(i83Var, i + 1, i2);
        } else {
            jn1Var.b = i83Var;
        }
    }
}
