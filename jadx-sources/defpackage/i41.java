package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i41 {
    public static final i41 h;
    public static final i41 i;
    public static final i41 j;
    public static final /* synthetic */ i41[] k;

    static {
        i41 i41Var = new i41("INFLEXIBLE", 0);
        h = i41Var;
        i41 i41Var2 = new i41("FLEXIBLE_UPPER_BOUND", 1);
        i = i41Var2;
        i41 i41Var3 = new i41("FLEXIBLE_LOWER_BOUND", 2);
        j = i41Var3;
        k = new i41[]{i41Var, i41Var2, i41Var3};
    }

    public static i41 valueOf(String str) {
        return (i41) Enum.valueOf(i41.class, str);
    }

    public static i41[] values() {
        return (i41[]) k.clone();
    }
}
