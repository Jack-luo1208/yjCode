package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gg1 extends k0 implements RandomAccess, Serializable {
    public Object[] h;
    public final int i;
    public int j;
    public final gg1 k;
    public final hg1 l;

    public gg1(Object[] objArr, int i, int i2, gg1 gg1Var, hg1 hg1Var) {
        int i3;
        objArr.getClass();
        hg1Var.getClass();
        this.h = objArr;
        this.i = i;
        this.j = i2;
        this.k = gg1Var;
        this.l = hg1Var;
        i3 = ((AbstractList) hg1Var).modCount;
        ((AbstractList) this).modCount = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        o();
        n();
        int i2 = this.j;
        if (i < 0 || i > i2) {
            ya.q(st2.e(i, i2, "index: ", ", size: "));
        } else {
            m(this.i + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        o();
        n();
        m(this.i + this.j, obj);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        o();
        n();
        int i2 = this.j;
        if (i < 0 || i > i2) {
            ya.q(st2.e(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        l(this.i + i, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        o();
        n();
        int size = collection.size();
        l(this.i + this.j, collection, size);
        return size > 0;
    }

    @Override // defpackage.k0
    public final int c() {
        n();
        return this.j;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        o();
        n();
        q(this.i, this.j);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        n();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.h;
            int i = this.j;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (a21.h(objArr[this.i + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        n();
        int i2 = this.j;
        if (i >= 0 && i < i2) {
            return this.h[this.i + i];
        }
        ya.q(st2.e(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // defpackage.k0
    public final Object h(int i) {
        o();
        n();
        int i2 = this.j;
        if (i >= 0 && i < i2) {
            return p(this.i + i);
        }
        ya.q(st2.e(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        n();
        Object[] objArr = this.h;
        int i = this.j;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[this.i + i3];
            i2 = (i2 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        n();
        for (int i = 0; i < this.j; i++) {
            if (a21.h(this.h[this.i + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        n();
        return this.j == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void l(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        hg1 hg1Var = this.l;
        gg1 gg1Var = this.k;
        if (gg1Var != null) {
            gg1Var.l(i, collection, i2);
        } else {
            hg1 hg1Var2 = hg1.k;
            hg1Var.l(i, collection, i2);
        }
        this.h = hg1Var.h;
        this.j += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        n();
        for (int i = this.j - 1; i >= 0; i--) {
            if (a21.h(this.h[this.i + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        n();
        int i2 = this.j;
        if (i >= 0 && i <= i2) {
            return new fg1(this, i);
        }
        ya.q(st2.e(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void m(int i, Object obj) {
        ((AbstractList) this).modCount++;
        hg1 hg1Var = this.l;
        gg1 gg1Var = this.k;
        if (gg1Var != null) {
            gg1Var.m(i, obj);
        } else {
            hg1 hg1Var2 = hg1.k;
            hg1Var.m(i, obj);
        }
        this.h = hg1Var.h;
        this.j++;
    }

    public final void n() {
        int i;
        i = ((AbstractList) this.l).modCount;
        if (i != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void o() {
        if (this.l.j) {
            throw new UnsupportedOperationException();
        }
    }

    public final Object p(int i) {
        Object p;
        ((AbstractList) this).modCount++;
        gg1 gg1Var = this.k;
        if (gg1Var != null) {
            p = gg1Var.p(i);
        } else {
            hg1 hg1Var = hg1.k;
            p = this.l.p(i);
        }
        this.j--;
        return p;
    }

    public final void q(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        gg1 gg1Var = this.k;
        if (gg1Var != null) {
            gg1Var.q(i, i2);
        } else {
            hg1 hg1Var = hg1.k;
            this.l.q(i, i2);
        }
        this.j -= i2;
    }

    public final int r(int i, int i2, Collection collection, boolean z) {
        int r;
        gg1 gg1Var = this.k;
        if (gg1Var != null) {
            r = gg1Var.r(i, i2, collection, z);
        } else {
            hg1 hg1Var = hg1.k;
            r = this.l.r(i, i2, collection, z);
        }
        if (r > 0) {
            ((AbstractList) this).modCount++;
        }
        this.j -= r;
        return r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        o();
        n();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            h(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        o();
        n();
        return r(this.i, this.j, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        o();
        n();
        return r(this.i, this.j, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        o();
        n();
        int i2 = this.j;
        if (i < 0 || i >= i2) {
            ya.q(st2.e(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.h;
        int i3 = this.i;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        wa2.f(i, i2, this.j);
        return new gg1(this.h, this.i + i, i2 - i, this, this.l);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        n();
        Object[] objArr = this.h;
        int i = this.j;
        int i2 = this.i;
        return mc.j0(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        n();
        int length = objArr.length;
        int i = this.j;
        Object[] objArr2 = this.h;
        int i2 = this.i;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            copyOfRange.getClass();
            return copyOfRange;
        }
        mc.f0(objArr2, objArr, 0, i2, i + i2);
        int i3 = this.j;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        n();
        return a21.e(this.h, this.i, this.j, this);
    }
}
