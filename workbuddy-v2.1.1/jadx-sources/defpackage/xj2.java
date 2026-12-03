package defpackage;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xj2 extends ol {
    public static final int[] o;
    public final int i;
    public final ol j;
    public final ol k;
    public final int l;
    public final int m;
    public int n = 0;

    static {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 1;
        while (i > 0) {
            arrayList.add(Integer.valueOf(i));
            int i3 = i2 + i;
            i2 = i;
            i = i3;
        }
        arrayList.add(Integer.MAX_VALUE);
        o = new int[arrayList.size()];
        int i4 = 0;
        while (true) {
            int[] iArr = o;
            if (i4 >= iArr.length) {
                return;
            }
            iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
            i4++;
        }
    }

    public xj2(ol olVar, ol olVar2) {
        this.j = olVar;
        this.k = olVar2;
        int size = olVar.size();
        this.l = size;
        this.i = olVar2.size() + size;
        this.m = Math.max(olVar.m(), olVar2.m()) + 1;
    }

    public final boolean equals(Object obj) {
        int s;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ol) {
            ol olVar = (ol) obj;
            int size = olVar.size();
            int i = this.i;
            if (i == size) {
                if (i == 0) {
                    return true;
                }
                if (this.n == 0 || (s = olVar.s()) == 0 || this.n == s) {
                    vj2 vj2Var = new vj2(this);
                    ug1 next = vj2Var.next();
                    vj2 vj2Var2 = new vj2(olVar);
                    ug1 next2 = vj2Var2.next();
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        int length = next.i.length - i2;
                        int length2 = next2.i.length - i3;
                        int min = Math.min(length, length2);
                        if (!(i2 == 0 ? next.w(next2, i3, min) : next2.w(next, i2, min))) {
                            break;
                        }
                        i4 += min;
                        if (i4 >= i) {
                            if (i4 == i) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (min == length) {
                            next = vj2Var.next();
                            i2 = 0;
                        } else {
                            i2 += min;
                        }
                        if (min == length2) {
                            next2 = vj2Var2.next();
                            i3 = 0;
                        } else {
                            i3 += min;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.n;
        if (i == 0) {
            int i2 = this.i;
            i = q(i2, 0, i2);
            if (i == 0) {
                i = 1;
            }
            this.n = i;
        }
        return i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new wj2(this);
    }

    @Override // defpackage.ol
    public final void l(int i, int i2, int i3, byte[] bArr) {
        int i4 = i + i3;
        ol olVar = this.j;
        int i5 = this.l;
        if (i4 <= i5) {
            olVar.l(i, i2, i3, bArr);
            return;
        }
        ol olVar2 = this.k;
        if (i >= i5) {
            olVar2.l(i - i5, i2, i3, bArr);
            return;
        }
        int i6 = i5 - i;
        olVar.l(i, i2, i6, bArr);
        olVar2.l(0, i2 + i6, i3 - i6, bArr);
    }

    @Override // defpackage.ol
    public final int m() {
        return this.m;
    }

    @Override // defpackage.ol
    public final boolean n() {
        return this.i >= o[this.m];
    }

    @Override // defpackage.ol
    public final boolean o() {
        int r = this.j.r(0, 0, this.l);
        ol olVar = this.k;
        return olVar.r(r, 0, olVar.size()) == 0;
    }

    @Override // defpackage.ol
    public final int q(int i, int i2, int i3) {
        int i4 = i2 + i3;
        ol olVar = this.j;
        int i5 = this.l;
        if (i4 <= i5) {
            return olVar.q(i, i2, i3);
        }
        ol olVar2 = this.k;
        if (i2 >= i5) {
            return olVar2.q(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return olVar2.q(olVar.q(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.ol
    public final int r(int i, int i2, int i3) {
        int i4 = i2 + i3;
        ol olVar = this.j;
        int i5 = this.l;
        if (i4 <= i5) {
            return olVar.r(i, i2, i3);
        }
        ol olVar2 = this.k;
        if (i2 >= i5) {
            return olVar2.r(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return olVar2.r(olVar.r(i, i2, i6), 0, i3 - i6);
    }

    @Override // defpackage.ol
    public final int s() {
        return this.n;
    }

    @Override // defpackage.ol
    public final int size() {
        return this.i;
    }

    @Override // defpackage.ol
    public final String t() {
        byte[] bArr;
        int i = this.i;
        if (i == 0) {
            bArr = k11.a;
        } else {
            byte[] bArr2 = new byte[i];
            l(0, 0, i, bArr2);
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    @Override // defpackage.ol
    public final void v(OutputStream outputStream, int i, int i2) {
        int i3 = i + i2;
        ol olVar = this.j;
        int i4 = this.l;
        if (i3 <= i4) {
            olVar.v(outputStream, i, i2);
            return;
        }
        ol olVar2 = this.k;
        if (i >= i4) {
            olVar2.v(outputStream, i - i4, i2);
            return;
        }
        int i5 = i4 - i;
        olVar.v(outputStream, i, i5);
        olVar2.v(outputStream, 0, i2 - i5);
    }
}
