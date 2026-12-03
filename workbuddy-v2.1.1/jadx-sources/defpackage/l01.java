package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l01 {
    public static final l01 h;
    public static final l01 i;
    public static final l01 j;
    public static final /* synthetic */ l01[] k;

    static {
        l01 l01Var = new l01("ALL", 0);
        h = l01Var;
        l01 l01Var2 = new l01("SYSTEM", 1);
        i = l01Var2;
        l01 l01Var3 = new l01("INTERFACE", 2);
        j = l01Var3;
        k = new l01[]{l01Var, l01Var2, l01Var3};
    }

    public static l01 valueOf(String str) {
        return (l01) Enum.valueOf(l01.class, str);
    }

    public static l01[] values() {
        return (l01[]) k.clone();
    }
}
