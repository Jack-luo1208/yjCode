package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class af0 {
    public static final af0 h;
    public static final af0 i;
    public static final af0 j;
    public static final af0 k;
    public static final af0 l;
    public static final af0 m;
    public static final af0 n;
    public static final af0 o;
    public static final /* synthetic */ af0[] p;

    static {
        af0 af0Var = new af0("MODULE_CREATE", 0);
        h = af0Var;
        af0 af0Var2 = new af0("MODULE_DESTROY", 1);
        i = af0Var2;
        af0 af0Var3 = new af0("ACTIVITY_ENTERS_FOREGROUND", 2);
        j = af0Var3;
        af0 af0Var4 = new af0("ACTIVITY_ENTERS_BACKGROUND", 3);
        k = af0Var4;
        af0 af0Var5 = new af0("ACTIVITY_DESTROYS", 4);
        l = af0Var5;
        af0 af0Var6 = new af0("ON_NEW_INTENT", 5);
        m = af0Var6;
        af0 af0Var7 = new af0("ON_ACTIVITY_RESULT", 6);
        n = af0Var7;
        af0 af0Var8 = new af0("ON_USER_LEAVES_ACTIVITY", 7);
        o = af0Var8;
        p = new af0[]{af0Var, af0Var2, af0Var3, af0Var4, af0Var5, af0Var6, af0Var7, af0Var8};
    }

    public static af0 valueOf(String str) {
        return (af0) Enum.valueOf(af0.class, str);
    }

    public static af0[] values() {
        return (af0[]) p.clone();
    }
}
