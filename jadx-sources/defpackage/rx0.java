package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rx0 {
    public static final rx0 h;
    public static final rx0 i;
    public static final /* synthetic */ rx0[] j;

    static {
        rx0 rx0Var = new rx0("STANDARD", 0);
        h = rx0Var;
        rx0 rx0Var2 = new rx0("ACCOUNTING", 1);
        i = rx0Var2;
        j = new rx0[]{rx0Var, rx0Var2};
    }

    public static rx0 valueOf(String str) {
        return (rx0) Enum.valueOf(rx0.class, str);
    }

    public static rx0[] values() {
        return (rx0[]) j.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "standard";
        }
        if (ordinal == 1) {
            return "accounting";
        }
        w82.a();
        return null;
    }
}
