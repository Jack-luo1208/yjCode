package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ef0 extends to0 {
    public boolean h;
    public long i;
    public boolean j;
    public final long k;
    public final /* synthetic */ c5 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef0(c5 c5Var, rs2 rs2Var, long j) {
        super(rs2Var);
        rs2Var.getClass();
        this.l = c5Var;
        this.k = j;
    }

    public final IOException b(IOException iOException) {
        if (this.h) {
            return iOException;
        }
        this.h = true;
        return this.l.j(false, true, iOException);
    }

    @Override // defpackage.to0, defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.j) {
            return;
        }
        this.j = true;
        long j = this.k;
        if (j != -1 && this.i != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            b(null);
        } catch (IOException e) {
            throw b(e);
        }
    }

    @Override // defpackage.to0, defpackage.rs2, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e) {
            throw b(e);
        }
    }

    @Override // defpackage.to0, defpackage.rs2
    public final void write(ik ikVar, long j) {
        ikVar.getClass();
        if (this.j) {
            w82.r("closed");
            return;
        }
        long j2 = this.k;
        if (j2 == -1 || this.i + j <= j2) {
            try {
                super.write(ikVar, j);
                this.i += j;
                return;
            } catch (IOException e) {
                throw b(e);
            }
        }
        throw new ProtocolException("expected " + j2 + " bytes but received " + (this.i + j));
    }
}
