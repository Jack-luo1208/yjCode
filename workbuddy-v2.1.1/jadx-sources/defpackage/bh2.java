package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class bh2 {
    public k81 a(qs0 qs0Var) {
        return qs0Var;
    }

    public p71 b(Class cls) {
        return new rq(cls);
    }

    public e81 c(Class cls) {
        return new dw1(cls);
    }

    public s81 d(cp1 cp1Var) {
        return cp1Var;
    }

    public k91 e(th1 th1Var) {
        return th1Var;
    }

    public o91 f(v02 v02Var) {
        return v02Var;
    }

    public String g(gs0 gs0Var) {
        String obj = gs0Var.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    public String h(md1 md1Var) {
        return g(md1Var);
    }

    public da1 i(p71 p71Var, List list, boolean z) {
        return new n73(p71Var, list, z);
    }
}
