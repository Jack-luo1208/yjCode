package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dq2 implements Iterator, n81 {
    public final /* synthetic */ int h;
    public final Object i;
    public boolean j = true;

    public /* synthetic */ dq2(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.h) {
        }
        return this.j;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                if (!this.j) {
                    throw new NoSuchElementException();
                }
                this.j = false;
                return obj;
            case 1:
                if (!this.j) {
                    throw new NoSuchElementException();
                }
                this.j = false;
                return obj;
            default:
                if (!this.j) {
                    throw new NoSuchElementException();
                }
                this.j = false;
                return ((uu1) obj).h;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
