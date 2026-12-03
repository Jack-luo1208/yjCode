package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pa0 implements Iterator, n81 {
    public final /* synthetic */ int h = 1;
    public final Iterator i;
    public int j;

    public pa0(Iterator it) {
        it.getClass();
        this.i = it;
    }

    public pa0(qa0 qa0Var) {
        this.i = qa0Var.a.iterator();
        this.j = qa0Var.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.h;
        Iterator it = this.i;
        switch (i) {
            case 0:
                break;
            default:
                return it.hasNext();
        }
        while (this.j > 0 && it.hasNext()) {
            it.next();
            this.j--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.h;
        Iterator it = this.i;
        switch (i) {
            case 0:
                break;
            default:
                int i2 = this.j;
                this.j = i2 + 1;
                if (i2 >= 0) {
                    return new uz0(i2, it.next());
                }
                vs.S();
                throw null;
        }
        while (this.j > 0 && it.hasNext()) {
            it.next();
            this.j--;
        }
        return it.next();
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
