package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class lc extends bv {
    public final Function1 b;

    public lc(List list, Function1 function1) {
        super(list);
        this.b = function1;
    }

    @Override // defpackage.bv
    public final ed1 a(vn1 vn1Var) {
        cr c;
        vn1Var.getClass();
        ed1 ed1Var = (ed1) this.b.invoke(vn1Var);
        if (!vc1.y(ed1Var) && (((c = ed1Var.h0().c()) == null || vc1.r(c) == null) && !vc1.B(ed1Var, zw2.W.a) && !vc1.B(ed1Var, zw2.X.a) && !vc1.B(ed1Var, zw2.Y.a))) {
            vc1.B(ed1Var, zw2.Z.a);
        }
        return ed1Var;
    }
}
