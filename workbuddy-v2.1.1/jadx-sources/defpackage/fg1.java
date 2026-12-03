package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fg1 implements ListIterator, n81 {
    public int i;
    public int k;
    public final k0 l;
    public final /* synthetic */ int h = 0;
    public int j = -1;

    public fg1(gg1 gg1Var, int i) {
        int i2;
        this.l = gg1Var;
        this.i = i;
        i2 = ((AbstractList) gg1Var).modCount;
        this.k = i2;
    }

    public fg1(hg1 hg1Var, int i) {
        int i2;
        this.l = hg1Var;
        this.i = i;
        i2 = ((AbstractList) hg1Var).modCount;
        this.k = i2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i;
        int i2;
        int i3 = this.h;
        k0 k0Var = this.l;
        switch (i3) {
            case 0:
                c();
                gg1 gg1Var = (gg1) k0Var;
                int i4 = this.i;
                this.i = i4 + 1;
                gg1Var.add(i4, obj);
                this.j = -1;
                i = ((AbstractList) gg1Var).modCount;
                this.k = i;
                break;
            default:
                d();
                hg1 hg1Var = (hg1) k0Var;
                int i5 = this.i;
                this.i = i5 + 1;
                hg1Var.add(i5, obj);
                this.j = -1;
                i2 = ((AbstractList) hg1Var).modCount;
                this.k = i2;
                break;
        }
    }

    public void c() {
        int i;
        i = ((AbstractList) ((gg1) this.l).l).modCount;
        if (i != this.k) {
            throw new ConcurrentModificationException();
        }
    }

    public void d() {
        int i;
        i = ((AbstractList) ((hg1) this.l)).modCount;
        if (i != this.k) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.h;
        k0 k0Var = this.l;
        switch (i) {
            case 0:
                if (this.i < ((gg1) k0Var).j) {
                    break;
                }
                break;
            default:
                if (this.i < ((hg1) k0Var).i) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.h) {
            case 0:
                if (this.i > 0) {
                }
                break;
            default:
                if (this.i > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.h;
        k0 k0Var = this.l;
        switch (i) {
            case 0:
                c();
                int i2 = this.i;
                gg1 gg1Var = (gg1) k0Var;
                if (i2 >= gg1Var.j) {
                    throw new NoSuchElementException();
                }
                this.i = i2 + 1;
                this.j = i2;
                return gg1Var.h[gg1Var.i + i2];
            default:
                d();
                int i3 = this.i;
                hg1 hg1Var = (hg1) k0Var;
                if (i3 >= hg1Var.i) {
                    throw new NoSuchElementException();
                }
                this.i = i3 + 1;
                this.j = i3;
                return hg1Var.h[i3];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.h) {
        }
        return this.i;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.h;
        k0 k0Var = this.l;
        switch (i) {
            case 0:
                c();
                int i2 = this.i;
                if (i2 <= 0) {
                    throw new NoSuchElementException();
                }
                int i3 = i2 - 1;
                this.i = i3;
                this.j = i3;
                gg1 gg1Var = (gg1) k0Var;
                return gg1Var.h[gg1Var.i + i3];
            default:
                d();
                int i4 = this.i;
                if (i4 <= 0) {
                    throw new NoSuchElementException();
                }
                int i5 = i4 - 1;
                this.i = i5;
                this.j = i5;
                return ((hg1) k0Var).h[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.h) {
            case 0:
                i = this.i;
                break;
            default:
                i = this.i;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i;
        int i2;
        int i3 = this.h;
        k0 k0Var = this.l;
        switch (i3) {
            case 0:
                gg1 gg1Var = (gg1) k0Var;
                c();
                int i4 = this.j;
                if (i4 == -1) {
                    w82.r("Call next() or previous() before removing element from the iterator.");
                    break;
                } else {
                    gg1Var.h(i4);
                    this.i = this.j;
                    this.j = -1;
                    i = ((AbstractList) gg1Var).modCount;
                    this.k = i;
                    break;
                }
            default:
                hg1 hg1Var = (hg1) k0Var;
                d();
                int i5 = this.j;
                if (i5 == -1) {
                    w82.r("Call next() or previous() before removing element from the iterator.");
                    break;
                } else {
                    hg1Var.h(i5);
                    this.i = this.j;
                    this.j = -1;
                    i2 = ((AbstractList) hg1Var).modCount;
                    this.k = i2;
                    break;
                }
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.h;
        k0 k0Var = this.l;
        switch (i) {
            case 0:
                c();
                int i2 = this.j;
                if (i2 == -1) {
                    w82.r("Call next() or previous() before replacing element from the iterator.");
                    break;
                } else {
                    ((gg1) k0Var).set(i2, obj);
                    break;
                }
            default:
                d();
                int i3 = this.j;
                if (i3 == -1) {
                    w82.r("Call next() or previous() before replacing element from the iterator.");
                    break;
                } else {
                    ((hg1) k0Var).set(i3, obj);
                    break;
                }
        }
    }
}
