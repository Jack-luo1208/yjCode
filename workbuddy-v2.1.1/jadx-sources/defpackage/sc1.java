package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sc1 {
    public static final sc1 h;
    public static final sc1 i;
    public static final sc1 j;
    public static final sc1 k;
    public static final /* synthetic */ sc1[] l;

    static {
        sc1 sc1Var = new sc1("LANGUAGE_VERSION", 0);
        h = sc1Var;
        sc1 sc1Var2 = new sc1("COMPILER_VERSION", 1);
        i = sc1Var2;
        sc1 sc1Var3 = new sc1("API_VERSION", 2);
        j = sc1Var3;
        sc1 sc1Var4 = new sc1("UNKNOWN", 3);
        k = sc1Var4;
        l = new sc1[]{sc1Var, sc1Var2, sc1Var3, sc1Var4};
    }

    public static sc1 valueOf(String str) {
        return (sc1) Enum.valueOf(sc1.class, str);
    }

    public static sc1[] values() {
        return (sc1[]) l.clone();
    }
}
