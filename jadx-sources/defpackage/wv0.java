package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wv0 extends sv0 {
    public boolean k;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.i) {
            return;
        }
        if (!this.k) {
            b();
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
        if (this.k) {
            return -1L;
        }
        long read = super.read(ikVar, 8192L);
        if (read != -1) {
            return read;
        }
        this.k = true;
        b();
        return -1L;
    }
}
