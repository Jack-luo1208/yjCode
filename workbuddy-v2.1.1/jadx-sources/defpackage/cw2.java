package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cw2 {
    public static final cw2 h;
    public static final cw2 i;
    public static final cw2 j;
    public static final /* synthetic */ cw2[] k;

    static {
        cw2 cw2Var = new cw2("SMALL", 0);
        h = cw2Var;
        cw2 cw2Var2 = new cw2("MEDIUM", 1);
        i = cw2Var2;
        cw2 cw2Var3 = new cw2("LARGE", 2);
        j = cw2Var3;
        k = new cw2[]{cw2Var, cw2Var2, cw2Var3};
    }

    public static cw2 valueOf(String str) {
        return (cw2) Enum.valueOf(cw2.class, str);
    }

    public static cw2[] values() {
        return (cw2[]) k.clone();
    }
}
