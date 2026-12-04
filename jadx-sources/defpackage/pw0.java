package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pw0 implements Closeable {
    public static final Logger m = Logger.getLogger(yv0.class.getName());
    public final ik h;
    public int i;
    public boolean j;
    public final qv0 k;
    public final tk l;

    public pw0(qd2 qd2Var) {
        qd2Var.getClass();
        this.l = qd2Var;
        ik ikVar = new ik();
        this.h = ikVar;
        this.i = 16384;
        this.k = new qv0(ikVar);
    }

    public final synchronized void D(int i, long j) {
        if (this.j) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        m(i, 4, 8, 0);
        this.l.writeInt((int) j);
        this.l.flush();
    }

    public final synchronized void b(oq2 oq2Var) {
        try {
            oq2Var.getClass();
            if (this.j) {
                throw new IOException("closed");
            }
            int i = this.i;
            int i2 = oq2Var.a;
            if ((i2 & 32) != 0) {
                i = oq2Var.b[5];
            }
            this.i = i;
            if (((i2 & 2) != 0 ? oq2Var.b[1] : -1) != -1) {
                qv0 qv0Var = this.k;
                int i3 = (i2 & 2) != 0 ? oq2Var.b[1] : -1;
                qv0Var.getClass();
                int min = Math.min(i3, 16384);
                int i4 = qv0Var.c;
                if (i4 != min) {
                    if (min < i4) {
                        qv0Var.a = Math.min(qv0Var.a, min);
                    }
                    qv0Var.b = true;
                    qv0Var.c = min;
                    int i5 = qv0Var.g;
                    if (min < i5) {
                        if (min == 0) {
                            tu0[] tu0VarArr = qv0Var.d;
                            mc.k0(tu0VarArr, 0, tu0VarArr.length);
                            qv0Var.e = qv0Var.d.length - 1;
                            qv0Var.f = 0;
                            qv0Var.g = 0;
                        } else {
                            qv0Var.a(i5 - min);
                        }
                    }
                }
            }
            m(0, 0, 4, 1);
            this.l.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.j = true;
        this.l.close();
    }

    public final synchronized void flush() {
        if (this.j) {
            throw new IOException("closed");
        }
        this.l.flush();
    }

    public final synchronized void j(boolean z, int i, ik ikVar, int i2) {
        if (this.j) {
            throw new IOException("closed");
        }
        m(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            tk tkVar = this.l;
            ikVar.getClass();
            tkVar.write(ikVar, i2);
        }
    }

    public final void m(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = m;
        if (logger.isLoggable(level)) {
            logger.fine(yv0.a(false, i, i2, i3, i4));
        }
        if (i2 > this.i) {
            ya.j("FRAME_SIZE_ERROR length > ", this.i, ": ", i2);
            return;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            ya.f(jv1.d(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = ka3.a;
        tk tkVar = this.l;
        tkVar.getClass();
        tkVar.writeByte((i2 >>> 16) & 255);
        tkVar.writeByte((i2 >>> 8) & 255);
        tkVar.writeByte(i2 & 255);
        tkVar.writeByte(i3 & 255);
        tkVar.writeByte(i4 & 255);
        tkVar.writeInt(i & Integer.MAX_VALUE);
    }

    public final synchronized void n(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        if (this.j) {
            throw new IOException("closed");
        }
        if (st2.x(i2) == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        m(0, bArr.length + 8, 7, 0);
        this.l.writeInt(i);
        this.l.writeInt(st2.x(i2));
        if (bArr.length != 0) {
            this.l.write(bArr);
        }
        this.l.flush();
    }

    public final synchronized void r(boolean z, int i, ArrayList arrayList) {
        if (this.j) {
            throw new IOException("closed");
        }
        this.k.d(arrayList);
        long j = this.h.i;
        long min = Math.min(this.i, j);
        int i2 = j == min ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        m(i, (int) min, 1, i2);
        this.l.write(this.h, min);
        if (j > min) {
            long j2 = j - min;
            while (j2 > 0) {
                long min2 = Math.min(this.i, j2);
                j2 -= min2;
                m(i, (int) min2, 9, j2 == 0 ? 4 : 0);
                this.l.write(this.h, min2);
            }
        }
    }

    public final synchronized void u(int i, int i2, boolean z) {
        if (this.j) {
            throw new IOException("closed");
        }
        m(0, 8, 6, z ? 1 : 0);
        this.l.writeInt(i);
        this.l.writeInt(i2);
        this.l.flush();
    }

    public final synchronized void y(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        if (this.j) {
            throw new IOException("closed");
        }
        if (st2.x(i2) == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m(i, 4, 3, 0);
        this.l.writeInt(st2.x(i2));
        this.l.flush();
    }
}
