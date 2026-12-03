package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hx0 {
    public static final hx0 h;
    public static final hx0 i;
    public static final hx0 j;
    public static final hx0 k;
    public static final hx0 l;
    public static final /* synthetic */ hx0[] m;

    static {
        hx0 hx0Var = new hx0("H11", 0);
        h = hx0Var;
        hx0 hx0Var2 = new hx0("H12", 1);
        i = hx0Var2;
        hx0 hx0Var3 = new hx0("H23", 2);
        j = hx0Var3;
        hx0 hx0Var4 = new hx0("H24", 3);
        k = hx0Var4;
        hx0 hx0Var5 = new hx0("UNDEFINED", 4);
        l = hx0Var5;
        m = new hx0[]{hx0Var, hx0Var2, hx0Var3, hx0Var4, hx0Var5};
    }

    public static hx0 valueOf(String str) {
        return (hx0) Enum.valueOf(hx0.class, str);
    }

    public static hx0[] values() {
        return (hx0[]) m.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "h11";
        }
        if (ordinal == 1) {
            return "h12";
        }
        if (ordinal == 2) {
            return "h23";
        }
        if (ordinal == 3) {
            return "h24";
        }
        if (ordinal == 4) {
            return "";
        }
        w82.a();
        return null;
    }
}
