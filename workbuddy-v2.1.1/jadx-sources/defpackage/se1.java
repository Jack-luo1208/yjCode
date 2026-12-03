package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class se1 implements sl1 {
    public final /* synthetic */ int b = 0;
    public final Object c;

    public se1(sh1 sh1Var, jr0 jr0Var) {
        sh1Var.getClass();
        this.c = new qh1(sh1Var, new m50(jr0Var, 1));
    }

    public se1(sl1 sl1Var) {
        this.c = sl1Var;
    }

    @Override // defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        return l().a(gp1Var, hs1Var);
    }

    @Override // defpackage.sl1
    public Collection b(gp1 gp1Var, hs1 hs1Var) {
        switch (this.b) {
            case 1:
                gp1Var.getClass();
                return m83.Y(j(gp1Var, hs1Var), y63.i);
            default:
                return j(gp1Var, hs1Var);
        }
    }

    @Override // defpackage.sl1
    public Collection c(gp1 gp1Var, hs1 hs1Var) {
        switch (this.b) {
            case 1:
                gp1Var.getClass();
                return m83.Y(k(gp1Var, hs1Var), y63.j);
            default:
                return k(gp1Var, hs1Var);
        }
    }

    @Override // defpackage.sl1
    public final Set d() {
        return l().d();
    }

    @Override // defpackage.sl1
    public final Set e() {
        return l().e();
    }

    @Override // defpackage.sl1
    public Collection f(j40 j40Var, Function1 function1) {
        switch (this.b) {
            case 1:
                j40Var.getClass();
                Collection i = i(j40Var, function1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : i) {
                    if (((k00) obj) instanceof mm) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                return us.u0(m83.Y(arrayList, y63.k), arrayList2);
            default:
                return i(j40Var, function1);
        }
    }

    @Override // defpackage.sl1
    public final Set g() {
        return l().g();
    }

    public final sl1 h() {
        if (!(l() instanceof se1)) {
            return l();
        }
        sl1 l = l();
        l.getClass();
        return ((se1) l).h();
    }

    public final Collection i(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        return l().f(j40Var, function1);
    }

    public final Collection j(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        return l().b(gp1Var, hs1Var);
    }

    public final Collection k(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        return l().c(gp1Var, hs1Var);
    }

    public final sl1 l() {
        switch (this.b) {
            case 0:
                return (sl1) ((qh1) this.c).invoke();
            default:
                return (sl1) this.c;
        }
    }
}
