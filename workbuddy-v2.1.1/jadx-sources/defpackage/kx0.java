package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kx0 {
    public static final kx0 h;
    public static final /* synthetic */ kx0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    kx0 EF0;

    static {
        kx0 kx0Var = new kx0("NUMERIC", 0);
        kx0 kx0Var2 = new kx0("DIGIT2", 1);
        kx0 kx0Var3 = new kx0("UNDEFINED", 2);
        h = kx0Var3;
        i = new kx0[]{kx0Var, kx0Var2, kx0Var3};
    }

    public static kx0 valueOf(String str) {
        return (kx0) Enum.valueOf(kx0.class, str);
    }

    public static kx0[] values() {
        return (kx0[]) i.clone();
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
