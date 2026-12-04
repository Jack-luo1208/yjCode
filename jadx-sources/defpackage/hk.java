package defpackage;

import java.io.OutputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hk extends OutputStream {
    public final /* synthetic */ int h;
    public final /* synthetic */ tk i;

    public /* synthetic */ hk(tk tkVar, int i) {
        this.h = i;
        this.i = tkVar;
    }

    private final void b() {
    }

    private final void j() {
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.h) {
            case 0:
                break;
            default:
                ((qd2) this.i).close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        switch (this.h) {
            case 0:
                break;
            default:
                qd2 qd2Var = (qd2) this.i;
                if (!qd2Var.j) {
                    qd2Var.flush();
                    break;
                }
                break;
        }
    }

    public final String toString() {
        int i = this.h;
        tk tkVar = this.i;
        switch (i) {
            case 0:
                return ((ik) tkVar) + ".outputStream()";
            default:
                return ((qd2) tkVar) + ".outputStream()";
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        int i2 = this.h;
        tk tkVar = this.i;
        switch (i2) {
            case 0:
                ((ik) tkVar).O(i);
                break;
            default:
                qd2 qd2Var = (qd2) tkVar;
                if (!qd2Var.j) {
                    qd2Var.i.O((byte) i);
                    qd2Var.t();
                    break;
                } else {
                    ya.t("closed");
                    break;
                }
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3 = this.h;
        tk tkVar = this.i;
        bArr.getClass();
        switch (i3) {
            case 0:
                ((ik) tkVar).m1write(bArr, i, i2);
                break;
            default:
                qd2 qd2Var = (qd2) tkVar;
                if (!qd2Var.j) {
                    qd2Var.i.m1write(bArr, i, i2);
                    qd2Var.t();
                    break;
                } else {
                    ya.t("closed");
                    break;
                }
        }
    }
}
