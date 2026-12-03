package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class by1 {
    public static final by1 h;
    public static final by1 i;
    public static final by1 j;
    public static final by1 k;
    public static final /* synthetic */ by1[] l;

    static {
        by1 by1Var = new by1("NONE", 0);
        h = by1Var;
        by1 by1Var2 = new by1("BOX_NONE", 1);
        i = by1Var2;
        by1 by1Var3 = new by1("BOX_ONLY", 2);
        j = by1Var3;
        by1 by1Var4 = new by1("AUTO", 3);
        k = by1Var4;
        l = new by1[]{by1Var, by1Var2, by1Var3, by1Var4};
    }

    public static by1 valueOf(String str) {
        return (by1) Enum.valueOf(by1.class, str);
    }

    public static by1[] values() {
        return (by1[]) l.clone();
    }
}
