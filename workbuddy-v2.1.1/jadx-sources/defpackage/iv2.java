package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iv2 {
    public static final iv2 h;
    public static final iv2 i;
    public static final iv2 j;
    public static final iv2 k;
    public static final /* synthetic */ iv2[] l;

    static {
        iv2 iv2Var = new iv2("BACKGROUND", 0);
        h = iv2Var;
        iv2 iv2Var2 = new iv2("LEADING", 1);
        i = iv2Var2;
        iv2 iv2Var3 = new iv2("CENTER", 2);
        j = iv2Var3;
        iv2 iv2Var4 = new iv2("TRAILING", 3);
        k = iv2Var4;
        l = new iv2[]{iv2Var, iv2Var2, iv2Var3, iv2Var4};
    }

    public static iv2 valueOf(String str) {
        return (iv2) Enum.valueOf(iv2.class, str);
    }

    public static iv2[] values() {
        return (iv2[]) l.clone();
    }
}
