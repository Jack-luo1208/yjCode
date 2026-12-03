package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ct2 implements Iterator {
    public boolean h;
    public final int i;
    public final /* synthetic */ dt2 j;

    public ct2(dt2 dt2Var) {
        int i;
        this.j = dt2Var;
        i = ((AbstractList) dt2Var).modCount;
        this.i = i;
    }

    public final void a() {
        int i;
        int i2;
        dt2 dt2Var = this.j;
        i = ((AbstractList) dt2Var).modCount;
        int i3 = this.i;
        if (i == i3) {
            return;
        }
        i2 = ((AbstractList) dt2Var).modCount;
        throw new ConcurrentModificationException("ModCount: " + i2 + "; expected: " + i3);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.h;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.h) {
            throw new NoSuchElementException();
        }
        this.h = true;
        a();
        return this.j.i;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        this.j.clear();
    }
}
