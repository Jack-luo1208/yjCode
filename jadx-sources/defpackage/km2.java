package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class km2 {
    public static final km2 h;
    public static final km2 i;
    public static final km2 j;
    public static final /* synthetic */ km2[] k;

    static {
        km2 km2Var = new km2("INACTIVE", 0);
        h = km2Var;
        km2 km2Var2 = new km2("TRANSITIONING_OR_BELOW_TOP", 1);
        i = km2Var2;
        km2 km2Var3 = new km2("ON_TOP", 2);
        j = km2Var3;
        k = new km2[]{km2Var, km2Var2, km2Var3};
    }

    public static km2 valueOf(String str) {
        return (km2) Enum.valueOf(km2.class, str);
    }

    public static km2[] values() {
        return (km2[]) k.clone();
    }
}
