package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g33 extends p30 {
    public final tf c;
    public final int d;
    public final ki2 e;
    public final /* synthetic */ u3 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g33(u3 u3Var, lf lfVar, tf tfVar, int i) {
        super(lfVar);
        this.f = u3Var;
        this.c = tfVar;
        this.d = i;
        this.e = tfVar.a.h;
    }

    @Override // defpackage.p30, defpackage.lf
    public final void d(Throwable th) {
        int i = this.d + 1;
        tf tfVar = this.c;
        u3 u3Var = this.f;
        lf lfVar = this.b;
        if (u3Var.c(i, lfVar, tfVar)) {
            return;
        }
        lfVar.c(th);
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        ed0 ed0Var = (ed0) obj;
        lf lfVar = this.b;
        if (ed0Var != null && ((i & 1) != 1 || tx2.K(ed0Var, this.e))) {
            lfVar.e(i, ed0Var);
            return;
        }
        if ((i & 1) == 1) {
            ed0.j(ed0Var);
            if (this.f.c(this.d + 1, lfVar, this.c)) {
                return;
            }
            lfVar.e(1, null);
        }
    }
}
