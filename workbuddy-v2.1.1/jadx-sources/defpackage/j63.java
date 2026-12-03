package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class j63 {
    public static final j63 h;
    public static final j63 i;
    public static final j63 j;
    public static final /* synthetic */ j63[] k;

    static {
        j63 j63Var = new j63("FLEXIBLE_LOWER", 0);
        h = j63Var;
        j63 j63Var2 = new j63("FLEXIBLE_UPPER", 1);
        i = j63Var2;
        j63 j63Var3 = new j63("INFLEXIBLE", 2);
        j = j63Var3;
        k = new j63[]{j63Var, j63Var2, j63Var3};
    }

    public static j63 valueOf(String str) {
        return (j63) Enum.valueOf(j63.class, str);
    }

    public static j63[] values() {
        return (j63[]) k.clone();
    }
}
