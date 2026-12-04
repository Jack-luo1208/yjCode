package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class c0 implements Iterator, n81 {
    public int h;
    public Object i;

    public abstract void c();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.h;
        if (i == 0) {
            this.h = 3;
            c();
            return this.h == 1;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        ya.i("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.h;
        if (i == 1) {
            this.h = 0;
            return this.i;
        }
        if (i != 2) {
            this.h = 3;
            c();
            if (this.h == 1) {
                this.h = 0;
                return this.i;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
