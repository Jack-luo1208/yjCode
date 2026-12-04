package defpackage;

import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n3 implements yt1 {
    public final /* synthetic */ sn a;
    public final /* synthetic */ y7 b;
    public final /* synthetic */ q3 c;

    public n3(sn snVar, y7 y7Var, q3 q3Var) {
        this.a = snVar;
        this.b = y7Var;
        this.c = q3Var;
    }

    @Override // defpackage.yt1
    public final void a(x7 x7Var) {
        Object cj2Var;
        sn snVar = this.a;
        if (snVar.t() instanceof ts1) {
            this.b.h(this);
            try {
                this.c.h.g(x7Var);
                cj2Var = Unit.INSTANCE;
            } catch (Throwable th) {
                cj2Var = new cj2(th);
            }
            snVar.resumeWith(cj2Var);
        }
    }
}
