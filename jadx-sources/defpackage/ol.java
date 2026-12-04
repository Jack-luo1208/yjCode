package defpackage;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ol implements Iterable {
    public static final ug1 h = new ug1(new byte[0]);

    public static ol c(Iterator it, int i) {
        if (i == 1) {
            return (ol) it.next();
        }
        int i2 = i >>> 1;
        return c(it, i2).h(c(it, i - i2));
    }

    public static ml p() {
        return new ml();
    }

    public final ol h(ol olVar) {
        int size = size();
        int size2 = olVar.size();
        if (size + size2 >= 2147483647L) {
            StringBuilder sb = new StringBuilder(53);
            sb.append("ByteString would be too long: ");
            sb.append(size);
            sb.append("+");
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        int[] iArr = xj2.o;
        xj2 xj2Var = this instanceof xj2 ? (xj2) this : null;
        if (olVar.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return olVar;
        }
        int size3 = olVar.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = olVar.size();
            byte[] bArr = new byte[size4 + size5];
            k(0, 0, size4, bArr);
            olVar.k(0, size4, size5, bArr);
            return new ug1(bArr);
        }
        if (xj2Var != null) {
            ol olVar2 = xj2Var.k;
            if (olVar.size() + olVar2.size() < 128) {
                int size6 = olVar2.size();
                int size7 = olVar.size();
                byte[] bArr2 = new byte[size6 + size7];
                olVar2.k(0, 0, size6, bArr2);
                olVar.k(0, size6, size7, bArr2);
                return new xj2(xj2Var.j, new ug1(bArr2));
            }
        }
        if (xj2Var != null) {
            ol olVar3 = xj2Var.k;
            ol olVar4 = xj2Var.j;
            if (olVar4.m() > olVar3.m() && xj2Var.m > olVar.m()) {
                return new xj2(olVar4, new xj2(olVar3, olVar));
            }
        }
        if (size3 >= xj2.o[Math.max(m(), olVar.m()) + 1]) {
            return new xj2(this, olVar);
        }
        uz1 uz1Var = new uz1(6);
        uz1Var.k(this);
        uz1Var.k(olVar);
        Stack stack = (Stack) uz1Var.i;
        ol olVar5 = (ol) stack.pop();
        while (!stack.isEmpty()) {
            olVar5 = new xj2((ol) stack.pop(), olVar5);
        }
        return olVar5;
    }

    public final void k(int i, int i2, int i3, byte[] bArr) {
        if (i < 0) {
            ya.b(30, i, "Source offset < 0: ");
            return;
        }
        if (i2 < 0) {
            ya.b(30, i2, "Target offset < 0: ");
            return;
        }
        if (i3 < 0) {
            ya.b(23, i3, "Length < 0: ");
            return;
        }
        int i4 = i + i3;
        if (i4 > size()) {
            ya.b(34, i4, "Source end offset < 0: ");
            return;
        }
        int i5 = i2 + i3;
        if (i5 > bArr.length) {
            ya.b(34, i5, "Target end offset < 0: ");
        } else if (i3 > 0) {
            l(i, i2, i3, bArr);
        }
    }

    public abstract void l(int i, int i2, int i3, byte[] bArr);

    public abstract int m();

    public abstract boolean n();

    public abstract boolean o();

    public abstract int q(int i, int i2, int i3);

    public abstract int r(int i, int i2, int i3);

    public abstract int s();

    public abstract int size();

    public abstract String t();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public final String u() {
        try {
            return t();
        } catch (UnsupportedEncodingException e) {
            w82.l("UTF-8 not supported?", e);
            return null;
        }
    }

    public abstract void v(OutputStream outputStream, int i, int i2);
}
