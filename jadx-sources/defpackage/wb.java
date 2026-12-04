package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wb extends k0 {
    public static final Object[] k = new Object[0];
    public int h;
    public Object[] i = k;
    public int j;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int i3 = this.j;
        if (i < 0 || i > i3) {
            ya.q(st2.e(i, i3, "index: ", ", size: "));
            return;
        }
        if (i == i3) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        q();
        l(this.j + 1);
        int p = p(this.h + i);
        int i4 = this.j;
        if (i < ((i4 + 1) >> 1)) {
            if (p == 0) {
                Object[] objArr = this.i;
                objArr.getClass();
                i2 = objArr.length - 1;
            } else {
                i2 = p - 1;
            }
            int i5 = this.h;
            if (i5 == 0) {
                Object[] objArr2 = this.i;
                objArr2.getClass();
                i5 = objArr2.length;
            }
            int i6 = i5 - 1;
            int i7 = this.h;
            Object[] objArr3 = this.i;
            if (i2 >= i7) {
                objArr3[i6] = objArr3[i7];
                mc.f0(objArr3, objArr3, i7, i7 + 1, i2 + 1);
            } else {
                mc.f0(objArr3, objArr3, i7 - 1, i7, objArr3.length);
                Object[] objArr4 = this.i;
                objArr4[objArr4.length - 1] = objArr4[0];
                mc.f0(objArr4, objArr4, 0, 1, i2 + 1);
            }
            this.i[i2] = obj;
            this.h = i6;
        } else {
            int p2 = p(i4 + this.h);
            Object[] objArr5 = this.i;
            if (p < p2) {
                mc.f0(objArr5, objArr5, p + 1, p, p2);
            } else {
                mc.f0(objArr5, objArr5, 1, 0, p2);
                Object[] objArr6 = this.i;
                objArr6[0] = objArr6[objArr6.length - 1];
                mc.f0(objArr6, objArr6, p + 1, p, objArr6.length - 1);
            }
            this.i[p] = obj;
        }
        this.j++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.j;
        if (i < 0 || i > i2) {
            ya.q(st2.e(i, i2, "index: ", ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.j) {
            return addAll(collection);
        }
        q();
        l(collection.size() + this.j);
        int p = p(this.j + this.h);
        int p2 = p(this.h + i);
        int size = collection.size();
        if (i >= ((this.j + 1) >> 1)) {
            int i3 = p2 + size;
            Object[] objArr = this.i;
            if (p2 < p) {
                int i4 = size + p;
                if (i4 <= objArr.length) {
                    mc.f0(objArr, objArr, i3, p2, p);
                } else if (i3 >= objArr.length) {
                    mc.f0(objArr, objArr, i3 - objArr.length, p2, p);
                } else {
                    int length = p - (i4 - objArr.length);
                    mc.f0(objArr, objArr, 0, length, p);
                    Object[] objArr2 = this.i;
                    mc.f0(objArr2, objArr2, i3, p2, length);
                }
            } else {
                mc.f0(objArr, objArr, size, 0, p);
                Object[] objArr3 = this.i;
                if (i3 >= objArr3.length) {
                    mc.f0(objArr3, objArr3, i3 - objArr3.length, p2, objArr3.length);
                } else {
                    mc.f0(objArr3, objArr3, 0, objArr3.length - size, objArr3.length);
                    Object[] objArr4 = this.i;
                    mc.f0(objArr4, objArr4, i3, p2, objArr4.length - size);
                }
            }
            k(p2, collection);
            return true;
        }
        int i5 = this.h;
        int i6 = i5 - size;
        Object[] objArr5 = this.i;
        if (p2 < i5) {
            mc.f0(objArr5, objArr5, i6, i5, objArr5.length);
            Object[] objArr6 = this.i;
            if (size >= p2) {
                mc.f0(objArr6, objArr6, objArr6.length - size, 0, p2);
            } else {
                mc.f0(objArr6, objArr6, objArr6.length - size, 0, size);
                Object[] objArr7 = this.i;
                mc.f0(objArr7, objArr7, 0, size, p2);
            }
        } else if (i6 >= 0) {
            mc.f0(objArr5, objArr5, i6, i5, p2);
        } else {
            i6 += objArr5.length;
            int i7 = p2 - i5;
            int length2 = objArr5.length - i6;
            if (length2 >= i7) {
                mc.f0(objArr5, objArr5, i6, i5, p2);
            } else {
                mc.f0(objArr5, objArr5, i6, i5, i5 + length2);
                Object[] objArr8 = this.i;
                mc.f0(objArr8, objArr8, 0, this.h + length2, p2);
            }
        }
        this.h = i6;
        k(n(p2 - size), collection);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        q();
        l(collection.size() + c());
        k(p(c() + this.h), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        q();
        l(this.j + 1);
        int i = this.h;
        if (i == 0) {
            Object[] objArr = this.i;
            objArr.getClass();
            i = objArr.length;
        }
        int i2 = i - 1;
        this.h = i2;
        this.i[i2] = obj;
        this.j++;
    }

    public final void addLast(Object obj) {
        q();
        l(c() + 1);
        this.i[p(c() + this.h)] = obj;
        this.j = c() + 1;
    }

    @Override // defpackage.k0
    public final int c() {
        return this.j;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            q();
            o(this.h, p(c() + this.h));
        }
        this.h = 0;
        this.j = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int c = c();
        if (i >= 0 && i < c) {
            return this.i[p(this.h + i)];
        }
        ya.q(st2.e(i, c, "index: ", ", size: "));
        return null;
    }

    @Override // defpackage.k0
    public final Object h(int i) {
        int i2 = this.j;
        if (i < 0 || i >= i2) {
            ya.q(st2.e(i, i2, "index: ", ", size: "));
            return null;
        }
        if (i == c() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        q();
        int p = p(this.h + i);
        Object[] objArr = this.i;
        Object obj = objArr[p];
        int i3 = this.j >> 1;
        int i4 = this.h;
        if (i < i3) {
            if (p >= i4) {
                mc.f0(objArr, objArr, i4 + 1, i4, p);
            } else {
                mc.f0(objArr, objArr, 1, 0, p);
                Object[] objArr2 = this.i;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.h;
                mc.f0(objArr2, objArr2, i5 + 1, i5, objArr2.length - 1);
            }
            Object[] objArr3 = this.i;
            int i6 = this.h;
            objArr3[i6] = null;
            this.h = m(i6);
        } else {
            int p2 = p((c() - 1) + i4);
            Object[] objArr4 = this.i;
            if (p <= p2) {
                mc.f0(objArr4, objArr4, p, p + 1, p2 + 1);
            } else {
                mc.f0(objArr4, objArr4, p, p + 1, objArr4.length);
                Object[] objArr5 = this.i;
                objArr5[objArr5.length - 1] = objArr5[0];
                mc.f0(objArr5, objArr5, 0, 1, p2 + 1);
            }
            this.i[p2] = null;
        }
        this.j--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int p = p(c() + this.h);
        int i2 = this.h;
        if (i2 < p) {
            while (i2 < p) {
                if (a21.h(obj, this.i[i2])) {
                    i = this.h;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (i2 < p) {
            return -1;
        }
        int length = this.i.length;
        while (true) {
            if (i2 >= length) {
                for (int i3 = 0; i3 < p; i3++) {
                    if (a21.h(obj, this.i[i3])) {
                        i2 = i3 + this.i.length;
                        i = this.h;
                    }
                }
                return -1;
            }
            if (a21.h(obj, this.i[i2])) {
                i = this.h;
                break;
            }
            i2++;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return c() == 0;
    }

    public final void k(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.i.length;
        while (i < length && it.hasNext()) {
            this.i[i] = it.next();
            i++;
        }
        int i2 = this.h;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.i[i3] = it.next();
        }
        this.j = collection.size() + this.j;
    }

    public final void l(int i) {
        if (i < 0) {
            w82.r("Deque is too big.");
            return;
        }
        Object[] objArr = this.i;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == k) {
            if (i < 10) {
                i = 10;
            }
            this.i = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        mc.f0(objArr, objArr2, 0, this.h, objArr.length);
        Object[] objArr3 = this.i;
        int length2 = objArr3.length;
        int i3 = this.h;
        mc.f0(objArr3, objArr2, length2 - i3, 0, i3);
        this.h = 0;
        this.i = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int p = p(this.j + this.h);
        int i2 = this.h;
        if (i2 < p) {
            length = p - 1;
            if (i2 <= length) {
                while (!a21.h(obj, this.i[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.h;
                return length - i;
            }
            return -1;
        }
        if (i2 > p) {
            while (true) {
                p--;
                Object[] objArr = this.i;
                if (-1 >= p) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.h;
                    if (i3 <= length) {
                        while (!a21.h(obj, this.i[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.h;
                    }
                } else if (a21.h(obj, objArr[p])) {
                    length = p + this.i.length;
                    i = this.h;
                    break;
                }
            }
        }
        return -1;
    }

    public final int m(int i) {
        this.i.getClass();
        if (i == r0.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final int n(int i) {
        return i < 0 ? i + this.i.length : i;
    }

    public final void o(int i, int i2) {
        Object[] objArr = this.i;
        if (i < i2) {
            mc.k0(objArr, i, i2);
        } else {
            Arrays.fill(objArr, i, objArr.length, (Object) null);
            mc.k0(this.i, 0, i2);
        }
    }

    public final int p(int i) {
        Object[] objArr = this.i;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void q() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        h(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int p;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.i.length != 0) {
            int p2 = p(this.j + this.h);
            int i = this.h;
            if (i < p2) {
                p = i;
                while (true) {
                    objArr = this.i;
                    if (i >= p2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.i[p] = obj;
                        p++;
                    }
                    i++;
                }
                mc.k0(objArr, p, p2);
            } else {
                int length = this.i.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.i;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.i[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                p = p(i2);
                for (int i3 = 0; i3 < p2; i3++) {
                    Object[] objArr3 = this.i;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.i[p] = obj3;
                        p = m(p);
                    }
                }
                z = z2;
            }
            if (z) {
                q();
                this.j = n(p - this.h);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        q();
        Object[] objArr = this.i;
        int i = this.h;
        Object obj = objArr[i];
        objArr[i] = null;
        this.h = m(i);
        this.j = c() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        q();
        int p = p((size() - 1) + this.h);
        Object[] objArr = this.i;
        Object obj = objArr[p];
        objArr[p] = null;
        this.j = c() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        wa2.f(i, i2, this.j);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.j) {
            clear();
            return;
        }
        if (i3 == 1) {
            h(i);
            return;
        }
        q();
        int i4 = this.j - i2;
        int i5 = this.h;
        if (i < i4) {
            int p = p((i - 1) + i5);
            int p2 = p(this.h + (i2 - 1));
            while (i > 0) {
                int i6 = p + 1;
                int min = Math.min(i, Math.min(i6, p2 + 1));
                Object[] objArr = this.i;
                int i7 = p2 - min;
                int i8 = p - min;
                mc.f0(objArr, objArr, i7 + 1, i8 + 1, i6);
                p = n(i8);
                p2 = n(i7);
                i -= min;
            }
            int p3 = p(this.h + i3);
            o(this.h, p3);
            this.h = p3;
        } else {
            int p4 = p(i5 + i2);
            int p5 = p(this.h + i);
            int i9 = this.j;
            while (true) {
                i9 -= i2;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.i;
                i2 = Math.min(i9, Math.min(objArr2.length - p4, objArr2.length - p5));
                Object[] objArr3 = this.i;
                int i10 = p4 + i2;
                mc.f0(objArr3, objArr3, p5, p4, i10);
                p4 = p(i10);
                p5 = p(p5 + i2);
            }
            int p6 = p(this.j + this.h);
            o(n(p6 - i3), p6);
        }
        this.j -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int p;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.i.length != 0) {
            int p2 = p(this.j + this.h);
            int i = this.h;
            if (i < p2) {
                p = i;
                while (true) {
                    objArr = this.i;
                    if (i >= p2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.i[p] = obj;
                        p++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                mc.k0(objArr, p, p2);
            } else {
                int length = this.i.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.i;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.i[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                p = p(i2);
                for (int i3 = 0; i3 < p2; i3++) {
                    Object[] objArr3 = this.i;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.i[p] = obj3;
                        p = m(p);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                q();
                this.j = n(p - this.h);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int c = c();
        if (i < 0 || i >= c) {
            ya.q(st2.e(i, c, "index: ", ", size: "));
            return null;
        }
        int p = p(this.h + i);
        Object[] objArr = this.i;
        Object obj2 = objArr[p];
        objArr[p] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[c()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.j;
        if (length < i) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            newInstance.getClass();
            objArr = (Object[]) newInstance;
        }
        int p = p(this.j + this.h);
        int i2 = this.h;
        if (i2 < p) {
            mc.i0(this.i, objArr, i2, p, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.i;
            mc.f0(objArr2, objArr, 0, this.h, objArr2.length);
            Object[] objArr3 = this.i;
            mc.f0(objArr3, objArr, objArr3.length - this.h, 0, p);
        }
        int i3 = this.j;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }
}
