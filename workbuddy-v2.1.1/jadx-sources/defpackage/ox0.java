package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ox0 {
    public static final ox0 h;
    public static final /* synthetic */ ox0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    ox0 EF0;

    static {
        ox0 ox0Var = new ox0("NUMERIC", 0);
        ox0 ox0Var2 = new ox0("DIGIT2", 1);
        ox0 ox0Var3 = new ox0("UNDEFINED", 2);
        h = ox0Var3;
        i = new ox0[]{ox0Var, ox0Var2, ox0Var3};
    }

    public static ox0 valueOf(String str) {
        return (ox0) Enum.valueOf(ox0.class, str);
    }

    public static ox0[] values() {
        return (ox0[]) i.clone();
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
