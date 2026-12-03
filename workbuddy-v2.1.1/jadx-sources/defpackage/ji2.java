package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ji2 implements oz1 {
    public final Executor a;
    public final jp0 b;
    public final oz1 c;
    public final boolean d;
    public final ez0 e;

    public ji2(Executor executor, jp0 jp0Var, oz1 oz1Var, boolean z, ez0 ez0Var) {
        executor.getClass();
        this.a = executor;
        jp0Var.getClass();
        this.b = jp0Var;
        this.c = oz1Var;
        ez0Var.getClass();
        this.e = ez0Var;
        this.d = z;
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        this.c.b(new ii2(this, lfVar, tfVar, this.d, this.e), tfVar);
    }
}
