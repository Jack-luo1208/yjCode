package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rn2 {
    public static final rn2 h;
    public static final rn2 i;
    public static final rn2 j;
    public static final rn2 k;
    public static final rn2 l;
    public static final /* synthetic */ rn2[] m;

    static {
        rn2 rn2Var = new rn2("LEFT", 0);
        h = rn2Var;
        rn2 rn2Var2 = new rn2("CENTER", 1);
        i = rn2Var2;
        rn2 rn2Var3 = new rn2("RIGHT", 2);
        j = rn2Var3;
        rn2 rn2Var4 = new rn2("BACK", 3);
        k = rn2Var4;
        rn2 rn2Var5 = new rn2("SEARCH_BAR", 4);
        l = rn2Var5;
        m = new rn2[]{rn2Var, rn2Var2, rn2Var3, rn2Var4, rn2Var5};
    }

    public static rn2 valueOf(String str) {
        return (rn2) Enum.valueOf(rn2.class, str);
    }

    public static rn2[] values() {
        return (rn2[]) m.clone();
    }
}
