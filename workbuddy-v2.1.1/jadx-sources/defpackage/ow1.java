package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ow1 {
    public static final ow1 h;
    public static final ow1 i;
    public static final ow1 j;
    public static final /* synthetic */ ow1[] k;

    static {
        ow1 ow1Var = new ow1("ALL", 0);
        h = ow1Var;
        ow1 ow1Var2 = new ow1("ONLY_NON_SYNTHESIZED", 1);
        i = ow1Var2;
        ow1 ow1Var3 = new ow1("NONE", 2);
        j = ow1Var3;
        k = new ow1[]{ow1Var, ow1Var2, ow1Var3};
    }

    public static ow1 valueOf(String str) {
        return (ow1) Enum.valueOf(ow1.class, str);
    }

    public static ow1[] values() {
        return (ow1[]) k.clone();
    }
}
