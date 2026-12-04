package defpackage;

import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class dh2 {
    public static final m40 a = m40.c;

    public static void a(om omVar, StringBuilder sb) {
        pd1 g = ma3.g(omVar);
        pd1 z = omVar.z();
        m40 m40Var = a;
        if (g != null) {
            sb.append(m40Var.W(g.getType()));
            sb.append(".");
        }
        boolean z2 = (g == null || z == null) ? false : true;
        if (z2) {
            sb.append("(");
        }
        if (z != null) {
            sb.append(m40Var.W(z.getType()));
            sb.append(".");
        }
        if (z2) {
            sb.append(")");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String b(ms0 ms0Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("fun ");
        a(ms0Var, sb);
        gp1 name = ((l00) ms0Var).getName();
        name.getClass();
        m40 m40Var = a;
        sb.append(m40Var.O(name, true));
        List f0 = ms0Var.f0();
        f0.getClass();
        us.n0(f0, sb, ", ", "(", ")", cb1.y, 48);
        sb.append(": ");
        ed1 returnType = ms0Var.getReturnType();
        returnType.getClass();
        sb.append(m40Var.W(returnType));
        return sb.toString();
    }

    public static String c(r02 r02Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(r02Var.w() ? "var " : "val ");
        a(r02Var, sb);
        gp1 name = r02Var.getName();
        name.getClass();
        m40 m40Var = a;
        sb.append(m40Var.O(name, true));
        sb.append(": ");
        ed1 type = r02Var.getType();
        type.getClass();
        sb.append(m40Var.W(type));
        return sb.toString();
    }
}
