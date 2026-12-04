package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h91 implements j71 {
    public static final /* synthetic */ v91[] l;
    public final o71 h;
    public final int i;
    public final e91 j;
    public final zg2 k;

    static {
        v02 v02Var = new v02(h91.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0);
        bh2 bh2Var = ah2.a;
        l = new v91[]{bh2Var.f(v02Var), st2.c(h91.class, "annotations", "getAnnotations()Ljava/util/List;", 0, bh2Var)};
    }

    public h91(o71 o71Var, int i, e91 e91Var, jr0 jr0Var) {
        this.h = o71Var;
        this.i = i;
        this.j = e91Var;
        this.k = a21.L(null, jr0Var);
        a21.L(null, new f91(this, 0));
    }

    public final nw1 a() {
        v91 v91Var = l[0];
        Object invoke = this.k.invoke();
        invoke.getClass();
        return (nw1) invoke;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h91)) {
            return false;
        }
        h91 h91Var = (h91) obj;
        return this.h.equals(h91Var.h) && this.i == h91Var.i;
    }

    public final fa1 f() {
        ed1 type = a().getType();
        type.getClass();
        return new fa1(type, new f91(this, 1));
    }

    @Override // defpackage.j71
    public final List getAnnotations() {
        throw null;
    }

    public final String getName() {
        nw1 a = a();
        eb3 eb3Var = a instanceof eb3 ? (eb3) a : null;
        if (eb3Var != null && !eb3Var.i().F()) {
            gp1 name = eb3Var.getName();
            name.getClass();
            if (!name.i) {
                return name.b();
            }
        }
        return null;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + (this.h.hashCode() * 31);
    }

    public final boolean m() {
        nw1 a = a();
        eb3 eb3Var = a instanceof eb3 ? (eb3) a : null;
        if (eb3Var != null) {
            return t40.a(eb3Var);
        }
        return false;
    }

    public final boolean n() {
        nw1 a = a();
        return (a instanceof eb3) && ((eb3) a).q != null;
    }

    public final String toString() {
        String b;
        m40 m40Var = dh2.a;
        StringBuilder sb = new StringBuilder();
        int ordinal = this.j.ordinal();
        if (ordinal == 0) {
            sb.append("instance parameter");
        } else if (ordinal == 2) {
            sb.append("extension receiver parameter");
        } else {
            if (ordinal != 3) {
                ka1.a();
                return null;
            }
            sb.append("parameter #" + this.i + ' ' + getName());
        }
        sb.append(" of ");
        om r = this.h.r();
        if (r instanceof r02) {
            b = dh2.c((r02) r);
        } else {
            if (!(r instanceof ms0)) {
                ya.w("Illegal callable: ", r);
                return null;
            }
            b = dh2.b((ms0) r);
        }
        sb.append(b);
        return sb.toString();
    }
}
