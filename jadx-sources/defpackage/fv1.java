package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fv1 {
    public static final ks1 h;
    public static final fv1 i;
    public static final fv1 j;
    public static final fv1 k;
    public static final /* synthetic */ fv1[] l;

    static {
        fv1 fv1Var = new fv1("SOLID", 0);
        i = fv1Var;
        fv1 fv1Var2 = new fv1("DASHED", 1);
        j = fv1Var2;
        fv1 fv1Var3 = new fv1("DOTTED", 2);
        k = fv1Var3;
        l = new fv1[]{fv1Var, fv1Var2, fv1Var3};
        h = new ks1(23);
    }

    public static fv1 valueOf(String str) {
        return (fv1) Enum.valueOf(fv1.class, str);
    }

    public static fv1[] values() {
        return (fv1[]) l.clone();
    }
}
