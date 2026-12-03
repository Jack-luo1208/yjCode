package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ti1 implements Cloneable {
    public /* synthetic */ boolean h;
    public /* synthetic */ long[] i;
    public /* synthetic */ Object[] j;
    public /* synthetic */ int k;

    public ti1() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.i = new long[i4];
        this.j = new Object[i4];
    }

    public final void a() {
        int i = this.k;
        Object[] objArr = this.j;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.k = 0;
        this.h = false;
    }

    public final Object b(long j) {
        Object obj;
        int e = wu1.e(this.i, this.k, j);
        if (e < 0 || (obj = this.j[e]) == wa2.d) {
            return null;
        }
        return obj;
    }

    public final long c(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.k)) {
            ya.i(jv1.d(i, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.h) {
            long[] jArr = this.i;
            Object[] objArr = this.j;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != wa2.d) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.h = false;
            this.k = i3;
        }
        return this.i[i];
    }

    public final Object clone() {
        Object clone = super.clone();
        clone.getClass();
        ti1 ti1Var = (ti1) clone;
        ti1Var.i = (long[]) this.i.clone();
        ti1Var.j = (Object[]) this.j.clone();
        return ti1Var;
    }

    public final void d(long j, Object obj) {
        Object obj2 = wa2.d;
        int e = wu1.e(this.i, this.k, j);
        if (e >= 0) {
            this.j[e] = obj;
            return;
        }
        int i = ~e;
        int i2 = this.k;
        if (i < i2) {
            Object[] objArr = this.j;
            if (objArr[i] == obj2) {
                this.i[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.h) {
            long[] jArr = this.i;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.j;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.h = false;
                this.k = i3;
                i = ~wu1.e(this.i, i3, j);
            }
        }
        int i5 = this.k;
        if (i5 >= this.i.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            this.i = Arrays.copyOf(this.i, i9);
            this.j = Arrays.copyOf(this.j, i9);
        }
        int i10 = this.k - i;
        if (i10 != 0) {
            long[] jArr2 = this.i;
            int i11 = i + 1;
            jArr2.getClass();
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.j;
            mc.f0(objArr3, objArr3, i11, i, this.k);
        }
        this.i[i] = j;
        this.j[i] = obj;
        this.k++;
    }

    public final int e() {
        if (this.h) {
            int i = this.k;
            long[] jArr = this.i;
            Object[] objArr = this.j;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != wa2.d) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.h = false;
            this.k = i2;
        }
        return this.k;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.k)) {
            ya.i(jv1.d(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.h) {
            long[] jArr = this.i;
            Object[] objArr = this.j;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != wa2.d) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.h = false;
            this.k = i3;
        }
        return this.j[i];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.k * 28);
        sb.append('{');
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object f = f(i2);
            if (f != sb) {
                sb.append(f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
