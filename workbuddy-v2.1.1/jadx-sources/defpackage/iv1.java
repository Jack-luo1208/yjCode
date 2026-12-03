package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iv1 {
    public static final iv1 h;
    public static final iv1 i;
    public static final /* synthetic */ iv1[] j;

    static {
        iv1 iv1Var = new iv1("RENDER_OVERRIDE", 0);
        h = iv1Var;
        iv1 iv1Var2 = new iv1("RENDER_OPEN", 1);
        i = iv1Var2;
        j = new iv1[]{iv1Var, iv1Var2, new iv1("RENDER_OPEN_OVERRIDE", 2)};
    }

    public static iv1 valueOf(String str) {
        return (iv1) Enum.valueOf(iv1.class, str);
    }

    public static iv1[] values() {
        return (iv1[]) j.clone();
    }
}
