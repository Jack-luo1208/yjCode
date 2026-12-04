package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ce0 implements sl1 {
    public final String b;

    public ce0(de0 de0Var, String... strArr) {
        String str = de0Var.h;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        this.b = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
    }

    @Override // defpackage.sl1
    public cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        return new vd0(gp1.g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{gp1Var}, 1))));
    }

    @Override // defpackage.sl1
    public Set d() {
        return dd0.h;
    }

    @Override // defpackage.sl1
    public Set e() {
        return dd0.h;
    }

    @Override // defpackage.sl1
    public Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        return zc0.h;
    }

    @Override // defpackage.sl1
    public Set g() {
        return dd0.h;
    }

    @Override // defpackage.sl1
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        vd0 vd0Var = he0.c;
        vd0Var.getClass();
        xd0 xd0Var = new xd0(vd0Var, null, js1.j, gp1.g("<Error function>"), 1, xt2.f);
        ee0 c = he0.c(ge0.l, new String[0]);
        pn1 pn1Var = pn1.k;
        u40 u40Var = v40.e;
        zc0 zc0Var = zc0.h;
        xd0Var.N0(null, null, zc0Var, zc0Var, zc0Var, c, pn1Var, u40Var);
        return f73.W(xd0Var);
    }

    @Override // defpackage.sl1
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        return he0.f;
    }

    public String toString() {
        return st2.n(new StringBuilder("ErrorScope{"), this.b, '}');
    }
}
