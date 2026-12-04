package defpackage;

import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gk extends InputStream {
    public final /* synthetic */ int h;
    public final /* synthetic */ uk i;

    public /* synthetic */ gk(uk ukVar, int i) {
        this.h = i;
        this.i = ukVar;
    }

    private final void b() {
    }

    @Override // java.io.InputStream
    public final int available() {
        int i = this.h;
        uk ukVar = this.i;
        switch (i) {
            case 0:
                return (int) Math.min(((ik) ukVar).i, 2147483647L);
            default:
                rd2 rd2Var = (rd2) ukVar;
                if (!rd2Var.j) {
                    return (int) Math.min(rd2Var.i.i, 2147483647L);
                }
                ya.t("closed");
                return 0;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.h) {
            case 0:
                break;
            default:
                ((rd2) this.i).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        int i = this.h;
        uk ukVar = this.i;
        switch (i) {
            case 0:
                ik ikVar = (ik) ukVar;
                if (ikVar.i > 0) {
                    return ikVar.readByte() & 255;
                }
                return -1;
            default:
                rd2 rd2Var = (rd2) ukVar;
                ik ikVar2 = rd2Var.i;
                if (rd2Var.j) {
                    ya.t("closed");
                    return 0;
                }
                if (ikVar2.i == 0 && rd2Var.h.read(ikVar2, 8192L) == -1) {
                    return -1;
                }
                return ikVar2.readByte() & 255;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.h;
        uk ukVar = this.i;
        bArr.getClass();
        switch (i3) {
            case 0:
                return ((ik) ukVar).read(bArr, i, i2);
            default:
                rd2 rd2Var = (rd2) ukVar;
                ik ikVar = rd2Var.i;
                if (rd2Var.j) {
                    ya.t("closed");
                    return 0;
                }
                f00.m(bArr.length, i, i2);
                if (ikVar.i == 0 && rd2Var.h.read(ikVar, 8192L) == -1) {
                    return -1;
                }
                return ikVar.read(bArr, i, i2);
        }
    }

    public final String toString() {
        int i = this.h;
        uk ukVar = this.i;
        switch (i) {
            case 0:
                return ((ik) ukVar) + ".inputStream()";
            default:
                return ((rd2) ukVar) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public long transferTo(OutputStream outputStream) {
        switch (this.h) {
            case 1:
                outputStream.getClass();
                rd2 rd2Var = (rd2) this.i;
                ik ikVar = rd2Var.i;
                if (rd2Var.j) {
                    ya.t("closed");
                    return 0L;
                }
                long j = 0;
                while (true) {
                    if (ikVar.i == 0 && rd2Var.h.read(ikVar, 8192L) == -1) {
                        return j;
                    }
                    long j2 = ikVar.i;
                    j += j2;
                    f00.m(j2, 0L, j2);
                    np2 np2Var = ikVar.h;
                    while (j2 > 0) {
                        np2Var.getClass();
                        int min = (int) Math.min(j2, np2Var.c - np2Var.b);
                        outputStream.write(np2Var.a, np2Var.b, min);
                        int i = np2Var.b + min;
                        np2Var.b = i;
                        long j3 = min;
                        ikVar.i -= j3;
                        j2 -= j3;
                        if (i == np2Var.c) {
                            np2 a = np2Var.a();
                            ikVar.h = a;
                            pp2.a(np2Var);
                            np2Var = a;
                        }
                    }
                }
                break;
            default:
                return super.transferTo(outputStream);
        }
    }
}
