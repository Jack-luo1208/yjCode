package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gx0 {
    public static final gx0 h;
    public static final /* synthetic */ gx0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    gx0 EF0;

    static {
        gx0 gx0Var = new gx0("NUMERIC", 0);
        gx0 gx0Var2 = new gx0("DIGIT2", 1);
        gx0 gx0Var3 = new gx0("UNDEFINED", 2);
        h = gx0Var3;
        i = new gx0[]{gx0Var, gx0Var2, gx0Var3};
    }

    public static gx0 valueOf(String str) {
        return (gx0) Enum.valueOf(gx0.class, str);
    }

    public static gx0[] values() {
        return (gx0[]) i.clone();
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
