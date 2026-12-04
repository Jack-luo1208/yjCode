package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class af2 {
    public SparseArray a;
    public int b;

    public final ze2 a(int i) {
        SparseArray sparseArray = this.a;
        ze2 ze2Var = (ze2) sparseArray.get(i);
        if (ze2Var != null) {
            return ze2Var;
        }
        ze2 ze2Var2 = new ze2();
        sparseArray.put(i, ze2Var2);
        return ze2Var2;
    }
}
