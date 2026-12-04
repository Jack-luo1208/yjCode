package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kw0 implements Closeable {
    public static final Logger k;
    public final jw0 h;
    public final pv0 i;
    public final uk j;

    static {
        Logger logger = Logger.getLogger(yv0.class.getName());
        logger.getClass();
        k = logger;
    }

    public kw0(rd2 rd2Var) {
        rd2Var.getClass();
        this.j = rd2Var;
        jw0 jw0Var = new jw0(rd2Var);
        this.h = jw0Var;
        this.i = new pv0(jw0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0254, code lost:
    
        defpackage.ya.t(defpackage.jv1.d(r1, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x025d, code lost:
    
        return r16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(boolean r20, defpackage.d1 r21) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kw0.b(boolean, d1):boolean");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.j.close();
    }

    public final void j(d1 d1Var, int i, int i2, int i3) {
        int i4;
        boolean z;
        long j;
        boolean z2;
        long j2;
        if (i3 == 0) {
            ya.t("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z3 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            ya.t("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i2 & 8) != 0) {
            byte readByte = this.j.readByte();
            byte[] bArr = ka3.a;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        int M = a21.M(i, i2, i4);
        uk ukVar = this.j;
        ukVar.getClass();
        hw0 hw0Var = (hw0) d1Var.j;
        long j3 = 0;
        if (i3 != 0 && (i3 & 1) == 0) {
            ik ikVar = new ik();
            long j4 = M;
            ukVar.A(j4);
            ukVar.read(ikVar, j4);
            hw0Var.p.c(new dw0(hw0Var.j + '[' + i3 + "] onData", hw0Var, i3, ikVar, M, z3), 0L);
        } else {
            ow0 j5 = hw0Var.j(i3);
            if (j5 == null) {
                ((hw0) d1Var.j).y(i3, 2);
                long j6 = M;
                ((hw0) d1Var.j).r(j6);
                ukVar.skip(j6);
            } else {
                byte[] bArr2 = ka3.a;
                mw0 mw0Var = j5.g;
                long j7 = M;
                mw0Var.getClass();
                while (true) {
                    if (j7 <= j3) {
                        break;
                    }
                    synchronized (mw0Var.m) {
                        z = mw0Var.l;
                        j = j3;
                        z2 = mw0Var.i.i + j7 > mw0Var.k;
                    }
                    if (z2) {
                        ukVar.skip(j7);
                        mw0Var.m.e(4);
                        break;
                    }
                    if (z) {
                        ukVar.skip(j7);
                        break;
                    }
                    long read = ukVar.read(mw0Var.h, j7);
                    if (read == -1) {
                        throw new EOFException();
                    }
                    j7 -= read;
                    synchronized (mw0Var.m) {
                        try {
                            if (mw0Var.j) {
                                ik ikVar2 = mw0Var.h;
                                j2 = ikVar2.i;
                                ikVar2.b();
                            } else {
                                ik ikVar3 = mw0Var.i;
                                boolean z4 = ikVar3.i == j;
                                ikVar3.s(mw0Var.h);
                                if (z4) {
                                    mw0Var.m.notifyAll();
                                }
                                j2 = j;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (j2 > j) {
                        mw0Var.b(j2);
                    }
                    j3 = j;
                }
                if (z3) {
                    j5.j(ka3.b, true);
                }
            }
        }
        this.j.skip(i4);
    }

    public final List m(int i, int i2, int i3, int i4) {
        jw0 jw0Var = this.h;
        jw0Var.k = i;
        jw0Var.h = i;
        jw0Var.l = i2;
        jw0Var.i = i3;
        jw0Var.j = i4;
        pv0 pv0Var = this.i;
        rd2 rd2Var = pv0Var.b;
        ArrayList arrayList = pv0Var.a;
        while (!rd2Var.q()) {
            byte readByte = rd2Var.readByte();
            byte[] bArr = ka3.a;
            int i5 = readByte & 255;
            if (i5 == 128) {
                ya.t("index == 0");
                return null;
            }
            if ((readByte & 128) == 128) {
                int e = pv0Var.e(i5, 127);
                int i6 = e - 1;
                if (i6 >= 0) {
                    tu0[] tu0VarArr = rv0.a;
                    if (i6 <= tu0VarArr.length - 1) {
                        arrayList.add(tu0VarArr[i6]);
                    }
                }
                int length = pv0Var.d + 1 + (i6 - rv0.a.length);
                if (length >= 0) {
                    tu0[] tu0VarArr2 = pv0Var.c;
                    if (length < tu0VarArr2.length) {
                        tu0 tu0Var = tu0VarArr2[length];
                        tu0Var.getClass();
                        arrayList.add(tu0Var);
                    }
                }
                ya.t(jv1.d(e, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                tu0[] tu0VarArr3 = rv0.a;
                nl d = pv0Var.d();
                rv0.a(d);
                pv0Var.c(new tu0(d, pv0Var.d()));
            } else if ((readByte & 64) == 64) {
                pv0Var.c(new tu0(pv0Var.b(pv0Var.e(i5, 63) - 1), pv0Var.d()));
            } else if ((readByte & 32) == 32) {
                int e2 = pv0Var.e(i5, 31);
                pv0Var.g = e2;
                if (e2 < 0 || e2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + pv0Var.g);
                }
                int i7 = pv0Var.f;
                if (e2 < i7) {
                    if (e2 == 0) {
                        mc.k0(r6, 0, pv0Var.c.length);
                        pv0Var.d = pv0Var.c.length - 1;
                        pv0Var.e = 0;
                        pv0Var.f = 0;
                    } else {
                        pv0Var.a(i7 - e2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                tu0[] tu0VarArr4 = rv0.a;
                nl d2 = pv0Var.d();
                rv0.a(d2);
                arrayList.add(new tu0(d2, pv0Var.d()));
            } else {
                arrayList.add(new tu0(pv0Var.b(pv0Var.e(i5, 15) - 1), pv0Var.d()));
            }
        }
        List G0 = us.G0(arrayList);
        arrayList.clear();
        return G0;
    }

    public final void n(d1 d1Var, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            ya.t("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte readByte = this.j.readByte();
            byte[] bArr = ka3.a;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            uk ukVar = this.j;
            ukVar.readInt();
            ukVar.readByte();
            byte[] bArr2 = ka3.a;
            i -= 5;
        }
        List m = m(a21.M(i, i2, i4), i4, i2, i3);
        hw0 hw0Var = (hw0) d1Var.j;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            hw0Var.p.c(new ew0(hw0Var.j + '[' + i3 + "] onHeaders", hw0Var, i3, m, z2), 0L);
            return;
        }
        synchronized (hw0Var) {
            ow0 j = ((hw0) d1Var.j).j(i3);
            if (j != null) {
                j.j(ka3.u(m), z2);
                return;
            }
            hw0 hw0Var2 = (hw0) d1Var.j;
            if (hw0Var2.m) {
                return;
            }
            if (i3 <= hw0Var2.k) {
                return;
            }
            if (i3 % 2 == hw0Var2.l % 2) {
                return;
            }
            ow0 ow0Var = new ow0(i3, (hw0) d1Var.j, false, z2, ka3.u(m));
            hw0 hw0Var3 = (hw0) d1Var.j;
            hw0Var3.k = i3;
            hw0Var3.i.put(Integer.valueOf(i3), ow0Var);
            ((hw0) d1Var.j).n.e().c(new cw0(((hw0) d1Var.j).j + '[' + i3 + "] onStream", ow0Var, d1Var, m), 0L);
        }
    }

    public final void r(d1 d1Var, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            ya.t("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte readByte = this.j.readByte();
            byte[] bArr = ka3.a;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        int readInt = this.j.readInt() & Integer.MAX_VALUE;
        List m = m(a21.M(i - 4, i2, i4), i4, i2, i3);
        hw0 hw0Var = (hw0) d1Var.j;
        synchronized (hw0Var) {
            if (hw0Var.F.contains(Integer.valueOf(readInt))) {
                hw0Var.y(readInt, 2);
                return;
            }
            hw0Var.F.add(Integer.valueOf(readInt));
            hw0Var.p.c(new ew0(hw0Var.j + '[' + readInt + "] onRequest", hw0Var, readInt, m), 0L);
        }
    }
}
