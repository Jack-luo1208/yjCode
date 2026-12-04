package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ma1 {
    public static final ma1 h;
    public static final ma1 i;
    public static final ma1 j;
    public static final ma1 k;
    public static final /* synthetic */ ma1[] l;

    static {
        ma1 ma1Var = new ma1("PUBLIC", 0);
        h = ma1Var;
        ma1 ma1Var2 = new ma1("PROTECTED", 1);
        i = ma1Var2;
        ma1 ma1Var3 = new ma1("INTERNAL", 2);
        j = ma1Var3;
        ma1 ma1Var4 = new ma1("PRIVATE", 3);
        k = ma1Var4;
        l = new ma1[]{ma1Var, ma1Var2, ma1Var3, ma1Var4};
    }

    public static ma1 valueOf(String str) {
        return (ma1) Enum.valueOf(ma1.class, str);
    }

    public static ma1[] values() {
        return (ma1[]) l.clone();
    }
}
