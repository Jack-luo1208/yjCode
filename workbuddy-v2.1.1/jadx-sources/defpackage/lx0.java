package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lx0 {
    public static final lx0 h;
    public static final /* synthetic */ lx0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    lx0 EF0;

    static {
        lx0 lx0Var = new lx0("FULL", 0);
        lx0 lx0Var2 = new lx0("LONG", 1);
        lx0 lx0Var3 = new lx0("MEDIUM", 2);
        lx0 lx0Var4 = new lx0("SHORT", 3);
        lx0 lx0Var5 = new lx0("UNDEFINED", 4);
        h = lx0Var5;
        i = new lx0[]{lx0Var, lx0Var2, lx0Var3, lx0Var4, lx0Var5};
    }

    public static lx0 valueOf(String str) {
        return (lx0) Enum.valueOf(lx0.class, str);
    }

    public static lx0[] values() {
        return (lx0[]) i.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "full";
        }
        if (ordinal == 1) {
            return "long";
        }
        if (ordinal == 2) {
            return "medium";
        }
        if (ordinal == 3) {
            return "short";
        }
        if (ordinal == 4) {
            return "";
        }
        w82.a();
        return null;
    }
}
