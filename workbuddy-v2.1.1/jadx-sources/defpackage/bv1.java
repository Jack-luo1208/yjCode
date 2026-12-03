package defpackage;

import java.util.RandomAccess;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bv1 extends h0 implements RandomAccess {
    public final nl[] h;
    public final int[] i;

    public bv1(nl[] nlVarArr, int[] iArr) {
        this.h = nlVarArr;
        this.i = iArr;
    }

    @Override // defpackage.h0
    public final int c() {
        return this.h.length;
    }

    @Override // defpackage.h0, java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof nl) {
            return super.contains((nl) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.h[i];
    }

    @Override // defpackage.h0, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof nl) {
            return super.indexOf((nl) obj);
        }
        return -1;
    }

    @Override // defpackage.h0, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof nl) {
            return super.lastIndexOf((nl) obj);
        }
        return -1;
    }
}
