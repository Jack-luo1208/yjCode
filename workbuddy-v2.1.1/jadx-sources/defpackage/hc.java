package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hc extends ec {
    public Object[] h;
    public int i;

    @Override // defpackage.ec
    public final int c() {
        return this.i;
    }

    @Override // defpackage.ec
    public final Object get(int i) {
        Object[] objArr = this.h;
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    @Override // defpackage.ec
    public final void h(int i, z6 z6Var) {
        Object[] objArr = this.h;
        if (objArr.length <= i) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i);
            this.h = Arrays.copyOf(this.h, length);
        }
        Object[] objArr2 = this.h;
        if (objArr2[i] == null) {
            this.i++;
        }
        objArr2[i] = z6Var;
    }

    @Override // defpackage.ec, java.lang.Iterable
    public final Iterator iterator() {
        return new gc(this);
    }
}
