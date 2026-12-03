package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rd2 implements uk {
    public final vt2 h;
    public final ik i;
    public boolean j;

    public rd2(vt2 vt2Var) {
        vt2Var.getClass();
        this.h = vt2Var;
        this.i = new ik();
    }

    @Override // defpackage.uk
    public final void A(long j) {
        if (!l(j)) {
            throw new EOFException();
        }
    }

    @Override // defpackage.uk
    public final void G(ik ikVar, long j) {
        ik ikVar2 = this.i;
        try {
            A(j);
            ikVar2.G(ikVar, j);
        } catch (EOFException e) {
            ikVar.s(ikVar2);
            throw e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        defpackage.pa3.d(16);
        r0 = java.lang.Integer.toString(r2, 16);
        r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r0));
     */
    @Override // defpackage.uk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long H() {
        /*
            r6 = this;
            r0 = 1
            r6.A(r0)
            r0 = 0
        L6:
            int r1 = r0 + 1
            long r2 = (long) r1
            boolean r2 = r6.l(r2)
            ik r3 = r6.i
            if (r2 == 0) goto L4c
            long r4 = (long) r0
            byte r2 = r3.n(r4)
            r4 = 48
            if (r2 < r4) goto L1e
            r4 = 57
            if (r2 <= r4) goto L2f
        L1e:
            r4 = 97
            if (r2 < r4) goto L26
            r4 = 102(0x66, float:1.43E-43)
            if (r2 <= r4) goto L2f
        L26:
            r4 = 65
            if (r2 < r4) goto L31
            r4 = 70
            if (r2 <= r4) goto L2f
            goto L31
        L2f:
            r0 = r1
            goto L6
        L31:
            if (r0 == 0) goto L34
            goto L4c
        L34:
            java.lang.NumberFormatException r6 = new java.lang.NumberFormatException
            r0 = 16
            defpackage.pa3.d(r0)
            java.lang.String r0 = java.lang.Integer.toString(r2, r0)
            r0.getClass()
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r6.<init>(r0)
            throw r6
        L4c:
            long r0 = r3.H()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd2.H():long");
    }

    @Override // defpackage.uk
    public final String I(Charset charset) {
        vt2 vt2Var = this.h;
        ik ikVar = this.i;
        ikVar.s(vt2Var);
        return ikVar.J(ikVar.i, charset);
    }

    public final long b(byte b, long j, long j2) {
        if (this.j) {
            w82.r("closed");
            return 0L;
        }
        if (0 > j2) {
            ya.k("fromIndex=0 toIndex=", j2);
            return 0L;
        }
        long j3 = 0;
        while (j3 < j2) {
            ik ikVar = this.i;
            byte b2 = b;
            long j4 = j2;
            long r = ikVar.r(b2, j3, j4);
            if (r == -1) {
                long j5 = ikVar.i;
                if (j5 >= j4 || this.h.read(ikVar, 8192L) == -1) {
                    break;
                }
                j3 = Math.max(j3, j5);
                b = b2;
                j2 = j4;
            } else {
                return r;
            }
        }
        return -1L;
    }

    @Override // defpackage.uk, defpackage.tk
    public final ik c() {
        return this.i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.h.close();
        this.i.b();
    }

    @Override // defpackage.uk
    public final InputStream e() {
        return new gk(this, 1);
    }

    @Override // defpackage.uk
    public final nl i(long j) {
        A(j);
        return this.i.i(j);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.j;
    }

    public final int j() {
        A(4L);
        int readInt = this.i.readInt();
        return ((readInt & 255) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    @Override // defpackage.uk
    public final boolean l(long j) {
        ik ikVar;
        if (j < 0) {
            ya.k("byteCount < 0: ", j);
            return false;
        }
        if (this.j) {
            w82.r("closed");
            return false;
        }
        do {
            ikVar = this.i;
            if (ikVar.i >= j) {
                return true;
            }
        } while (this.h.read(ikVar, 8192L) != -1);
        return false;
    }

    @Override // defpackage.uk
    public final String o() {
        return v(Long.MAX_VALUE);
    }

    @Override // defpackage.uk
    public final byte[] p() {
        vt2 vt2Var = this.h;
        ik ikVar = this.i;
        ikVar.s(vt2Var);
        return ikVar.y(ikVar.i);
    }

    @Override // defpackage.uk
    public final boolean q() {
        if (this.j) {
            w82.r("closed");
            return false;
        }
        ik ikVar = this.i;
        return ikVar.q() && this.h.read(ikVar, 8192L) == -1;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        ik ikVar = this.i;
        if (ikVar.i == 0 && this.h.read(ikVar, 8192L) == -1) {
            return -1;
        }
        return ikVar.read(byteBuffer);
    }

    @Override // defpackage.vt2
    public final long read(ik ikVar, long j) {
        ikVar.getClass();
        if (j < 0) {
            ya.k("byteCount < 0: ", j);
            return 0L;
        }
        if (this.j) {
            w82.r("closed");
            return 0L;
        }
        ik ikVar2 = this.i;
        if (ikVar2.i == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.h.read(ikVar2, 8192L) == -1) {
                return -1L;
            }
        }
        return ikVar2.read(ikVar, Math.min(j, ikVar2.i));
    }

    @Override // defpackage.uk
    public final byte readByte() {
        A(1L);
        return this.i.readByte();
    }

    @Override // defpackage.uk
    public final void readFully(byte[] bArr) {
        ik ikVar = this.i;
        bArr.getClass();
        try {
            A(bArr.length);
            ikVar.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = ikVar.i;
                if (j <= 0) {
                    throw e;
                }
                int read = ikVar.read(bArr, i, (int) j);
                if (read == -1) {
                    throw new AssertionError();
                }
                i += read;
            }
        }
    }

    @Override // defpackage.uk
    public final int readInt() {
        A(4L);
        return this.i.readInt();
    }

    @Override // defpackage.uk
    public final long readLong() {
        A(8L);
        return this.i.readLong();
    }

    @Override // defpackage.uk
    public final short readShort() {
        A(2L);
        return this.i.readShort();
    }

    @Override // defpackage.uk
    public final void skip(long j) {
        if (this.j) {
            w82.r("closed");
            return;
        }
        while (j > 0) {
            ik ikVar = this.i;
            if (ikVar.i == 0 && this.h.read(ikVar, 8192L) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j, ikVar.i);
            ikVar.skip(min);
            j -= min;
        }
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        return this.h.timeout();
    }

    public final String toString() {
        return "buffer(" + this.h + ')';
    }

    @Override // defpackage.uk
    public final String v(long j) {
        if (j < 0) {
            ya.k("limit < 0: ", j);
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long b = b((byte) 10, 0L, j2);
        ik ikVar = this.i;
        if (b != -1) {
            return b.c(ikVar, b);
        }
        if (j2 < Long.MAX_VALUE && l(j2) && ikVar.n(j2 - 1) == 13 && l(j2 + 1) && ikVar.n(j2) == 10) {
            return b.c(ikVar, j2);
        }
        ik ikVar2 = new ik();
        ikVar.m(ikVar2, 0L, Math.min(32L, ikVar.i));
        throw new EOFException("\\n not found: limit=" + Math.min(ikVar.i, j) + " content=" + ikVar2.i(ikVar2.i).d() + (char) 8230);
    }

    @Override // defpackage.uk
    public final int x(bv1 bv1Var) {
        bv1Var.getClass();
        if (this.j) {
            w82.r("closed");
            return 0;
        }
        while (true) {
            ik ikVar = this.i;
            int d = b.d(ikVar, bv1Var, true);
            if (d != -2) {
                if (d != -1) {
                    ikVar.skip(bv1Var.h[d].c());
                    return d;
                }
            } else if (this.h.read(ikVar, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }
}
