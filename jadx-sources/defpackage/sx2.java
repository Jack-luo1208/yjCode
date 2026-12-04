package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sx2 extends tl1 {
    public static final /* synthetic */ v91[] f;
    public final g50 b;
    public final boolean c;
    public final qh1 d;
    public final qh1 e;

    static {
        v02 v02Var = new v02(sx2.class, "functions", "getFunctions()Ljava/util/List;", 0);
        bh2 bh2Var = ah2.a;
        f = new v91[]{bh2Var.f(v02Var), st2.c(sx2.class, "properties", "getProperties()Ljava/util/List;", 0, bh2Var)};
    }

    public sx2(sh1 sh1Var, g50 g50Var, boolean z) {
        sh1Var.getClass();
        this.b = g50Var;
        this.c = z;
        this.d = new qh1(sh1Var, new rx2(this, 0));
        this.e = new qh1(sh1Var, new rx2(this, 1));
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        return null;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        List list = (List) pa3.N(this.d, f[0]);
        dt2 dt2Var = new dt2();
        for (Object obj : list) {
            if (a21.h(((gs2) obj).getName(), gp1Var)) {
                dt2Var.add(obj);
            }
        }
        return dt2Var;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        List list = (List) pa3.N(this.e, f[1]);
        dt2 dt2Var = new dt2();
        for (Object obj : list) {
            if (a21.h(((r02) obj).getName(), gp1Var)) {
                dt2Var.add(obj);
            }
        }
        return dt2Var;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        v91[] v91VarArr = f;
        return us.u0((List) pa3.N(this.d, v91VarArr[0]), (List) pa3.N(this.e, v91VarArr[1]));
    }
}
