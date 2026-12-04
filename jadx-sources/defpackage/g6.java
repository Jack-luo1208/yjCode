package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g6 {
    public static final g6 h;
    public static final g6 i;
    public static final /* synthetic */ g6[] j;

    static {
        g6 g6Var = new g6("CALL_BY_NAME", 0);
        h = g6Var;
        g6 g6Var2 = new g6("POSITIONAL_CALL", 1);
        i = g6Var2;
        j = new g6[]{g6Var, g6Var2};
    }

    public static g6 valueOf(String str) {
        return (g6) Enum.valueOf(g6.class, str);
    }

    public static g6[] values() {
        return (g6[]) j.clone();
    }
}
