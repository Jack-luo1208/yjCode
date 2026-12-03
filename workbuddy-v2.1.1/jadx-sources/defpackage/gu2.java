package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gu2 {
    public static final gu2 h;
    public static final gu2 i;
    public static final gu2 j;
    public static final /* synthetic */ gu2[] k;

    static {
        gu2 gu2Var = new gu2("ONE_COLLECTION_PARAMETER", 0);
        h = gu2Var;
        gu2 gu2Var2 = new gu2("OBJECT_PARAMETER_NON_GENERIC", 1);
        i = gu2Var2;
        gu2 gu2Var3 = new gu2("OBJECT_PARAMETER_GENERIC", 2);
        j = gu2Var3;
        k = new gu2[]{gu2Var, gu2Var2, gu2Var3};
    }

    public static gu2 valueOf(String str) {
        return (gu2) Enum.valueOf(gu2.class, str);
    }

    public static gu2[] values() {
        return (gu2[]) k.clone();
    }
}
