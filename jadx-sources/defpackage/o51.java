package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class o51 implements jr0 {
    public final /* synthetic */ int h;
    public final q51 i;

    public /* synthetic */ o51(q51 q51Var, int i) {
        this.h = i;
        this.i = q51Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        q51 q51Var = this.i;
        switch (i) {
            case 0:
                List w = zk2.w(t6.a(q51Var.h.k, "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", "", "WARNING"));
                return w.isEmpty() ? js1.j : new y6(0, w);
            default:
                return q51Var.h.k.e();
        }
    }
}
