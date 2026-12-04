package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hz1 {
    public static final h10 h;
    public static final hz1 i;
    public static final hz1 j;
    public static final hz1 k;
    public static final /* synthetic */ hz1[] l;

    static {
        hz1 hz1Var = new hz1("LOW", 0);
        i = hz1Var;
        hz1 hz1Var2 = new hz1("MEDIUM", 1);
        j = hz1Var2;
        hz1 hz1Var3 = new hz1("HIGH", 2);
        k = hz1Var3;
        l = new hz1[]{hz1Var, hz1Var2, hz1Var3};
        h = new h10(25);
    }

    public static hz1 valueOf(String str) {
        return (hz1) Enum.valueOf(hz1.class, str);
    }

    public static hz1[] values() {
        return (hz1[]) l.clone();
    }
}
