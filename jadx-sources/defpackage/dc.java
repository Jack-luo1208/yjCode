package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dc implements Collection {
    public final /* synthetic */ fc h;

    public dc(fc fcVar) {
        this.h = fcVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.h.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.h.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.h.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new ac(this.h, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        fc fcVar = this.h;
        int a = fcVar.a(obj);
        if (a < 0) {
            return false;
        }
        fcVar.g(a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        fc fcVar = this.h;
        int i = fcVar.j;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(fcVar.i(i2))) {
                fcVar.g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        fc fcVar = this.h;
        int i = fcVar.j;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(fcVar.i(i2))) {
                fcVar.g(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.h.j;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        fc fcVar = this.h;
        int i = fcVar.j;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = fcVar.i(i2);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        fc fcVar = this.h;
        int i = fcVar.j;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = fcVar.i(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
