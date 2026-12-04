package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class am1 extends OutputStream {
    public final yl1 h;
    public j10 i;
    public int j;

    public am1(yl1 yl1Var, int i) {
        if (i <= 0) {
            w82.r("Check failed.");
            throw null;
        }
        this.h = yl1Var;
        this.j = 0;
        this.i = j10.K(yl1Var.get(i), yl1Var, j10.m);
    }

    public final void b() {
        try {
            super.close();
        } catch (IOException e) {
            zk2.B(e);
            throw null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        j10.n(this.i);
        this.i = null;
        this.j = -1;
        b();
    }

    public final zl1 j() {
        if (!j10.D(this.i)) {
            throw new qf("OutputStream no longer valid");
        }
        j10 j10Var = this.i;
        if (j10Var != null) {
            return new zl1(this.j, j10Var);
        }
        w82.r("Required value was null.");
        return null;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            StringBuilder p = st2.p("length=", bArr.length, "; regionStart=", i, "; regionLength=");
            p.append(i2);
            throw new ArrayIndexOutOfBoundsException(p.toString());
        }
        if (!j10.D(this.i)) {
            throw new qf("OutputStream no longer valid");
        }
        int i3 = this.j + i2;
        if (!j10.D(this.i)) {
            throw new qf("OutputStream no longer valid");
        }
        j10 j10Var = this.i;
        if (j10Var == null) {
            w82.r("Required value was null.");
            return;
        }
        if (i3 > ((xl1) j10Var.u()).D()) {
            yl1 yl1Var = this.h;
            xl1 xl1Var = (xl1) yl1Var.get(i3);
            j10 j10Var2 = this.i;
            if (j10Var2 == null) {
                w82.r("Required value was null.");
                return;
            }
            ((xl1) j10Var2.u()).r(xl1Var, this.j);
            j10 j10Var3 = this.i;
            j10Var3.getClass();
            j10Var3.close();
            this.i = j10.K(xl1Var, yl1Var, j10.m);
        }
        j10 j10Var4 = this.i;
        if (j10Var4 == null) {
            w82.r("Required value was null.");
        } else {
            ((xl1) j10Var4.u()).n(this.j, i, i2, bArr);
            this.j += i2;
        }
    }
}
