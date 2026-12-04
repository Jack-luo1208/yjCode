package defpackage;

import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nz extends tx2 {
    public final /* synthetic */ int o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Serializable q;

    public /* synthetic */ nz(Object obj, Serializable serializable, int i) {
        this.o = i;
        this.p = obj;
        this.q = serializable;
    }

    public nz(qf2 qf2Var, Function1 function1) {
        this.o = 1;
        this.q = qf2Var;
        this.p = function1;
    }

    @Override // defpackage.tx2
    public final Object T() {
        int i = this.o;
        Object obj = this.q;
        switch (i) {
            case 0:
                return Boolean.valueOf(((boolean[]) obj)[0]);
            case 1:
                return (om) ((qf2) obj).h;
            default:
                p51 p51Var = (p51) ((qf2) obj).h;
                return p51Var == null ? p51.k : p51Var;
        }
    }

    @Override // defpackage.tx2
    public void j(Object obj) {
        switch (this.o) {
            case 1:
                om omVar = (om) obj;
                omVar.getClass();
                qf2 qf2Var = (qf2) this.q;
                if (qf2Var.h == null && ((Boolean) ((Function1) this.p).invoke(omVar)).booleanValue()) {
                    qf2Var.h = omVar;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.tx2
    public final boolean l(Object obj) {
        int i = this.o;
        Object obj2 = this.p;
        Object obj3 = this.q;
        switch (i) {
            case 0:
                boolean[] zArr = (boolean[]) obj3;
                if (((Boolean) ((Function1) obj2).invoke(obj)).booleanValue()) {
                    zArr[0] = true;
                }
                break;
            case 1:
                ((om) obj).getClass();
                if (((qf2) obj3).h == null) {
                    break;
                }
                break;
            default:
                rn1 rn1Var = (rn1) obj;
                qf2 qf2Var = (qf2) obj3;
                rn1Var.getClass();
                String str = (String) obj2;
                String str2 = g41.a;
                lq g = g41.g(t40.g(rn1Var).a);
                String str3 = (g != null ? v51.e(g) : f00.p(rn1Var, ls1.r)) + '.' + str;
                if (t51.b.contains(str3)) {
                    qf2Var.h = p51.h;
                } else if (t51.d.contains(str3)) {
                    qf2Var.h = p51.i;
                } else if (t51.c.contains(str3)) {
                    qf2Var.h = p51.j;
                } else if (t51.a.contains(str3)) {
                    qf2Var.h = p51.l;
                }
                if (qf2Var.h == null) {
                    break;
                }
                break;
        }
        return true;
    }
}
