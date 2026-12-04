package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dm implements vt2 {
    public boolean h;
    public final /* synthetic */ uk i;
    public final /* synthetic */ c5 j;
    public final /* synthetic */ qd2 k;

    public dm(uk ukVar, c5 c5Var, qd2 qd2Var) {
        this.i = ukVar;
        this.j = c5Var;
        this.k = qd2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (!this.h) {
            byte[] bArr = ka3.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                z = ka3.t(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                this.h = true;
                this.j.h();
            }
        }
        this.i.close();
    }

    @Override // defpackage.vt2
    public final long read(ik ikVar, long j) {
        ikVar.getClass();
        try {
            long read = this.i.read(ikVar, 8192L);
            qd2 qd2Var = this.k;
            if (read != -1) {
                ikVar.m(qd2Var.i, ikVar.i - read, read);
                qd2Var.t();
                return read;
            }
            if (!this.h) {
                this.h = true;
                qd2Var.close();
            }
            return -1L;
        } catch (IOException e) {
            if (this.h) {
                throw e;
            }
            this.h = true;
            this.j.h();
            throw e;
        }
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        return this.i.timeout();
    }
}
