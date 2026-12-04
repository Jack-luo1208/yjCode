package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ft1 {
    public static final ft1 h;
    public static final ft1 i;
    public static final ft1 j;
    public static final /* synthetic */ ft1[] k;

    static {
        ft1 ft1Var = new ft1("FORCE_FLEXIBILITY", 0);
        h = ft1Var;
        ft1 ft1Var2 = new ft1("NULLABLE", 1);
        i = ft1Var2;
        ft1 ft1Var3 = new ft1("NOT_NULL", 2);
        j = ft1Var3;
        k = new ft1[]{ft1Var, ft1Var2, ft1Var3};
    }

    public static ft1 valueOf(String str) {
        return (ft1) Enum.valueOf(ft1.class, str);
    }

    public static ft1[] values() {
        return (ft1[]) k.clone();
    }
}
