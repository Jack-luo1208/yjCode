package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cl2 {
    public static final cl2 h;
    public static final cl2 i;
    public static final /* synthetic */ cl2[] j;

    static {
        cl2 cl2Var = new cl2("OFF", 0);
        h = cl2Var;
        cl2 cl2Var2 = new cl2("ADDITIVE", 1);
        i = cl2Var2;
        j = new cl2[]{cl2Var, cl2Var2, new cl2("MAXIMUM", 2)};
    }

    public static cl2 valueOf(String str) {
        return (cl2) Enum.valueOf(cl2.class, str);
    }

    public static cl2[] values() {
        return (cl2[]) j.clone();
    }
}
