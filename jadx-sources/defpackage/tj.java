package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tj extends p30 {
    public final tf c;
    public final /* synthetic */ x23 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tj(x23 x23Var, lf lfVar, tf tfVar) {
        super(lfVar);
        this.d = x23Var;
        this.c = tfVar;
    }

    @Override // defpackage.p30, defpackage.lf
    public final void d(Throwable th) {
        ((d33) this.d.c).b(this.b, this.c);
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        ed0 ed0Var = (ed0) obj;
        tf tfVar = this.c;
        xy0 xy0Var = tfVar.a;
        boolean z = (i & 1) == 1;
        boolean K = tx2.K(ed0Var, xy0Var.h);
        lf lfVar = this.b;
        if (ed0Var != null && K) {
            if (z && K) {
                lfVar.e(i, ed0Var);
            } else {
                lfVar.e(i & (-2), ed0Var);
            }
        }
        if (!z || K || xy0Var.a()) {
            return;
        }
        ed0.j(ed0Var);
        ((d33) this.d.c).b(lfVar, tfVar);
    }
}
