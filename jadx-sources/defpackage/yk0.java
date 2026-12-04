package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yk0 implements Iterator, n81 {
    public final Iterator h;
    public final zk0 i;
    public Object j;

    public yk0(Iterator it, zk0 zk0Var) {
        it.getClass();
        this.h = it;
        this.i = zk0Var;
        while (it.hasNext()) {
            Object next = it.next();
            this.j = next;
            if (this.i.a(next)) {
                return;
            }
        }
        this.j = null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.j != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object next;
        Object obj = this.j;
        obj.getClass();
        do {
            Iterator it = this.h;
            if (!it.hasNext()) {
                this.j = null;
                return obj;
            }
            next = it.next();
            this.j = next;
        } while (!this.i.a(next));
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
