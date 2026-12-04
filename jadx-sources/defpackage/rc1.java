package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rc1 {
    public static final rc1 h;
    public static final rc1 i;
    public static final rc1 j;
    public static final /* synthetic */ rc1[] k;

    static {
        rc1 rc1Var = new rc1("WARNING", 0);
        h = rc1Var;
        rc1 rc1Var2 = new rc1("ERROR", 1);
        i = rc1Var2;
        rc1 rc1Var3 = new rc1("HIDDEN", 2);
        j = rc1Var3;
        k = new rc1[]{rc1Var, rc1Var2, rc1Var3};
    }

    public static rc1 valueOf(String str) {
        return (rc1) Enum.valueOf(rc1.class, str);
    }

    public static rc1[] values() {
        return (rc1[]) k.clone();
    }
}
