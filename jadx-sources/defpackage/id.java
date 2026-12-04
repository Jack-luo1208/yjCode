package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class id implements rs2 {
    public final /* synthetic */ int h;
    public final Object i;
    public final Object j;

    public /* synthetic */ id(Object obj, int i, Object obj2) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                ot2 ot2Var = (ot2) obj;
                id idVar = (id) this.j;
                ot2Var.i();
                try {
                    idVar.close();
                    if (ot2Var.j()) {
                        throw ot2Var.l(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!ot2Var.j()) {
                        throw e;
                    }
                    throw ot2Var.l(e);
                } finally {
                    ot2Var.j();
                }
            default:
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.rs2, java.io.Flushable
    public final void flush() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                ot2 ot2Var = (ot2) obj;
                id idVar = (id) this.j;
                ot2Var.i();
                try {
                    idVar.flush();
                    if (ot2Var.j()) {
                        throw ot2Var.l(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!ot2Var.j()) {
                        throw e;
                    }
                    throw ot2Var.l(e);
                } finally {
                    ot2Var.j();
                }
            default:
                ((OutputStream) obj).flush();
                return;
        }
    }

    @Override // defpackage.rs2
    public final k33 timeout() {
        switch (this.h) {
            case 0:
                return (ot2) this.i;
            default:
                return (k33) this.j;
        }
    }

    public final String toString() {
        switch (this.h) {
            case 0:
                return "AsyncTimeout.sink(" + ((id) this.j) + ')';
            default:
                return "sink(" + ((OutputStream) this.i) + ')';
        }
    }

    @Override // defpackage.rs2
    public final void write(ik ikVar, long j) {
        long j2;
        int i = this.h;
        Object obj = this.i;
        Object obj2 = this.j;
        ikVar.getClass();
        switch (i) {
            case 0:
                f00.m(ikVar.i, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    np2 np2Var = ikVar.h;
                    np2Var.getClass();
                    j2 = 0;
                    while (true) {
                        if (j2 < 65536) {
                            j2 += np2Var.c - np2Var.b;
                            if (j2 >= j3) {
                                j2 = j3;
                            } else {
                                np2Var = np2Var.f;
                                np2Var.getClass();
                            }
                        }
                    }
                    ot2 ot2Var = (ot2) obj;
                    id idVar = (id) obj2;
                    ot2Var.i();
                    try {
                        idVar.write(ikVar, j2);
                        if (ot2Var.j()) {
                            throw ot2Var.l(null);
                        }
                    } catch (IOException e) {
                        if (!ot2Var.j()) {
                            throw e;
                        }
                        throw ot2Var.l(e);
                    } finally {
                        ot2Var.j();
                    }
                }
                return;
            default:
                f00.m(ikVar.i, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ((k33) obj2).f();
                    np2 np2Var2 = ikVar.h;
                    np2Var2.getClass();
                    int min = (int) Math.min(j4, np2Var2.c - np2Var2.b);
                    ((OutputStream) obj).write(np2Var2.a, np2Var2.b, min);
                    int i2 = np2Var2.b + min;
                    np2Var2.b = i2;
                    long j5 = min;
                    j4 -= j5;
                    ikVar.i -= j5;
                    if (i2 == np2Var2.c) {
                        ikVar.h = np2Var2.a();
                        pp2.a(np2Var2);
                    }
                }
                return;
        }
    }
}
