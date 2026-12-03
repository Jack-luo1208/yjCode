package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hv1 {
    public static final ls1 h;
    public static final hv1 i;
    public static final hv1 j;
    public static final hv1 k;
    public static final /* synthetic */ hv1[] l;

    static {
        hv1 hv1Var = new hv1("VISIBLE", 0);
        i = hv1Var;
        hv1 hv1Var2 = new hv1("HIDDEN", 1);
        j = hv1Var2;
        hv1 hv1Var3 = new hv1("SCROLL", 2);
        k = hv1Var3;
        l = new hv1[]{hv1Var, hv1Var2, hv1Var3};
        h = new ls1(23);
    }

    public static hv1 valueOf(String str) {
        return (hv1) Enum.valueOf(hv1.class, str);
    }

    public static hv1[] values() {
        return (hv1[]) l.clone();
    }
}
