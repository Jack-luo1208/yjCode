package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ej2 extends x41 {
    public final b51 o;

    public ej2(b51 b51Var) {
        this.o = b51Var;
    }

    @Override // defpackage.x41
    public final boolean r() {
        return false;
    }

    @Override // defpackage.x41
    public final void s(Throwable th) {
        Object x = q().x();
        boolean z = x instanceof vt;
        b51 b51Var = this.o;
        if (z) {
            b51Var.resumeWith(f73.q(((vt) x).a));
        } else {
            b51Var.resumeWith(bq1.R(x));
        }
    }
}
