package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bx0 {
    public static final bx0 h;
    public static final bx0 i;
    public static final /* synthetic */ bx0[] j;

    static {
        bx0 bx0Var = new bx0("SORT", 0);
        h = bx0Var;
        bx0 bx0Var2 = new bx0("SEARCH", 1);
        i = bx0Var2;
        j = new bx0[]{bx0Var, bx0Var2};
    }

    public static bx0 valueOf(String str) {
        return (bx0) Enum.valueOf(bx0.class, str);
    }

    public static bx0[] values() {
        return (bx0[]) j.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "sort";
        }
        if (ordinal == 1) {
            return "search";
        }
        w82.a();
        return null;
    }
}
