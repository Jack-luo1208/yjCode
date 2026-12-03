package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x23 implements oz1 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ x23(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public x23(oz1 oz1Var, qs2 qs2Var) {
        this.a = 0;
        oz1Var.getClass();
        qs2Var.getClass();
        this.b = oz1Var;
        this.c = qs2Var;
    }

    @Override // defpackage.oz1
    public final void b(lf lfVar, tf tfVar) {
        switch (this.a) {
            case 0:
                lfVar.getClass();
                tfVar.getClass();
                ir0.d0();
                qz1 qz1Var = tfVar.c;
                Object obj = tfVar.l.t.j;
                dh1 dh1Var = new dh1(lfVar, qz1Var, tfVar, this);
                tfVar.a(new tw0(dh1Var, 4, this));
                qs2 qs2Var = (qs2) this.c;
                synchronized (qs2Var) {
                    ((Executor) qs2Var.h).execute(dh1Var);
                }
                return;
            case 1:
                ((ji2) this.b).b(new tj(this, lfVar, tfVar), tfVar);
                return;
            default:
                qz1 qz1Var2 = tfVar.c;
                xy0 xy0Var = tfVar.a;
                tfVar.j("local", "video");
                dh1 dh1Var2 = new dh1(this, lfVar, qz1Var2, tfVar, qz1Var2, tfVar, xy0Var);
                tfVar.a(new w00(5, dh1Var2));
                ((Executor) this.b).execute(dh1Var2);
                return;
        }
    }
}
