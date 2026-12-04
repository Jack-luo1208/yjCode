package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zl1 implements Closeable {
    public final int h;
    public j10 i;

    public zl1(int i, j10 j10Var) {
        j10Var.getClass();
        aq1.l(Boolean.valueOf(i >= 0 && i <= ((xl1) j10Var.u()).D()));
        this.i = j10Var.clone();
        this.h = i;
    }

    public final synchronized void b() {
        synchronized (this) {
        }
        if (!j10.D(this.i)) {
            throw new qf("Invalid bytebuf. Already closed");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        j10.n(this.i);
        this.i = null;
    }

    public final synchronized byte j(int i) {
        j10 j10Var;
        b();
        aq1.l(Boolean.valueOf(i >= 0));
        aq1.l(Boolean.valueOf(i < this.h));
        this.i.getClass();
        j10Var = this.i;
        j10Var.getClass();
        return ((xl1) j10Var.u()).u(i);
    }

    public final synchronized void m(int i, int i2, int i3, byte[] bArr) {
        b();
        aq1.l(Boolean.valueOf(i + i3 <= this.h));
        this.i.getClass();
        j10 j10Var = this.i;
        j10Var.getClass();
        ((xl1) j10Var.u()).m(i, i2, i3, bArr);
    }

    public final synchronized int n() {
        b();
        return this.h;
    }
}
