package defpackage;

import java.io.OutputStream;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qd2 implements tk {
    public final rs2 h;
    public final ik i;
    public boolean j;

    public qd2(rs2 rs2Var) {
        rs2Var.getClass();
        this.h = rs2Var;
        this.i = new ik();
    }

    @Override // defpackage.tk
    public final tk B(String str) {
        str.getClass();
        if (this.j) {
            w82.r("closed");
            return null;
        }
        this.i.U(str);
        t();
        return this;
    }

    @Override // defpackage.tk
    public final tk C(long j) {
        if (this.j) {
            w82.r("closed");
            return null;
        }
        this.i.P(j);
        t();
        return this;
    }

    @Override // defpackage.tk
    public final OutputStream E() {
        return new hk(this, 1);
    }

    @Override // defpackage.tk
    public final ik c() {
        return this.i;
    }

    @Override // defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        rs2 rs2Var = this.h;
        if (this.j) {
            return;
        }
        try {
            ik ikVar = this.i;
            long j = ikVar.i;
            if (j > 0) {
                rs2Var.write(ikVar, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            rs2Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.j = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.tk, defpackage.rs2, java.io.Flushable
    public final void flush() {
        if (this.j) {
            w82.r("closed");
            return;
        }
        ik ikVar = this.i;
        long j = ikVar.i;
        rs2 rs2Var = this.h;
        if (j > 0) {
            rs2Var.write(ikVar, j);
        }
        rs2Var.flush();
    }

    @Override // defpackage.tk
    public final tk g(nl nlVar) {
        nlVar.getClass();
        if (this.j) {
            w82.r("closed");
            return null;
        }
        this.i.N(nlVar);
        t();
        return this;
    }

    @Override // defpackage.tk
    public final tk h(long j) {
        if (this.j) {
            w82.r("closed");
            return null;
        }
        this.i.Q(j);
        t();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.j;
    }

    @Override // defpackage.tk
    public final tk k() {
        if (this.j) {
            w82.r("closed");
            return null;
        }
        ik ikVar = this.i;
        long j = ikVar.i;
        if (j > 0) {
            this.h.write(ikVar, j);
        }
        return this;
    }

    @Override // defpackage.tk
    public final long s(vt2 vt2Var) {
        vt2Var.getClass();
        long j = 0;
        while (true) {
            long read = vt2Var.read(this.i, 8192L);
            if (read == -1) {
                return j;
            }
            j += read;
            t();
        }
    }

    @Override // defpackage.tk
    public final tk t() {
        if (this.j) {
            w82.r("closed");
            return null;
        }
        ik ikVar = this.i;
        long j = ikVar.j();
        if (j > 0) {
            this.h.write(ikVar, j);
        }
        return this;
    }

    @Override // defpackage.rs2
    public final k33 timeout() {
        return this.h.timeout();
    }

    public final String toString() {
        return "buffer(" + this.h + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.j) {
            w82.r("closed");
            return 0;
        }
        int write = this.i.write(byteBuffer);
        t();
        return write;
    }

    @Override // defpackage.tk
    public final tk write(byte[] bArr) {
        bArr.getClass();
        if (this.j) {
            w82.r("closed");
            return null;
        }
        this.i.m1write(bArr, 0, bArr.length);
        t();
        return this;
    }

    @Override // defpackage.tk
    public final tk write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (this.j) {
            w82.r("closed");
            return null;
        }
        this.i.m1write(bArr, i, i2);
        t();
        return this;
    }

    @Override // defpackage.rs2
    public final void write(ik ikVar, long j) {
        ikVar.getClass();
        if (this.j) {
            w82.r("closed");
        } else {
            this.i.write(ikVar, j);
            t();
        }
    }

    @Override // defpackage.tk
    public final tk writeByte(int i) {
        if (this.j) {
            w82.r("closed");
            return null;
        }
        this.i.O(i);
        t();
        return this;
    }

    @Override // defpackage.tk
    public final tk writeInt(int i) {
        if (this.j) {
            w82.r("closed");
            return null;
        }
        this.i.R(i);
        t();
        return this;
    }

    @Override // defpackage.tk
    public final tk writeShort(int i) {
        if (this.j) {
            w82.r("closed");
            return null;
        }
        this.i.S(i);
        t();
        return this;
    }
}
