package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w70 extends uo0 {
    public boolean i;
    public final /* synthetic */ x70 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w70(x70 x70Var, jd jdVar) {
        super(jdVar);
        this.j = x70Var;
    }

    @Override // defpackage.uo0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        if (this.i) {
            return;
        }
        this.i = true;
        synchronized (this.j.j) {
            x70 x70Var = this.j;
            int i = x70Var.g - 1;
            x70Var.g = i;
            if (i == 0 && x70Var.e) {
                x70Var.j.M(x70Var);
            }
        }
    }
}
