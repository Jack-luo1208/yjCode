package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ff0 extends uo0 {
    public long i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final long m;
    public final /* synthetic */ c5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff0(c5 c5Var, vt2 vt2Var, long j) {
        super(vt2Var);
        vt2Var.getClass();
        this.n = c5Var;
        this.m = j;
        this.j = true;
        if (j == 0) {
            b(null);
        }
    }

    public final IOException b(IOException iOException) {
        if (this.k) {
            return iOException;
        }
        this.k = true;
        c5 c5Var = this.n;
        if (iOException == null && this.j) {
            this.j = false;
            c5Var.getClass();
        }
        return c5Var.j(true, false, iOException);
    }

    @Override // defpackage.uo0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.l) {
            return;
        }
        this.l = true;
        try {
            super.close();
            b(null);
        } catch (IOException e) {
            throw b(e);
        }
    }

    @Override // defpackage.uo0, defpackage.vt2
    public final long read(ik ikVar, long j) {
        ikVar.getClass();
        if (this.l) {
            w82.r("closed");
            return 0L;
        }
        try {
            long read = this.h.read(ikVar, 8192L);
            if (this.j) {
                this.j = false;
                this.n.getClass();
            }
            if (read == -1) {
                b(null);
                return -1L;
            }
            long j2 = this.i + read;
            long j3 = this.m;
            if (j3 == -1 || j2 <= j3) {
                this.i = j2;
                if (j2 == j3) {
                    b(null);
                }
                return read;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw b(e);
        }
    }
}
