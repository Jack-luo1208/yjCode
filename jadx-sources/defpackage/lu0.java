package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lu0 implements vt2 {
    public byte h;
    public final rd2 i;
    public final Inflater j;
    public final yz0 k;
    public final CRC32 l;

    public lu0(vt2 vt2Var) {
        vt2Var.getClass();
        rd2 rd2Var = new rd2(vt2Var);
        this.i = rd2Var;
        Inflater inflater = new Inflater(true);
        this.j = inflater;
        this.k = new yz0(rd2Var, inflater);
        this.l = new CRC32();
    }

    public static void b(int i, int i2, String str) {
        if (i2 == i) {
            return;
        }
        throw new IOException(str + ": actual 0x" + yx2.Q0(8, f00.i0(i2)) + " != expected 0x" + yx2.Q0(8, f00.i0(i)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.k.close();
    }

    public final void j(ik ikVar, long j, long j2) {
        np2 np2Var = ikVar.h;
        np2Var.getClass();
        while (true) {
            int i = np2Var.c;
            int i2 = np2Var.b;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            np2Var = np2Var.f;
            np2Var.getClass();
        }
        while (j2 > 0) {
            int min = (int) Math.min(np2Var.c - r6, j2);
            this.l.update(np2Var.a, (int) (np2Var.b + j), min);
            j2 -= min;
            np2Var = np2Var.f;
            np2Var.getClass();
            j = 0;
        }
    }

    @Override // defpackage.vt2
    public final long read(ik ikVar, long j) {
        long j2;
        lu0 lu0Var = this;
        ikVar.getClass();
        byte b = lu0Var.h;
        CRC32 crc32 = lu0Var.l;
        rd2 rd2Var = lu0Var.i;
        if (b == 0) {
            rd2Var.A(10L);
            ik ikVar2 = rd2Var.i;
            byte n = ikVar2.n(3L);
            boolean z = ((n >> 1) & 1) == 1;
            if (z) {
                lu0Var.j(ikVar2, 0L, 10L);
            }
            b(8075, rd2Var.readShort(), "ID1ID2");
            rd2Var.skip(8L);
            if (((n >> 2) & 1) == 1) {
                rd2Var.A(2L);
                if (z) {
                    j(ikVar2, 0L, 2L);
                }
                short readShort = ikVar2.readShort();
                long j3 = ((short) (((readShort & 255) << 8) | ((readShort & 65280) >>> 8))) & 65535;
                rd2Var.A(j3);
                if (z) {
                    j(ikVar2, 0L, j3);
                }
                rd2Var.skip(j3);
            }
            if (((n >> 3) & 1) == 1) {
                long b2 = rd2Var.b((byte) 0, 0L, Long.MAX_VALUE);
                if (b2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    j2 = 2;
                    j(ikVar2, 0L, b2 + 1);
                } else {
                    j2 = 2;
                }
                rd2Var.skip(b2 + 1);
            } else {
                j2 = 2;
            }
            if (((n >> 4) & 1) == 1) {
                long j4 = j2;
                long b3 = rd2Var.b((byte) 0, 0L, Long.MAX_VALUE);
                if (b3 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    j2 = j4;
                    lu0Var = this;
                    lu0Var.j(ikVar2, 0L, b3 + 1);
                } else {
                    lu0Var = this;
                    j2 = j4;
                }
                rd2Var.skip(b3 + 1);
            } else {
                lu0Var = this;
            }
            if (z) {
                rd2Var.A(j2);
                short readShort2 = ikVar2.readShort();
                b((short) (((readShort2 & 255) << 8) | ((readShort2 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            lu0Var.h = (byte) 1;
        }
        if (lu0Var.h == 1) {
            long j5 = ikVar.i;
            long read = lu0Var.k.read(ikVar, 8192L);
            if (read != -1) {
                lu0Var.j(ikVar, j5, read);
                return read;
            }
            lu0Var.h = (byte) 2;
        }
        if (lu0Var.h == 2) {
            b(rd2Var.j(), (int) crc32.getValue(), "CRC");
            b(rd2Var.j(), (int) lu0Var.j.getBytesWritten(), "ISIZE");
            lu0Var.h = (byte) 3;
            if (!rd2Var.q()) {
                ya.t("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        return this.i.h.timeout();
    }
}
