package defpackage;

import java.io.Closeable;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gg3 implements Closeable {
    public boolean h;
    public int i;
    public long j;
    public boolean k;
    public boolean l;
    public boolean m;
    public final ik n;
    public final ik o;
    public cn1 p;
    public final byte[] q;
    public final uk r;
    public final fe2 s;
    public final boolean t;
    public final boolean u;

    public gg3(uk ukVar, fe2 fe2Var, boolean z, boolean z2) {
        ukVar.getClass();
        fe2Var.getClass();
        this.r = ukVar;
        this.s = fe2Var;
        this.t = z;
        this.u = z2;
        this.n = new ik();
        this.o = new ik();
        this.q = null;
    }

    public final void b() {
        String str;
        short s;
        gg3 gg3Var;
        hg3 hg3Var;
        long j = this.j;
        if (j > 0) {
            this.r.G(this.n, j);
        }
        switch (this.i) {
            case 8:
                ik ikVar = this.n;
                long j2 = ikVar.i;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                xd2 xd2Var = null;
                if (j2 != 0) {
                    s = ikVar.readShort();
                    str = this.n.K();
                    String d = (s < 1000 || s >= 5000) ? jv1.d(s, "Code must be in range [1000,5000): ") : ((1004 > s || 1006 < s) && (1015 > s || 2999 < s)) ? null : st2.g("Code ", s, " is reserved and may not be used.");
                    if (d != null) {
                        throw new ProtocolException(d);
                    }
                } else {
                    str = "";
                    s = 1005;
                }
                fe2 fe2Var = this.s;
                fe2Var.getClass();
                if (s == -1) {
                    ya.i("Failed requirement.");
                    return;
                }
                synchronized (fe2Var) {
                    if (fe2Var.m != -1) {
                        throw new IllegalStateException("already closed");
                    }
                    fe2Var.m = s;
                    fe2Var.n = str;
                    if (fe2Var.l && fe2Var.j.isEmpty()) {
                        xd2 xd2Var2 = fe2Var.h;
                        fe2Var.h = null;
                        gg3Var = fe2Var.d;
                        fe2Var.d = null;
                        hg3Var = fe2Var.e;
                        fe2Var.e = null;
                        fe2Var.f.f();
                        xd2Var = xd2Var2;
                    } else {
                        gg3Var = null;
                        hg3Var = null;
                    }
                }
                try {
                    fe2Var.r.J(fe2Var, s, str);
                    if (xd2Var != null) {
                        fe2Var.r.I(fe2Var, s, str);
                    }
                    this.h = true;
                    return;
                } finally {
                    if (xd2Var != null) {
                        ka3.c(xd2Var);
                    }
                    if (gg3Var != null) {
                        ka3.c(gg3Var);
                    }
                    if (hg3Var != null) {
                        ka3.c(hg3Var);
                    }
                }
            case 9:
                fe2 fe2Var2 = this.s;
                ik ikVar2 = this.n;
                nl i = ikVar2.i(ikVar2.i);
                synchronized (fe2Var2) {
                    try {
                        i.getClass();
                        if (!fe2Var2.o && (!fe2Var2.l || !fe2Var2.j.isEmpty())) {
                            fe2Var2.i.add(i);
                            fe2Var2.f();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 10:
                fe2 fe2Var3 = this.s;
                ik ikVar3 = this.n;
                nl i2 = ikVar3.i(ikVar3.i);
                synchronized (fe2Var3) {
                    i2.getClass();
                    fe2Var3.q = false;
                }
                return;
            default:
                int i3 = this.i;
                byte[] bArr = ka3.a;
                String hexString = Integer.toHexString(i3);
                hexString.getClass();
                throw new ProtocolException("Unknown control opcode: ".concat(hexString));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        cn1 cn1Var = this.p;
        if (cn1Var != null) {
            cn1Var.close();
        }
    }

    public final void j() {
        boolean z;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (this.h) {
            ya.t("closed");
            return;
        }
        uk ukVar = this.r;
        long h = ukVar.timeout().h();
        ukVar.timeout().b();
        try {
            byte readByte = ukVar.readByte();
            byte[] bArr = ka3.a;
            ukVar.timeout().g(h, timeUnit);
            int i = readByte & 15;
            this.i = i;
            boolean z2 = (readByte & 128) != 0;
            this.k = z2;
            boolean z3 = (readByte & 8) != 0;
            this.l = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (readByte & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.t) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.m = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((readByte & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((readByte & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte readByte2 = ukVar.readByte();
            boolean z5 = (readByte2 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = readByte2 & Byte.MAX_VALUE;
            this.j = j;
            if (j == 126) {
                this.j = ukVar.readShort() & 65535;
            } else if (j == 127) {
                long readLong = ukVar.readLong();
                this.j = readLong;
                if (readLong < 0) {
                    String hexString = Long.toHexString(this.j);
                    hexString.getClass();
                    throw new ProtocolException("Frame length 0x" + hexString + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.l && this.j > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                byte[] bArr2 = this.q;
                bArr2.getClass();
                ukVar.readFully(bArr2);
            }
        } catch (Throwable th) {
            ukVar.timeout().g(h, timeUnit);
            throw th;
        }
    }
}
