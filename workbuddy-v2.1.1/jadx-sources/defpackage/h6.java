package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h6 {
    public static final h6 h;
    public static final h6 i;
    public static final /* synthetic */ h6[] j;

    static {
        h6 h6Var = new h6("JAVA", 0);
        h = h6Var;
        h6 h6Var2 = new h6("KOTLIN", 1);
        i = h6Var2;
        j = new h6[]{h6Var, h6Var2};
    }

    public static h6 valueOf(String str) {
        return (h6) Enum.valueOf(h6.class, str);
    }

    public static h6[] values() {
        return (h6[]) j.clone();
    }
}
