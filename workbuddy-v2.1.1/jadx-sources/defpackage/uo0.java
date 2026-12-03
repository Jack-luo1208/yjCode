package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class uo0 implements vt2 {
    public final vt2 h;

    public uo0(vt2 vt2Var) {
        vt2Var.getClass();
        this.h = vt2Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.h.close();
    }

    @Override // defpackage.vt2
    public long read(ik ikVar, long j) {
        ikVar.getClass();
        return this.h.read(ikVar, 8192L);
    }

    @Override // defpackage.vt2
    public final k33 timeout() {
        return this.h.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.h + ')';
    }
}
