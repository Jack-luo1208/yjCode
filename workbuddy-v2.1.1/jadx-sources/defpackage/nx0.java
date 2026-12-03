package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nx0 {
    public static final nx0 h;
    public static final /* synthetic */ nx0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    nx0 EF0;

    static {
        nx0 nx0Var = new nx0("LONG", 0);
        nx0 nx0Var2 = new nx0("SHORT", 1);
        nx0 nx0Var3 = new nx0("NARROW", 2);
        nx0 nx0Var4 = new nx0("UNDEFINED", 3);
        h = nx0Var4;
        i = new nx0[]{nx0Var, nx0Var2, nx0Var3, nx0Var4};
    }

    public static nx0 valueOf(String str) {
        return (nx0) Enum.valueOf(nx0.class, str);
    }

    public static nx0[] values() {
        return (nx0[]) i.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "long";
        }
        if (ordinal == 1) {
            return "short";
        }
        if (ordinal == 2) {
            return "narrow";
        }
        if (ordinal == 3) {
            return "";
        }
        w82.a();
        return null;
    }
}
