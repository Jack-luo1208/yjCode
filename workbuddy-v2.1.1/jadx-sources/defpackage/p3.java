package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p3 implements yt1 {
    public final /* synthetic */ sn a;
    public final /* synthetic */ q3 b;
    public final /* synthetic */ q3 c;
    public final /* synthetic */ oc0 d;
    public final /* synthetic */ ya e;

    public p3(sn snVar, q3 q3Var, q3 q3Var2, oc0 oc0Var, ya yaVar) {
        this.a = snVar;
        this.b = q3Var;
        this.c = q3Var2;
        this.d = oc0Var;
        this.e = yaVar;
    }

    @Override // defpackage.yt1
    public final void a(x7 x7Var) {
        Object cj2Var;
        sn snVar = this.a;
        if (snVar.t() instanceof ts1) {
            this.b.h(this);
            try {
                q3 q3Var = this.c;
                cj2Var = q3Var.h.f("AppContext_rq#" + q3Var.i.getAndIncrement(), x7Var, this.d, this.e);
            } catch (Throwable th) {
                cj2Var = new cj2(th);
            }
            snVar.resumeWith(cj2Var);
        }
    }
}
