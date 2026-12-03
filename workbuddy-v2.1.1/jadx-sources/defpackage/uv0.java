package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uv0 extends sv0 {
    public long k;
    public boolean l;
    public final sw0 m;
    public final /* synthetic */ xv0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv0(xv0 xv0Var, sw0 sw0Var) {
        super(xv0Var);
        sw0Var.getClass();
        this.n = xv0Var;
        this.m = sw0Var;
        this.k = -1L;
        this.l = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.i) {
            return;
        }
        if (this.l) {
            byte[] bArr = ka3.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                z = ka3.t(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                ((yd2) this.n.f).k();
                b();
            }
        }
        this.i = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a4, code lost:
    
        if (r9.l == false) goto L29;
     */
    @Override // defpackage.sv0, defpackage.vt2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long read(defpackage.ik r10, long r11) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv0.read(ik, long):long");
    }
}
