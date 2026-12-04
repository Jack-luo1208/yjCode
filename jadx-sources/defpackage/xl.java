package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xl extends to0 {
    public final /* synthetic */ c5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl(c5 c5Var, rs2 rs2Var) {
        super(rs2Var);
        this.h = c5Var;
    }

    @Override // defpackage.to0, defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (((yl) this.h.e)) {
            c5 c5Var = this.h;
            if (c5Var.a) {
                return;
            }
            c5Var.a = true;
            ((yl) c5Var.e).getClass();
            super.close();
            ((gr0) this.h.d).h();
        }
    }
}
