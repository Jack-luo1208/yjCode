package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class a30 extends o0 {
    public final Object i;
    public final boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a30(du2 du2Var, boolean z, boolean z2) {
        super(du2Var);
        Object obj;
        Boolean bool;
        Boolean bool2;
        dp0 dp0Var = du2Var.c;
        int i = du2Var.a;
        Object obj2 = dp0.d0;
        Object obj3 = null;
        if (i == 2) {
            if (z) {
                cp0 cp0Var = dp0Var.R;
                if (cp0Var != null) {
                    obj = cp0Var.j;
                    if (obj == obj2) {
                        if (cp0Var != null) {
                            obj3 = cp0Var.i;
                        }
                    }
                    obj3 = obj;
                }
            } else {
                cp0 cp0Var2 = dp0Var.R;
                if (cp0Var2 != null) {
                    obj3 = cp0Var2.g;
                }
            }
        } else if (z) {
            cp0 cp0Var3 = dp0Var.R;
            if (cp0Var3 != null) {
                obj = cp0Var3.h;
                if (obj == obj2) {
                    if (cp0Var3 != null) {
                        obj3 = cp0Var3.g;
                    }
                }
                obj3 = obj;
            }
        } else {
            cp0 cp0Var4 = dp0Var.R;
            if (cp0Var4 != null) {
                obj3 = cp0Var4.i;
            }
        }
        this.i = obj3;
        boolean z3 = true;
        if (i == 2) {
            if (z) {
                cp0 cp0Var5 = dp0Var.R;
                if (cp0Var5 != null && (bool2 = cp0Var5.l) != null) {
                    z3 = bool2.booleanValue();
                }
            } else {
                cp0 cp0Var6 = dp0Var.R;
                if (cp0Var6 != null && (bool = cp0Var6.m) != null) {
                    z3 = bool.booleanValue();
                }
            }
        }
        this.j = z3;
        if (z2) {
            if (z) {
                cp0 cp0Var7 = dp0Var.R;
            } else {
                dp0Var.getClass();
            }
        }
    }
}
