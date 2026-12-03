package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hx1 {
    public static final hx1 h;
    public static final hx1 i;
    public static final /* synthetic */ hx1[] j;

    static {
        hx1 hx1Var = new hx1("FILE", 0);
        h = hx1Var;
        hx1 hx1Var2 = new hx1("DIRECTORY", 1);
        i = hx1Var2;
        j = new hx1[]{hx1Var, hx1Var2};
    }

    public static hx1 valueOf(String str) {
        return (hx1) Enum.valueOf(hx1.class, str);
    }

    public static hx1[] values() {
        return (hx1[]) j.clone();
    }
}
