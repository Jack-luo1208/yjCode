package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class se0 {
    public static final se0 h;
    public static final se0 i;
    public static final se0 j;
    public static final /* synthetic */ se0[] k;

    static {
        se0 se0Var = new se0("ForJS", 0);
        h = se0Var;
        se0 se0Var2 = new se0("ForReanimated", 1);
        i = se0Var2;
        se0 se0Var3 = new se0("ForAnimated", 2);
        j = se0Var3;
        k = new se0[]{se0Var, se0Var2, se0Var3};
    }

    public static se0 valueOf(String str) {
        return (se0) Enum.valueOf(se0.class, str);
    }

    public static se0[] values() {
        return (se0[]) k.clone();
    }
}
