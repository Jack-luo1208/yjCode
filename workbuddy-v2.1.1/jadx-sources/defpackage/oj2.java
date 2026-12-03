package defpackage;

import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oj2 implements ListIterator, n81 {
    public final /* synthetic */ int h = 0;
    public final ListIterator i;
    public final /* synthetic */ Object j;

    public oj2(pj2 pj2Var, int i) {
        this.j = pj2Var;
        this.i = pj2Var.h.listIterator(us.Z(i, pj2Var));
    }

    public oj2(vj1 vj1Var, int i) {
        this.j = vj1Var;
        this.i = ((List) vj1Var.i).listIterator(us.Z(i, vj1Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.h) {
            case 0:
                ListIterator listIterator = this.i;
                listIterator.add(obj);
                listIterator.previous();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.h) {
        }
        return this.i.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.h) {
        }
        return this.i.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.h) {
        }
        return this.i.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int previousIndex;
        int size;
        int i = this.h;
        ListIterator listIterator = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                previousIndex = listIterator.previousIndex();
                size = ((pj2) obj).size();
                break;
            default:
                previousIndex = listIterator.previousIndex();
                size = ((vj1) obj).size();
                break;
        }
        return (size - 1) - previousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.h) {
        }
        return this.i.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int nextIndex;
        int size;
        int i = this.h;
        ListIterator listIterator = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                nextIndex = listIterator.nextIndex();
                size = ((pj2) obj).size();
                break;
            default:
                nextIndex = listIterator.nextIndex();
                size = ((vj1) obj).size();
                break;
        }
        return (size - 1) - nextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.h) {
            case 0:
                this.i.remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.h) {
            case 0:
                this.i.set(obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
