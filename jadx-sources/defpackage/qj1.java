package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qj1 implements Map, Serializable, n81 {
    public static final qj1 u;
    public Object[] h;
    public Object[] i;
    public int[] j;
    public int[] k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public rj1 q;
    public sj1 r;
    public rj1 s;
    public boolean t;

    static {
        qj1 qj1Var = new qj1(0);
        qj1Var.t = true;
        u = qj1Var;
    }

    public qj1() {
        this(8);
    }

    public qj1(int i) {
        if (i < 0) {
            ya.i("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int highestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.h = objArr;
        this.i = null;
        this.j = iArr;
        this.k = new int[highestOneBit];
        this.l = 2;
        this.m = 0;
        this.n = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }

    public final int c(Object obj) {
        f();
        while (true) {
            int m = m(obj);
            int i = this.l * 2;
            int length = this.k.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.k;
                int i3 = iArr[m];
                if (i3 <= 0) {
                    int i4 = this.m;
                    Object[] objArr = this.h;
                    if (i4 < objArr.length) {
                        int i5 = i4 + 1;
                        this.m = i5;
                        objArr[i4] = obj;
                        this.j[i4] = m;
                        iArr[m] = i5;
                        this.p++;
                        this.o++;
                        if (i2 > this.l) {
                            this.l = i2;
                        }
                        return i4;
                    }
                    j(1);
                } else {
                    if (a21.h(this.h[i3 - 1], obj)) {
                        return -i3;
                    }
                    i2++;
                    if (i2 > i) {
                        n(this.k.length * 2);
                        break;
                    }
                    m = m == 0 ? this.k.length - 1 : m - 1;
                }
            }
        }
    }

    @Override // java.util.Map
    public final void clear() {
        f();
        int i = this.m - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.j;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.k[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        a21.V(this.h, 0, this.m);
        Object[] objArr = this.i;
        if (objArr != null) {
            a21.V(objArr, 0, this.m);
        }
        this.p = 0;
        this.m = 0;
        this.o++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return k(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return l(obj) >= 0;
    }

    public final qj1 d() {
        f();
        this.t = true;
        if (this.p > 0) {
            return this;
        }
        qj1 qj1Var = u;
        qj1Var.getClass();
        return qj1Var;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        rj1 rj1Var = this.s;
        if (rj1Var != null) {
            return rj1Var;
        }
        rj1 rj1Var2 = new rj1(this, 0);
        this.s = rj1Var2;
        return rj1Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.p == map.size() && h(map.entrySet());
    }

    public final void f() {
        if (this.t) {
            throw new UnsupportedOperationException();
        }
    }

    public final void g(boolean z) {
        int i;
        Object[] objArr = this.i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.m;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.j;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.h;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.k[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        a21.V(this.h, i3, i);
        if (objArr != null) {
            a21.V(objArr, i3, this.m);
        }
        this.m = i3;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int k = k(obj);
        if (k < 0) {
            return null;
        }
        Object[] objArr = this.i;
        objArr.getClass();
        return objArr[k];
    }

    public final boolean h(Collection collection) {
        boolean h;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int k = k(entry.getKey());
                    if (k < 0) {
                        h = false;
                    } else {
                        Object[] objArr = this.i;
                        objArr.getClass();
                        h = a21.h(objArr[k], entry.getValue());
                    }
                    if (!h) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final int hashCode() {
        nj1 nj1Var = new nj1(this, 0);
        int i = 0;
        while (nj1Var.hasNext()) {
            int i2 = nj1Var.h;
            qj1 qj1Var = (qj1) nj1Var.k;
            if (i2 >= qj1Var.m) {
                throw new NoSuchElementException();
            }
            nj1Var.h = i2 + 1;
            nj1Var.i = i2;
            Object obj = qj1Var.h[i2];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = qj1Var.i;
            objArr.getClass();
            Object obj2 = objArr[nj1Var.i];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            nj1Var.h();
            i += hashCode ^ hashCode2;
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.p == 0;
    }

    public final void j(int i) {
        Object[] objArr = this.h;
        int length = objArr.length;
        int i2 = this.m;
        int i3 = length - i2;
        int i4 = i2 - this.p;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            g(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.h = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.i;
            this.i = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.j = Arrays.copyOf(this.j, i6);
            int highestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (highestOneBit > this.k.length) {
                n(highestOneBit);
            }
        }
    }

    public final int k(Object obj) {
        int m = m(obj);
        int i = this.l;
        while (true) {
            int i2 = this.k[m];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (a21.h(this.h[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            m = m == 0 ? this.k.length - 1 : m - 1;
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        rj1 rj1Var = this.q;
        if (rj1Var != null) {
            return rj1Var;
        }
        rj1 rj1Var2 = new rj1(this, 1);
        this.q = rj1Var2;
        return rj1Var2;
    }

    public final int l(Object obj) {
        int i = this.m;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.j[i] >= 0) {
                Object[] objArr = this.i;
                objArr.getClass();
                if (a21.h(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    public final int m(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.j[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(int r6) {
        /*
            r5 = this;
            int r0 = r5.o
            int r0 = r0 + 1
            r5.o = r0
            int r0 = r5.m
            int r1 = r5.p
            r2 = 0
            if (r0 <= r1) goto L10
            r5.g(r2)
        L10:
            int[] r0 = new int[r6]
            r5.k = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.n = r6
        L1c:
            int r6 = r5.m
            if (r2 >= r6) goto L4d
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.h
            r0 = r0[r2]
            int r0 = r5.m(r0)
            int r1 = r5.l
        L2c:
            int[] r3 = r5.k
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.j
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.String r5 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            defpackage.w82.r(r5)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj1.n(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0022->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.h
            r0.getClass()
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.i
            if (r0 == 0) goto Le
            r0[r12] = r1
        Le:
            int[] r0 = r11.j
            r0 = r0[r12]
            int r1 = r11.l
            int r1 = r1 * 2
            int[] r2 = r11.k
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L1e
            r1 = r2
        L1e:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L22:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L2c
            int[] r0 = r11.k
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L2d
        L2c:
            r0 = r5
        L2d:
            int r4 = r4 + 1
            int r5 = r11.l
            int[] r6 = r11.k
            r7 = -1
            if (r4 <= r5) goto L39
            r6[r1] = r2
            goto L68
        L39:
            r5 = r6[r0]
            if (r5 != 0) goto L40
            r6[r1] = r2
            goto L68
        L40:
            if (r5 >= 0) goto L47
            r6[r1] = r7
        L44:
            r1 = r0
            r4 = r2
            goto L61
        L47:
            java.lang.Object[] r6 = r11.h
            int r8 = r5 + (-1)
            r6 = r6[r8]
            int r6 = r11.m(r6)
            int r6 = r6 - r0
            int[] r9 = r11.k
            int r10 = r9.length
            int r10 = r10 + (-1)
            r6 = r6 & r10
            if (r6 < r4) goto L61
            r9[r1] = r5
            int[] r4 = r11.j
            r4[r8] = r1
            goto L44
        L61:
            int r3 = r3 + r7
            if (r3 >= 0) goto L22
            int[] r0 = r11.k
            r0[r1] = r7
        L68:
            int[] r0 = r11.j
            r0[r12] = r7
            int r12 = r11.p
            int r12 = r12 + r7
            r11.p = r12
            int r12 = r11.o
            int r12 = r12 + 1
            r11.o = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj1.o(int):void");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        f();
        int c = c(obj);
        Object[] objArr = this.i;
        if (objArr == null) {
            int length = this.h.length;
            if (length < 0) {
                ya.i("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.i = objArr;
        }
        if (c >= 0) {
            objArr[c] = obj2;
            return null;
        }
        int i = (-c) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        f();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        j(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int c = c(entry.getKey());
            Object[] objArr = this.i;
            if (objArr == null) {
                int length = this.h.length;
                if (length < 0) {
                    ya.i("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.i = objArr;
                }
            }
            if (c >= 0) {
                objArr[c] = entry.getValue();
            } else {
                int i = (-c) - 1;
                if (!a21.h(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        f();
        int k = k(obj);
        if (k < 0) {
            return null;
        }
        Object[] objArr = this.i;
        objArr.getClass();
        Object obj2 = objArr[k];
        o(k);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.p;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.p * 3) + 2);
        sb.append("{");
        int i = 0;
        nj1 nj1Var = new nj1(this, 0);
        while (nj1Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = nj1Var.h;
            qj1 qj1Var = (qj1) nj1Var.k;
            if (i2 >= qj1Var.m) {
                throw new NoSuchElementException();
            }
            nj1Var.h = i2 + 1;
            nj1Var.i = i2;
            Object obj = qj1Var.h[i2];
            if (obj == qj1Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = qj1Var.i;
            objArr.getClass();
            Object obj2 = objArr[nj1Var.i];
            if (obj2 == qj1Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            nj1Var.h();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        sj1 sj1Var = this.r;
        if (sj1Var != null) {
            return sj1Var;
        }
        sj1 sj1Var2 = new sj1(this);
        this.r = sj1Var2;
        return sj1Var2;
    }
}
