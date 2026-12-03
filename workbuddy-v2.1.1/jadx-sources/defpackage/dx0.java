package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class dx0 {
    public static final dx0 h;
    public static final /* synthetic */ dx0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    dx0 EF0;

    static {
        dx0 dx0Var = new dx0("NUMERIC", 0);
        dx0 dx0Var2 = new dx0("DIGIT2", 1);
        dx0 dx0Var3 = new dx0("UNDEFINED", 2);
        h = dx0Var3;
        i = new dx0[]{dx0Var, dx0Var2, dx0Var3};
    }

    public static dx0 valueOf(String str) {
        return (dx0) Enum.valueOf(dx0.class, str);
    }

    public static dx0[] values() {
        return (dx0[]) i.clone();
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
