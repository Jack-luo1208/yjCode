package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class d73 {
    public static final b73 h;
    public static final z63 i;
    public static final c73 j;
    public static final a73 k;
    public static final /* synthetic */ d73[] l;

    static {
        b73 b73Var = new b73();
        h = b73Var;
        z63 z63Var = new z63();
        i = z63Var;
        c73 c73Var = new c73();
        j = c73Var;
        a73 a73Var = new a73();
        k = a73Var;
        l = new d73[]{b73Var, z63Var, c73Var, a73Var};
    }

    public static d73 b(ea3 ea3Var) {
        ea3Var.getClass();
        return ea3Var.k0() ? i : zk2.s(h10.s.N0(), m83.O(ea3Var), h63.v) ? k : j;
    }

    public static d73 valueOf(String str) {
        return (d73) Enum.valueOf(d73.class, str);
    }

    public static d73[] values() {
        return (d73[]) l.clone();
    }

    public abstract d73 a(ea3 ea3Var);
}
