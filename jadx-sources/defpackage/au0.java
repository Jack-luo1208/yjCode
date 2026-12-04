package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class au0 {
    public static final char[] h = {'N', 'E', 'T', 'S', 'C', 'A', 'P', 'E', '2', '.', '0'};
    public final InputStream b;
    public int c;
    public int d;
    public final byte[] a = new byte[256];
    public final ArrayList e = new ArrayList();
    public boolean f = false;
    public int g = 0;

    public au0(InputStream inputStream) {
        this.b = inputStream;
    }

    public static au0 a(InputStream inputStream) {
        char c;
        int c2;
        au0 au0Var = new au0(inputStream);
        au0Var.f = true;
        au0Var.d(0, 6);
        byte[] bArr = au0Var.a;
        if ('G' != ((char) bArr[0]) || 'I' != ((char) bArr[1]) || 'F' != ((char) bArr[2]) || '8' != ((char) bArr[3]) || (('7' != (c = (char) bArr[4]) && '9' != c) || 'a' != ((char) bArr[5]))) {
            ya.t("Illegal header for gif");
            return null;
        }
        au0Var.c = au0Var.b() | (au0Var.b() << 8);
        au0Var.d = au0Var.b() | (au0Var.b() << 8);
        int b = au0Var.b();
        boolean z = (b & 128) != 0;
        int i = 2 << (b & 7);
        au0Var.f(2);
        if (z) {
            au0Var.f(i * 3);
        }
        int[] iArr = {0, 0};
        boolean z2 = false;
        while (!z2) {
            int b2 = au0Var.b();
            ArrayList arrayList = au0Var.e;
            if (b2 == 33) {
                int b3 = au0Var.b();
                if (b3 == 1) {
                    arrayList.add(Arrays.copyOf(iArr, 2));
                    while (au0Var.c() > 0) {
                    }
                } else if (b3 == 249) {
                    au0Var.f(1);
                    iArr[0] = (au0Var.b() & 28) >> 2;
                    int e = (au0Var.e() | (au0Var.e() << 8)) * 10;
                    iArr[1] = e;
                    if (e == 0) {
                        iArr[1] = 100;
                    }
                    au0Var.f(2);
                } else if (b3 != 255) {
                    while (au0Var.c() > 0) {
                    }
                } else {
                    au0Var.c();
                    if (bArr.length >= 11) {
                        for (int i2 = 0; i2 < 11; i2++) {
                            if (h[i2] == ((char) bArr[i2])) {
                            }
                        }
                        do {
                            c2 = au0Var.c();
                            if (bArr[0] == 1) {
                                byte b4 = bArr[2];
                                byte b5 = bArr[1];
                            }
                        } while (c2 > 0);
                    }
                    while (au0Var.c() > 0) {
                    }
                }
            } else if (b2 == 44) {
                arrayList.add(Arrays.copyOf(iArr, 2));
                au0Var.f(8);
                int b6 = au0Var.b();
                if ((b6 & 128) != 0) {
                    au0Var.f((2 << (b6 & 7)) * 3);
                }
                au0Var.f(1);
                while (au0Var.c() > 0) {
                }
            } else {
                if (b2 != 59) {
                    w82.q(Integer.toHexString(b2), "]", "Unknown block header [");
                    return null;
                }
                z2 = true;
            }
        }
        return au0Var;
    }

    public final int b() {
        return e();
    }

    public final int c() {
        int b = b();
        int i = 0;
        if (b > 0) {
            while (i < b) {
                i += d(i, b - i);
            }
        }
        return i;
    }

    public final int d(int i, int i2) {
        int read = this.b.read(this.a, i, i2);
        this.g += i2;
        if (read != -1) {
            return read;
        }
        throw new EOFException("Unexpected end of gif file");
    }

    public final int e() {
        int read = this.b.read();
        this.g++;
        if (read != -1) {
            return read;
        }
        throw new EOFException("Unexpected end of gif file");
    }

    public final void f(int i) {
        this.b.skip(i);
        this.g += i;
    }
}
