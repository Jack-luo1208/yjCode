package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lj1 {
    public static final lj1 h;
    public static final lj1 i;
    public static final lj1 j;
    public static final lj1 k;
    public static final lj1 l;
    public static final lj1 m;
    public static final lj1 n;
    public static final lj1 o;
    public static final lj1 p;
    public static final /* synthetic */ lj1[] q;

    static {
        lj1 lj1Var = new lj1("BOOL", 0);
        h = lj1Var;
        lj1 lj1Var2 = new lj1("INT", 1);
        i = lj1Var2;
        lj1 lj1Var3 = new lj1("DOUBLE", 2);
        j = lj1Var3;
        lj1 lj1Var4 = new lj1("STRING", 3);
        k = lj1Var4;
        lj1 lj1Var5 = new lj1("MAP", 4);
        l = lj1Var5;
        lj1 lj1Var6 = new lj1("LONG", 5);
        m = lj1Var6;
        lj1 lj1Var7 = new lj1("INT_BUFFER", 6);
        n = lj1Var7;
        lj1 lj1Var8 = new lj1("DOUBLE_BUFFER", 7);
        o = lj1Var8;
        lj1 lj1Var9 = new lj1("MAP_BUFFER_LIST", 8);
        p = lj1Var9;
        q = new lj1[]{lj1Var, lj1Var2, lj1Var3, lj1Var4, lj1Var5, lj1Var6, lj1Var7, lj1Var8, lj1Var9};
    }

    public static lj1 valueOf(String str) {
        return (lj1) Enum.valueOf(lj1.class, str);
    }

    public static lj1[] values() {
        return (lj1[]) q.clone();
    }
}
