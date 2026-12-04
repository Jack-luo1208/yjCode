package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class cu0 extends tl1 {
    public static final /* synthetic */ v91[] d = {ah2.a.f(new v02(cu0.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};
    public final o b;
    public final qh1 c;

    public cu0(sh1 sh1Var, o oVar) {
        sh1Var.getClass();
        this.b = oVar;
        this.c = new qh1(sh1Var, new y0(14, this));
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        List list = (List) pa3.N(this.c, d[0]);
        if (list.isEmpty()) {
            return zc0.h;
        }
        dt2 dt2Var = new dt2();
        for (Object obj : list) {
            if ((obj instanceof gs2) && a21.h(((gs2) obj).getName(), gp1Var)) {
                dt2Var.add(obj);
            }
        }
        return dt2Var;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        List list = (List) pa3.N(this.c, d[0]);
        if (list.isEmpty()) {
            return zc0.h;
        }
        dt2 dt2Var = new dt2();
        for (Object obj : list) {
            if ((obj instanceof r02) && a21.h(((r02) obj).getName(), gp1Var)) {
                dt2Var.add(obj);
            }
        }
        return dt2Var;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        if (!j40Var.a(j40.n.b)) {
            return zc0.h;
        }
        return (List) pa3.N(this.c, d[0]);
    }

    public abstract List h();
}
