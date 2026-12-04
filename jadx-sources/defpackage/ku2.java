package defpackage;

import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ku2 {
    public static final LinkedHashSet a;
    public static final lq b;

    static {
        List<xo0> P = vs.P(i51.a, i51.h, i51.i, i51.c, i51.d, i51.f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (xo0 xo0Var : P) {
            xo0Var.getClass();
            linkedHashSet.add(new lq(xo0Var.b(), xo0Var.a.f()));
        }
        a = linkedHashSet;
        xo0 xo0Var2 = i51.g;
        xo0Var2.getClass();
        b = new lq(xo0Var2.b(), xo0Var2.a.f());
    }
}
