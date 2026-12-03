package defpackage;

import java.util.Map;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xk implements l6 {
    public final vc1 a;
    public final xo0 b;
    public final Map c;
    public final Lazy d;

    public xk(vc1 vc1Var, xo0 xo0Var, Map map) {
        vc1Var.getClass();
        xo0Var.getClass();
        this.a = vc1Var;
        this.b = xo0Var;
        this.c = map;
        this.d = n20.N(xe1.i, new y0(4, this));
    }

    @Override // defpackage.l6
    public final xt2 d() {
        return xt2.f;
    }

    @Override // defpackage.l6
    public final xo0 e() {
        return this.b;
    }

    @Override // defpackage.l6
    public final Map f() {
        return this.c;
    }

    @Override // defpackage.l6
    public final ed1 getType() {
        Object value = this.d.getValue();
        value.getClass();
        return (ed1) value;
    }
}
