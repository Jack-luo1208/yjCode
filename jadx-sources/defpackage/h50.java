package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h50 {
    public static final h50 h;
    public static final h50 i;
    public static final /* synthetic */ h50[] j;

    static {
        h50 h50Var = new h50("STABLE", 0);
        h = h50Var;
        h50 h50Var2 = new h50("UNSTABLE", 1);
        i = h50Var2;
        j = new h50[]{h50Var, h50Var2};
    }

    public static h50 valueOf(String str) {
        return (h50) Enum.valueOf(h50.class, str);
    }

    public static h50[] values() {
        return (h50[]) j.clone();
    }
}
