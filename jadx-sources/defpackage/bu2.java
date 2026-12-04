package defpackage;

import android.content.res.ColorStateList;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bu2 implements Cloneable {
    public /* synthetic */ boolean h;
    public /* synthetic */ int[] i;
    public /* synthetic */ Object[] j;
    public /* synthetic */ int k;

    public bu2(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.i = new int[i5];
        this.j = new Object[i5];
    }

    public final void a(int i, ColorStateList colorStateList) {
        int i2 = this.k;
        if (i2 != 0 && i <= this.i[i2 - 1]) {
            d(i, colorStateList);
            return;
        }
        if (this.h && i2 >= this.i.length) {
            zk2.a(this);
        }
        int i3 = this.k;
        if (i3 >= this.i.length) {
            int i4 = (i3 + 1) * 4;
            int i5 = 4;
            while (true) {
                if (i5 >= 32) {
                    break;
                }
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
                i5++;
            }
            int i7 = i4 / 4;
            this.i = Arrays.copyOf(this.i, i7);
            this.j = Arrays.copyOf(this.j, i7);
        }
        this.i[i3] = i;
        this.j[i3] = colorStateList;
        this.k = i3 + 1;
    }

    public final boolean b(int i) {
        if (this.h) {
            zk2.a(this);
        }
        return wu1.d(this.k, i, this.i) >= 0;
    }

    public final Object c(int i) {
        Object obj;
        int d = wu1.d(this.k, i, this.i);
        if (d < 0 || (obj = this.j[d]) == zk2.g) {
            return null;
        }
        return obj;
    }

    public final Object clone() {
        Object clone = super.clone();
        clone.getClass();
        bu2 bu2Var = (bu2) clone;
        bu2Var.i = (int[]) this.i.clone();
        bu2Var.j = (Object[]) this.j.clone();
        return bu2Var;
    }

    public final void d(int i, Object obj) {
        int d = wu1.d(this.k, i, this.i);
        if (d >= 0) {
            this.j[d] = obj;
            return;
        }
        int i2 = ~d;
        int i3 = this.k;
        if (i2 < i3) {
            Object[] objArr = this.j;
            if (objArr[i2] == zk2.g) {
                this.i[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.h && i3 >= this.i.length) {
            zk2.a(this);
            i2 = ~wu1.d(this.k, i, this.i);
        }
        int i4 = this.k;
        if (i4 >= this.i.length) {
            int i5 = (i4 + 1) * 4;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 4;
            this.i = Arrays.copyOf(this.i, i8);
            this.j = Arrays.copyOf(this.j, i8);
        }
        int i9 = this.k;
        if (i9 - i2 != 0) {
            int[] iArr = this.i;
            int i10 = i2 + 1;
            mc.d0(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.j;
            mc.f0(objArr2, objArr2, i10, i2, this.k);
        }
        this.i[i2] = i;
        this.j[i2] = obj;
        this.k++;
    }

    public final int e() {
        if (this.h) {
            zk2.a(this);
        }
        return this.k;
    }

    public final Object f(int i) {
        if (this.h) {
            zk2.a(this);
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
            if (this.h) {
                zk2.a(this);
            }
            sb.append(this.i[i2]);
            sb.append('=');
            Object f = f(i2);
            if (f != this) {
                sb.append(f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
