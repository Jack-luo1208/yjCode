package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class x40 implements w6 {
    public static final /* synthetic */ v91[] i = {ah2.a.f(new v02(x40.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};
    public final qh1 h;

    public x40(sh1 sh1Var, jr0 jr0Var) {
        sh1Var.getClass();
        this.h = new qh1(sh1Var, jr0Var);
    }

    @Override // defpackage.w6
    public final boolean b(xo0 xo0Var) {
        return a21.F(this, xo0Var);
    }

    @Override // defpackage.w6
    public final l6 i(xo0 xo0Var) {
        return a21.u(this, xo0Var);
    }

    @Override // defpackage.w6
    public boolean isEmpty() {
        return ((List) pa3.N(this.h, i[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ((List) pa3.N(this.h, i[0])).iterator();
    }
}
