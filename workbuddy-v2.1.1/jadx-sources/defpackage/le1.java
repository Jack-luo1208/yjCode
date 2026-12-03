package defpackage;

import java.util.Collection;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class le1 extends tx2 {
    public final /* synthetic */ rn1 o;
    public final /* synthetic */ Set p;
    public final /* synthetic */ Function1 q;

    public le1(rn1 rn1Var, Set set, Function1 function1) {
        this.o = rn1Var;
        this.p = set;
        this.q = function1;
    }

    @Override // defpackage.tx2
    public final /* bridge */ /* synthetic */ Object T() {
        return Unit.INSTANCE;
    }

    @Override // defpackage.tx2
    public final boolean l(Object obj) {
        rn1 rn1Var = (rn1) obj;
        rn1Var.getClass();
        if (rn1Var == this.o) {
            return true;
        }
        sl1 h0 = rn1Var.h0();
        h0.getClass();
        if (!(h0 instanceof ne1)) {
            return true;
        }
        this.p.addAll((Collection) this.q.invoke(h0));
        return false;
    }
}
