package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qx0 {
    public static final qx0 h;
    public static final qx0 i;
    public static final /* synthetic */ qx0[] j;

    static {
        qx0 qx0Var = new qx0("SYMBOL", 0);
        h = qx0Var;
        qx0 qx0Var2 = new qx0("NARROWSYMBOL", 1);
        qx0 qx0Var3 = new qx0("CODE", 2);
        i = qx0Var3;
        j = new qx0[]{qx0Var, qx0Var2, qx0Var3, new qx0("NAME", 3)};
    }

    public static qx0 valueOf(String str) {
        return (qx0) Enum.valueOf(qx0.class, str);
    }

    public static qx0[] values() {
        return (qx0[]) j.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "symbol";
        }
        if (ordinal == 1) {
            return "narrowSymbol";
        }
        if (ordinal == 2) {
            return "code";
        }
        if (ordinal == 3) {
            return "name";
        }
        w82.a();
        return null;
    }
}
