package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ix0 {
    public static final ix0 h;
    public static final /* synthetic */ ix0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    ix0 EF0;

    static {
        ix0 ix0Var = new ix0("NUMERIC", 0);
        ix0 ix0Var2 = new ix0("DIGIT2", 1);
        ix0 ix0Var3 = new ix0("UNDEFINED", 2);
        h = ix0Var3;
        i = new ix0[]{ix0Var, ix0Var2, ix0Var3};
    }

    public static ix0 valueOf(String str) {
        return (ix0) Enum.valueOf(ix0.class, str);
    }

    public static ix0[] values() {
        return (ix0[]) i.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "numeric";
        }
        if (ordinal == 1) {
            return "2-digit";
        }
        if (ordinal == 2) {
            return "";
        }
        w82.a();
        return null;
    }
}
