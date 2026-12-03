package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ec1 {
    public static final ec1 h;
    public static final ec1 i;
    public static final ec1 j;
    public static final /* synthetic */ ec1[] k;

    static {
        ec1 ec1Var = new ec1("RETURNS_CONSTANT", 0);
        h = ec1Var;
        ec1 ec1Var2 = new ec1("CALLS", 1);
        i = ec1Var2;
        ec1 ec1Var3 = new ec1("RETURNS_NOT_NULL", 2);
        j = ec1Var3;
        k = new ec1[]{ec1Var, ec1Var2, ec1Var3};
    }

    public static ec1 valueOf(String str) {
        return (ec1) Enum.valueOf(ec1.class, str);
    }

    public static ec1[] values() {
        return (ec1[]) k.clone();
    }
}
