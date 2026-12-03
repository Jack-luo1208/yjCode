package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w extends of {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ y c;

    public w(y yVar, String str, boolean z) {
        this.c = yVar;
        this.a = str;
        this.b = z;
    }

    @Override // defpackage.of, defpackage.uz
    public final void a(sz szVar) {
        nt0 nt0Var;
        v vVar = (v) szVar;
        boolean g = vVar.g();
        float e = vVar.e();
        String str = this.a;
        y yVar = this.c;
        if (!yVar.g(str, vVar)) {
            yVar.h("ignore_old_datasource @ onProgress", null);
            vVar.close();
        } else {
            if (g || (nt0Var = yVar.f) == null) {
                return;
            }
            fh0 fh0Var = nt0Var.e;
            if (fh0Var.c(3) == null) {
                return;
            }
            fh0Var.y++;
            nt0Var.i(e);
            fh0Var.a();
        }
    }

    @Override // defpackage.of
    public final void e(sz szVar) {
        v vVar = (v) szVar;
        this.c.k(this.a, vVar, vVar.d(), true);
    }

    @Override // defpackage.of
    public final void f(v vVar) {
        boolean g = vVar.g();
        float e = vVar.e();
        Object a = vVar.a();
        y yVar = this.c;
        if (a != null) {
            yVar.l(this.a, vVar, a, e, g, this.b, false);
        } else if (g) {
            yVar.k(this.a, vVar, new NullPointerException(), true);
        }
    }
}
