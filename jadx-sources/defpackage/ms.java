package defpackage;

import android.content.res.TypedArray;
import android.util.SparseArray;
import java.io.OutputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ms {
    public final int a;
    public int b;
    public final Cloneable c;
    public final Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public ms(OutputStream outputStream, byte[] bArr) {
        this.d = outputStream;
        this.c = bArr;
        this.b = 0;
        this.a = bArr.length;
    }

    public ms(jd0 jd0Var, rz rzVar) {
        this.c = new SparseArray();
        this.d = jd0Var;
        TypedArray typedArray = (TypedArray) rzVar.j;
        this.a = typedArray.getResourceId(28, 0);
        this.b = typedArray.getResourceId(53, 0);
    }

    public static int a(int i, int i2) {
        return c(i2) + h(i);
    }

    public static int b(int i, int i2) {
        return c(i2) + h(i);
    }

    public static int c(int i) {
        if (i >= 0) {
            return f(i);
        }
        return 10;
    }

    public static int d(int i, j0 j0Var) {
        return e(j0Var) + h(i);
    }

    public static int e(j0 j0Var) {
        int c = j0Var.c();
        return f(c) + c;
    }

    public static int f(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int g(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int h(int i) {
        return f(i << 3);
    }

    public static ms j(OutputStream outputStream, int i) {
        return new ms(outputStream, new byte[i]);
    }

    public void i() {
        k();
    }

    public void k() {
        ((OutputStream) this.d).write((byte[]) this.c, 0, this.b);
        this.b = 0;
    }

    public void l(int i, int i2) {
        x(i, 0);
        n(i2);
    }

    public void m(int i, int i2) {
        x(i, 0);
        n(i2);
    }

    public void n(int i) {
        if (i >= 0) {
            v(i);
        } else {
            w(i);
        }
    }

    public void o(int i, j0 j0Var) {
        x(i, 2);
        p(j0Var);
    }

    public void p(j0 j0Var) {
        v(j0Var.c());
        j0Var.f(this);
    }

    public void q(int i) {
        byte b = (byte) i;
        if (this.b == this.a) {
            k();
        }
        byte[] bArr = (byte[]) this.c;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = b;
    }

    public void r(ol olVar) {
        int size = olVar.size();
        int i = this.b;
        int i2 = this.a;
        int i3 = i2 - i;
        byte[] bArr = (byte[]) this.c;
        if (i3 >= size) {
            olVar.k(0, i, size, bArr);
            this.b += size;
            return;
        }
        olVar.k(0, i, i3, bArr);
        int i4 = size - i3;
        this.b = i2;
        k();
        if (i4 <= i2) {
            olVar.k(i3, 0, i4, bArr);
            this.b = i4;
            return;
        }
        OutputStream outputStream = (OutputStream) this.d;
        if (i3 < 0) {
            ya.b(30, i3, "Source offset < 0: ");
            return;
        }
        if (i4 < 0) {
            ya.b(23, i4, "Length < 0: ");
            return;
        }
        int i5 = i3 + i4;
        if (i5 > olVar.size()) {
            ya.b(39, i5, "Source end offset exceeded: ");
        } else if (i4 > 0) {
            olVar.v(outputStream, i3, i4);
        }
    }

    public void s(byte[] bArr) {
        int length = bArr.length;
        int i = this.b;
        int i2 = this.a;
        int i3 = i2 - i;
        byte[] bArr2 = (byte[]) this.c;
        if (i3 >= length) {
            System.arraycopy(bArr, 0, bArr2, i, length);
            this.b += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i, i3);
        int i4 = length - i3;
        this.b = i2;
        k();
        if (i4 > i2) {
            ((OutputStream) this.d).write(bArr, i3, i4);
        } else {
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            this.b = i4;
        }
    }

    public void t(int i) {
        q(i & 255);
        q((i >> 8) & 255);
        q((i >> 16) & 255);
        q((i >> 24) & 255);
    }

    public void u(long j) {
        q(((int) j) & 255);
        q(((int) (j >> 8)) & 255);
        q(((int) (j >> 16)) & 255);
        q(((int) (j >> 24)) & 255);
        q(((int) (j >> 32)) & 255);
        q(((int) (j >> 40)) & 255);
        q(((int) (j >> 48)) & 255);
        q(((int) (j >> 56)) & 255);
    }

    public void v(int i) {
        while ((i & (-128)) != 0) {
            q((i & 127) | 128);
            i >>>= 7;
        }
        q(i);
    }

    public void w(long j) {
        while (((-128) & j) != 0) {
            q((((int) j) & 127) | 128);
            j >>>= 7;
        }
        q((int) j);
    }

    public void x(int i, int i2) {
        v((i << 3) | i2);
    }
}
