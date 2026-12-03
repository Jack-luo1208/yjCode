package defpackage;

import java.lang.reflect.Array;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fa1 implements da1 {
    public static final /* synthetic */ v91[] l;
    public final ed1 h;
    public final zg2 i;
    public final zg2 j;
    public final zg2 k;

    static {
        v02 v02Var = new v02(fa1.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0);
        bh2 bh2Var = ah2.a;
        l = new v91[]{bh2Var.f(v02Var), st2.c(fa1.class, "arguments", "getArguments()Ljava/util/List;", 0, bh2Var)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fa1(ed1 ed1Var, jr0 jr0Var) {
        ed1Var.getClass();
        this.h = ed1Var;
        zg2 zg2Var = jr0Var instanceof zg2 ? (zg2) jr0Var : null;
        this.i = zg2Var == null ? jr0Var != null ? a21.L(null, jr0Var) : null : zg2Var;
        this.j = a21.L(null, new ea1(this, 0));
        this.k = a21.L(null, new d1(this, jr0Var, 13, 0 == true ? 1 : 0));
    }

    public final b81 a(ed1 ed1Var) {
        ed1 b;
        cr c = ed1Var.h0().c();
        if (c instanceof rn1) {
            Class j = ma3.j((rn1) c);
            if (j != null) {
                if (!j.isArray()) {
                    if (u73.e(ed1Var)) {
                        return new w71(j);
                    }
                    Class cls = (Class) tf2.b.get(j);
                    if (cls != null) {
                        j = cls;
                    }
                    return new w71(j);
                }
                m73 m73Var = (m73) us.z0(ed1Var.d0());
                if (m73Var == null || (b = m73Var.b()) == null) {
                    return new w71(j);
                }
                b81 a = a(b);
                if (a != null) {
                    return new w71(Array.newInstance((Class<?>) pa3.F(wu1.w(a)), 0).getClass());
                }
                ka1.e("Cannot determine classifier for array element type: ", this);
                return null;
            }
        } else {
            if (c instanceof h73) {
                return new ga1(null, (h73) c);
            }
            if (c instanceof u50) {
                throw new iy("An operation is not implemented: Type alias classifiers are not yet supported");
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fa1)) {
            return false;
        }
        fa1 fa1Var = (fa1) obj;
        return a21.h(this.h, fa1Var.h) && a21.h(i(), fa1Var.i()) && g().equals(fa1Var.g());
    }

    @Override // defpackage.da1
    public final List g() {
        v91 v91Var = l[1];
        Object invoke = this.k.invoke();
        invoke.getClass();
        return (List) invoke;
    }

    @Override // defpackage.j71
    public final List getAnnotations() {
        throw null;
    }

    @Override // defpackage.da1
    public final boolean h() {
        return this.h.k0();
    }

    public final int hashCode() {
        int hashCode = this.h.hashCode() * 31;
        b81 i = i();
        return g().hashCode() + ((hashCode + (i != null ? i.hashCode() : 0)) * 31);
    }

    @Override // defpackage.da1
    public final b81 i() {
        v91 v91Var = l[0];
        return (b81) this.j.invoke();
    }

    public final String toString() {
        m40 m40Var = dh2.a;
        ed1 ed1Var = this.h;
        ed1Var.getClass();
        return dh2.a.W(ed1Var);
    }
}
