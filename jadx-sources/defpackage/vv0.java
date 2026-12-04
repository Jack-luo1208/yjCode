package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vv0 extends sv0 {
    public long k;
    public final /* synthetic */ xv0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv0(xv0 xv0Var, long j) {
        super(xv0Var);
        this.l = xv0Var;
        this.k = j;
        if (j == 0) {
            b();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.i) {
            return;
        }
        if (this.k != 0) {
            byte[] bArr = ka3.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                z = ka3.t(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                ((yd2) this.l.f).k();
                b();
            }
        }
        this.i = true;
    }

    @Override // defpackage.sv0, defpackage.vt2
    public final long read(ik ikVar, long j) {
        ikVar.getClass();
        if (this.i) {
            w82.r("closed");
            return 0L;
        }
        long j2 = this.k;
        if (j2 == 0) {
            return -1L;
        }
        long read = super.read(ikVar, Math.min(j2, 8192L));
        if (read == -1) {
            ((yd2) this.l.f).k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
        long j3 = this.k - read;
        this.k = j3;
        if (j3 == 0) {
            b();
        }
        return read;
    }
}
