package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fk implements Closeable {
    public ik h;
    public boolean i;
    public np2 j;
    public byte[] l;
    public long k = -1;
    public int m = -1;
    public int n = -1;

    public final void b() {
        ik ikVar = this.h;
        if (ikVar == null) {
            w82.r("not attached to a buffer");
            return;
        }
        if (!this.i) {
            w82.r("expandBuffer() only permitted for read/write buffers");
            return;
        }
        long j = ikVar.i;
        np2 M = ikVar.M(1);
        int i = 8192 - M.c;
        M.c = 8192;
        ikVar.i = i + j;
        this.j = M;
        this.k = j;
        this.l = M.a;
        this.m = 8192 - i;
        this.n = 8192;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.h == null) {
            w82.r("not attached to a buffer");
            return;
        }
        this.h = null;
        this.j = null;
        this.k = -1L;
        this.l = null;
        this.m = -1;
        this.n = -1;
    }

    public final int j() {
        long j = this.k;
        ik ikVar = this.h;
        ikVar.getClass();
        if (j != ikVar.i) {
            long j2 = this.k;
            return j2 == -1 ? n(0L) : n(j2 + (this.n - this.m));
        }
        w82.r("no more bytes");
        return 0;
    }

    public final void m(long j) {
        ik ikVar = this.h;
        if (ikVar == null) {
            w82.r("not attached to a buffer");
            return;
        }
        if (!this.i) {
            w82.r("resizeBuffer() only permitted for read/write buffers");
            return;
        }
        long j2 = ikVar.i;
        if (j <= j2) {
            if (j < 0) {
                ya.k("newSize < 0: ", j);
                return;
            }
            long j3 = j2 - j;
            while (true) {
                if (j3 <= 0) {
                    break;
                }
                np2 np2Var = ikVar.h;
                np2Var.getClass();
                np2 np2Var2 = np2Var.g;
                np2Var2.getClass();
                int i = np2Var2.c;
                long j4 = i - np2Var2.b;
                if (j4 > j3) {
                    np2Var2.c = i - ((int) j3);
                    break;
                } else {
                    ikVar.h = np2Var2.a();
                    pp2.a(np2Var2);
                    j3 -= j4;
                }
            }
            this.j = null;
            this.k = j;
            this.l = null;
            this.m = -1;
            this.n = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                np2 M = ikVar.M(i2);
                int min = (int) Math.min(j5, 8192 - M.c);
                int i3 = M.c + min;
                M.c = i3;
                j5 -= min;
                if (z) {
                    this.j = M;
                    this.k = j2;
                    this.l = M.a;
                    this.m = i3 - min;
                    this.n = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        ikVar.i = j;
    }

    public final int n(long j) {
        ik ikVar = this.h;
        if (ikVar == null) {
            w82.r("not attached to a buffer");
            return 0;
        }
        if (j >= -1) {
            long j2 = ikVar.i;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.j = null;
                    this.k = j;
                    this.l = null;
                    this.m = -1;
                    this.n = -1;
                    return -1;
                }
                np2 np2Var = ikVar.h;
                np2 np2Var2 = this.j;
                long j3 = 0;
                if (np2Var2 != null) {
                    long j4 = this.k - (this.m - np2Var2.b);
                    if (j4 > j) {
                        np2Var2 = np2Var;
                        np2Var = np2Var2;
                        j2 = j4;
                    } else {
                        j3 = j4;
                    }
                } else {
                    np2Var2 = np2Var;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        np2Var2.getClass();
                        long j5 = (np2Var2.c - np2Var2.b) + j3;
                        if (j < j5) {
                            break;
                        }
                        np2Var2 = np2Var2.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        np2Var.getClass();
                        np2Var = np2Var.g;
                        np2Var.getClass();
                        j2 -= np2Var.c - np2Var.b;
                    }
                    np2Var2 = np2Var;
                    j3 = j2;
                }
                if (this.i) {
                    np2Var2.getClass();
                    if (np2Var2.d) {
                        byte[] bArr = np2Var2.a;
                        np2 np2Var3 = new np2(Arrays.copyOf(bArr, bArr.length), np2Var2.b, np2Var2.c, false, true);
                        if (ikVar.h == np2Var2) {
                            ikVar.h = np2Var3;
                        }
                        np2Var2.b(np2Var3);
                        np2 np2Var4 = np2Var3.g;
                        np2Var4.getClass();
                        np2Var4.a();
                        np2Var2 = np2Var3;
                    }
                }
                this.j = np2Var2;
                this.k = j;
                np2Var2.getClass();
                this.l = np2Var2.a;
                int i = np2Var2.b + ((int) (j - j3));
                this.m = i;
                int i2 = np2Var2.c;
                this.n = i2;
                return i2 - i;
            }
        }
        throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + ikVar.i);
    }
}
