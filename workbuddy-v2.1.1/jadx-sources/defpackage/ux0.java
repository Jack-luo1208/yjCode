package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ux0 {
    public static final ux0 h;
    public static final ux0 i;
    public static final ux0 j;
    public static final ux0 k;
    public static final /* synthetic */ ux0[] l;

    static {
        ux0 ux0Var = new ux0("DECIMAL", 0);
        h = ux0Var;
        ux0 ux0Var2 = new ux0("PERCENT", 1);
        i = ux0Var2;
        ux0 ux0Var3 = new ux0("CURRENCY", 2);
        j = ux0Var3;
        ux0 ux0Var4 = new ux0("UNIT", 3);
        k = ux0Var4;
        l = new ux0[]{ux0Var, ux0Var2, ux0Var3, ux0Var4};
    }

    public static ux0 valueOf(String str) {
        return (ux0) Enum.valueOf(ux0.class, str);
    }

    public static ux0[] values() {
        return (ux0[]) l.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "decimal";
        }
        if (ordinal == 1) {
            return "percent";
        }
        if (ordinal == 2) {
            return "currency";
        }
        if (ordinal == 3) {
            return "unit";
        }
        w82.a();
        return null;
    }
}
