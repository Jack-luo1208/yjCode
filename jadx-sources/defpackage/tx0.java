package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tx0 {
    public static final tx0 h;
    public static final /* synthetic */ tx0[] i;

    static {
        tx0 tx0Var = new tx0("AUTO", 0);
        h = tx0Var;
        i = new tx0[]{tx0Var, new tx0("ALWAYS", 1), new tx0("NEVER", 2), new tx0("EXCEPTZERO", 3)};
    }

    public static tx0 valueOf(String str) {
        return (tx0) Enum.valueOf(tx0.class, str);
    }

    public static tx0[] values() {
        return (tx0[]) i.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "auto";
        }
        if (ordinal == 1) {
            return "always";
        }
        if (ordinal == 2) {
            return "never";
        }
        if (ordinal == 3) {
            return "exceptZero";
        }
        w82.a();
        return null;
    }
}
