package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mm2 {
    public static final mm2 h;
    public static final mm2 i;
    public static final mm2 j;
    public static final mm2 k;
    public static final mm2 l;
    public static final mm2 m;
    public static final mm2 n;
    public static final mm2 o;
    public static final mm2 p;
    public static final /* synthetic */ mm2[] q;

    static {
        mm2 mm2Var = new mm2("DEFAULT", 0);
        h = mm2Var;
        mm2 mm2Var2 = new mm2("NONE", 1);
        i = mm2Var2;
        mm2 mm2Var3 = new mm2("FADE", 2);
        j = mm2Var3;
        mm2 mm2Var4 = new mm2("SLIDE_FROM_BOTTOM", 3);
        k = mm2Var4;
        mm2 mm2Var5 = new mm2("SLIDE_FROM_RIGHT", 4);
        l = mm2Var5;
        mm2 mm2Var6 = new mm2("SLIDE_FROM_LEFT", 5);
        m = mm2Var6;
        mm2 mm2Var7 = new mm2("FADE_FROM_BOTTOM", 6);
        n = mm2Var7;
        mm2 mm2Var8 = new mm2("IOS_FROM_RIGHT", 7);
        o = mm2Var8;
        mm2 mm2Var9 = new mm2("IOS_FROM_LEFT", 8);
        p = mm2Var9;
        q = new mm2[]{mm2Var, mm2Var2, mm2Var3, mm2Var4, mm2Var5, mm2Var6, mm2Var7, mm2Var8, mm2Var9};
    }

    public static mm2 valueOf(String str) {
        return (mm2) Enum.valueOf(mm2.class, str);
    }

    public static mm2[] values() {
        return (mm2[]) q.clone();
    }
}
