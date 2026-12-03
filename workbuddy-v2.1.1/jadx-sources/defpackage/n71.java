package defpackage;

/* loaded from: classes.dex */
public final class n71 implements jr0 {
    public final /* synthetic */ int h;
    public final int i;
    public final Object j;

    public /* synthetic */ n71(int i, int i2, Object obj) {
        this.h = i2;
        this.j = obj;
        this.i = i;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        int i2 = this.i;
        Object obj = this.j;
        switch (i) {
            case 0:
                Object obj2 = ((om) obj).f0().get(i2);
                obj2.getClass();
                return (nw1) obj2;
            default:
                r63 r63Var = (r63) obj;
                if (r63Var.c == null) {
                    r63Var.c = (da1) r63Var.b.invoke();
                }
                da1 da1Var = r63Var.c;
                da1Var.getClass();
                da1 da1Var2 = ((ja1) da1Var.g().get(i2)).b;
                if (da1Var2 != null) {
                    return da1Var2;
                }
                w82.r("Type argument is missing");
                return null;
        }
    }
}
