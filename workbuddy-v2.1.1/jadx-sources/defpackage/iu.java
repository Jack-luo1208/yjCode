package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iu implements Iterator, n81 {
    public final /* synthetic */ int h = 1;
    public final Iterator i;
    public final Object j;

    public iu(d53 d53Var) {
        this.j = d53Var;
        this.i = d53Var.a.iterator();
    }

    public iu(Iterator it, Iterator it2) {
        it.getClass();
        it2.getClass();
        this.i = it;
        this.j = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.h) {
            case 0:
                return this.i.hasNext() || ((Iterator) this.j).hasNext();
            default:
                return this.i.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.h;
        Iterator it = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                return it.hasNext() ? it.next() : ((Iterator) obj).next();
            default:
                return ((d53) obj).b.invoke(it.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.h) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
