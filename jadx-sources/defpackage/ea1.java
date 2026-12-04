package defpackage;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public final class ea1 implements jr0 {
    public final /* synthetic */ int h;
    public final fa1 i;

    public /* synthetic */ ea1(fa1 fa1Var, int i) {
        this.h = i;
        this.i = fa1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        fa1 fa1Var = this.i;
        switch (i) {
            case 0:
                return fa1Var.a(fa1Var.h);
            default:
                zg2 zg2Var = fa1Var.i;
                Type type = zg2Var != null ? (Type) zg2Var.invoke() : null;
                type.getClass();
                return tf2.c(type);
        }
    }
}
