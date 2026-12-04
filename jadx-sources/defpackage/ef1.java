package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ef1 {
    public static final ef1 h;
    public static final ef1 i;
    public static final /* synthetic */ ef1[] j;

    static {
        ef1 ef1Var = new ef1("POINT", 0);
        h = ef1Var;
        ef1 ef1Var2 = new ef1("PERCENT", 1);
        i = ef1Var2;
        j = new ef1[]{ef1Var, ef1Var2};
    }

    public static ef1 valueOf(String str) {
        return (ef1) Enum.valueOf(ef1.class, str);
    }

    public static ef1[] values() {
        return (ef1[]) j.clone();
    }
}
