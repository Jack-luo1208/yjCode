package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yz0 implements vt2 {
    public final rd2 h;
    public final Inflater i;
    public int j;
    public boolean k;

    public yz0(rd2 rd2Var, Inflater inflater) {
        this.h = rd2Var;
        this.i = inflater;
    }

    public final long b(ik ikVar, long j) {
        Inflater inflater = this.i;
        ikVar.getClass();
        if (j < 0) {
            ya.k("byteCount < 0: ", j);
            return 0L;
        }
        if (this.k) {
            w82.r("closed");
            return 0L;
        }
        if (j != 0) {
            try {
                np2 M = ikVar.M(1);
                int min = (int) Math.min(j, 8192 - M.c);
                boolean needsInput = inflater.needsInput();
                rd2 rd2Var = this.h;
                if (needsInput && !rd2Var.q()) {
                    np2 np2Var = rd2Var.i.h;
                    np2Var.getClass();
                    int i = np2Var.c;
                    int i2 = np2Var.b;
                    int i3 = i - i2;
                    this.j = i3;
                    inflater.setInput(np2Var.a, i2, i3);
                }
                int inflate = inflater.inflate(M.a, M.c, min);
                int i4 = this.j;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.j -= remaining;
                    rd2Var.skip(remaining);
                }
                if (inflate > 0) {
                    M.c += inflate;
                    long j2 = inflate;
                    ikVar.i += j2;
                    return j2;
                }
                if (M.b == M.c) {
                    ikVar.h = M.a();
                    pp2.a(M);
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.k) {
            return;
        }
        this.i.end();
        this.k = true;
        this.h.close();
    }

    @Override // defpackage.vt2
    public final long read(ik ikVar, long j) {
        ikVar.getClass();
        do {
            long b = b(ikVar, 8192L);
            if (b > 0) {
                return b;
            }
            Inflater inflater = this.i;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.h.q());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        return this.h.h.timeout();
    }
}
