package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ex0 {
    public static final ex0 h;
    public static final /* synthetic */ ex0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    ex0 EF0;

    static {
        ex0 ex0Var = new ex0("LONG", 0);
        ex0 ex0Var2 = new ex0("SHORT", 1);
        ex0 ex0Var3 = new ex0("NARROW", 2);
        ex0 ex0Var4 = new ex0("UNDEFINED", 3);
        h = ex0Var4;
        i = new ex0[]{ex0Var, ex0Var2, ex0Var3, ex0Var4};
    }

    public static ex0 valueOf(String str) {
        return (ex0) Enum.valueOf(ex0.class, str);
    }

    public static ex0[] values() {
        return (ex0[]) i.clone();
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
