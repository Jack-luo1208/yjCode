package defpackage;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class cs2 {
    public int[] h;
    public Object[] i;
    public int j;

    public cs2(int i) {
        this.h = i == 0 ? wu1.a : new int[i];
        this.i = i == 0 ? wu1.b : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.j * 2;
        Object[] objArr = this.i;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i) {
        int i2 = this.j;
        int[] iArr = this.h;
        if (iArr.length < i) {
            this.h = Arrays.copyOf(iArr, i);
            this.i = Arrays.copyOf(this.i, i * 2);
        }
        if (this.j != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i, Object obj) {
        int i2 = this.j;
        if (i2 == 0) {
            return -1;
        }
        int d = wu1.d(i2, i, this.h);
        if (d < 0 || a21.h(obj, this.i[d << 1])) {
            return d;
        }
        int i3 = d + 1;
        while (i3 < i2 && this.h[i3] == i) {
            if (a21.h(obj, this.i[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = d - 1; i4 >= 0 && this.h[i4] == i; i4--) {
            if (a21.h(obj, this.i[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final void clear() {
        if (this.j > 0) {
            this.h = wu1.a;
            this.i = wu1.b;
            this.j = 0;
        }
        if (this.j > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    public final int e() {
        int i = this.j;
        if (i == 0) {
            return -1;
        }
        int d = wu1.d(i, 0, this.h);
        if (d < 0 || this.i[d << 1] == null) {
            return d;
        }
        int i2 = d + 1;
        while (i2 < i && this.h[i2] == 0) {
            if (this.i[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = d - 1; i3 >= 0 && this.h[i3] == 0; i3--) {
            if (this.i[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof cs2) {
                int i = this.j;
                if (i != ((cs2) obj).j) {
                    return false;
                }
                cs2 cs2Var = (cs2) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object f = f(i2);
                    Object i3 = i(i2);
                    Object obj2 = cs2Var.get(f);
                    if (i3 == null) {
                        if (obj2 != null || !cs2Var.containsKey(f)) {
                            return false;
                        }
                    } else if (!i3.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.j != ((Map) obj).size()) {
                return false;
            }
            int i4 = this.j;
            for (int i5 = 0; i5 < i4; i5++) {
                Object f2 = f(i5);
                Object i6 = i(i5);
                Object obj3 = ((Map) obj).get(f2);
                if (i6 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(f2)) {
                        return false;
                    }
                } else if (!i6.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        boolean z = false;
        if (i >= 0 && i < this.j) {
            z = true;
        }
        if (z) {
            return this.i[i << 1];
        }
        ya.i(jv1.d(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final Object g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.j)) {
            ya.i(jv1.d(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.i;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.h;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                mc.d0(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.i;
                mc.f0(objArr2, objArr2, i3, i5 << 1, i2 << 1);
            }
            Object[] objArr3 = this.i;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.h = Arrays.copyOf(iArr, i7);
            this.i = Arrays.copyOf(this.i, i7 << 1);
            if (i2 != this.j) {
                throw new ConcurrentModificationException();
            }
            if (i > 0) {
                mc.d0(0, 0, i, iArr, this.h);
                mc.f0(objArr, this.i, 0, 0, i3);
            }
            if (i < i4) {
                int i8 = i + 1;
                mc.d0(i, i8, i2, iArr, this.h);
                mc.f0(objArr, this.i, i3, i8 << 1, i2 << 1);
            }
        }
        if (i2 != this.j) {
            throw new ConcurrentModificationException();
        }
        this.j = i4;
        return obj;
    }

    public Object get(Object obj) {
        int d = d(obj);
        if (d >= 0) {
            return this.i[(d << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d = d(obj);
        return d >= 0 ? this.i[(d << 1) + 1] : obj2;
    }

    public final Object h(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.j) {
            z = true;
        }
        if (!z) {
            ya.i(jv1.d(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.i;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.h;
        Object[] objArr = this.i;
        int i = this.j;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public final Object i(int i) {
        boolean z = false;
        if (i >= 0 && i < this.j) {
            z = true;
        }
        if (z) {
            return this.i[(i << 1) + 1];
        }
        ya.i(jv1.d(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final boolean isEmpty() {
        return this.j <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.j;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int c = obj != null ? c(hashCode, obj) : e();
        if (c >= 0) {
            int i2 = (c << 1) + 1;
            Object[] objArr = this.i;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~c;
        int[] iArr = this.h;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.h = Arrays.copyOf(iArr, i4);
            this.i = Arrays.copyOf(this.i, i4 << 1);
            if (i != this.j) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.h;
            int i5 = i3 + 1;
            mc.d0(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.i;
            mc.f0(objArr2, objArr2, i5 << 1, i3 << 1, this.j << 1);
        }
        int i6 = this.j;
        if (i == i6) {
            int[] iArr3 = this.h;
            if (i3 < iArr3.length) {
                iArr3[i3] = hashCode;
                Object[] objArr3 = this.i;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.j = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int d = d(obj);
        if (d >= 0) {
            return g(d);
        }
        return null;
    }

    public final boolean remove(Object obj, Object obj2) {
        int d = d(obj);
        if (d < 0 || !a21.h(obj2, i(d))) {
            return false;
        }
        g(d);
        return true;
    }

    public final Object replace(Object obj, Object obj2) {
        int d = d(obj);
        if (d >= 0) {
            return h(d, obj2);
        }
        return null;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d = d(obj);
        if (d < 0 || !a21.h(obj2, i(d))) {
            return false;
        }
        h(d, obj3);
        return true;
    }

    public final int size() {
        return this.j;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.j * 28);
        sb.append('{');
        int i = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object f = f(i2);
            if (f != sb) {
                sb.append(f);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object i3 = i(i2);
            if (i3 != sb) {
                sb.append(i3);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
