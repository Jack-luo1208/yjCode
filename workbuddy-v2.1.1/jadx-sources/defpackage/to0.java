package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class to0 implements rs2 {
    private final rs2 delegate;

    public to0(rs2 rs2Var) {
        rs2Var.getClass();
        this.delegate = rs2Var;
    }

    /* renamed from: -deprecated_delegate, reason: not valid java name */
    public final rs2 m257deprecated_delegate() {
        return this.delegate;
    }

    @Override // defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final rs2 delegate() {
        return this.delegate;
    }

    @Override // defpackage.rs2, java.io.Flushable
    public void flush() {
        this.delegate.flush();
    }

    @Override // defpackage.rs2
    public k33 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // defpackage.rs2
    public void write(ik ikVar, long j) {
        ikVar.getClass();
        this.delegate.write(ikVar, j);
    }
}
