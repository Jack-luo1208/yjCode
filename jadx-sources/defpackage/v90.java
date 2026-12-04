package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class v90 {
    public static final /* synthetic */ v90[] A;
    public static final v90 h;
    public static final v90 i;
    public static final v90 j;
    public static final v90 k;
    public static final v90 l;
    public static final v90 m;
    public static final v90 n;
    public static final v90 o;
    public static final v90 p;
    public static final v90 q;
    public static final v90 r;
    public static final v90 s;
    public static final v90 t;
    public static final v90 u;
    public static final v90 v;
    public static final v90 w;
    public static final v90 x;
    public static final v90 y;
    public static final v90 z;

    static {
        v90 v90Var = new v90("ON_SET_HIERARCHY", 0);
        h = v90Var;
        v90 v90Var2 = new v90("ON_CLEAR_HIERARCHY", 1);
        i = v90Var2;
        v90 v90Var3 = new v90("ON_SET_CONTROLLER", 2);
        j = v90Var3;
        v90 v90Var4 = new v90("ON_CLEAR_OLD_CONTROLLER", 3);
        k = v90Var4;
        v90 v90Var5 = new v90("ON_CLEAR_CONTROLLER", 4);
        l = v90Var5;
        v90 v90Var6 = new v90("ON_INIT_CONTROLLER", 5);
        m = v90Var6;
        v90 v90Var7 = new v90("ON_ATTACH_CONTROLLER", 6);
        n = v90Var7;
        v90 v90Var8 = new v90("ON_DETACH_CONTROLLER", 7);
        o = v90Var8;
        v90 v90Var9 = new v90("ON_RELEASE_CONTROLLER", 8);
        p = v90Var9;
        v90 v90Var10 = new v90("ON_DATASOURCE_SUBMIT", 9);
        q = v90Var10;
        v90 v90Var11 = new v90("ON_DATASOURCE_RESULT", 10);
        r = v90Var11;
        v90 v90Var12 = new v90("ON_DATASOURCE_RESULT_INT", 11);
        s = v90Var12;
        v90 v90Var13 = new v90("ON_DATASOURCE_FAILURE", 12);
        t = v90Var13;
        v90 v90Var14 = new v90("ON_DATASOURCE_FAILURE_INT", 13);
        u = v90Var14;
        v90 v90Var15 = new v90("ON_HOLDER_ATTACH", 14);
        v = v90Var15;
        v90 v90Var16 = new v90("ON_HOLDER_DETACH", 15);
        w = v90Var16;
        v90 v90Var17 = new v90("ON_DRAWABLE_SHOW", 16);
        x = v90Var17;
        v90 v90Var18 = new v90("ON_DRAWABLE_HIDE", 17);
        y = v90Var18;
        v90 v90Var19 = new v90("ON_ACTIVITY_START", 18);
        v90 v90Var20 = new v90("ON_ACTIVITY_STOP", 19);
        v90 v90Var21 = new v90("ON_RUN_CLEAR_CONTROLLER", 20);
        v90 v90Var22 = new v90("ON_SCHEDULE_CLEAR_CONTROLLER", 21);
        v90 v90Var23 = new v90("ON_SAME_CONTROLLER_SKIPPED", 22);
        v90 v90Var24 = new v90("ON_SUBMIT_CACHE_HIT", 23);
        z = v90Var24;
        A = new v90[]{v90Var, v90Var2, v90Var3, v90Var4, v90Var5, v90Var6, v90Var7, v90Var8, v90Var9, v90Var10, v90Var11, v90Var12, v90Var13, v90Var14, v90Var15, v90Var16, v90Var17, v90Var18, v90Var19, v90Var20, v90Var21, v90Var22, v90Var23, v90Var24};
    }

    public static v90 valueOf(String str) {
        return (v90) Enum.valueOf(v90.class, str);
    }

    public static v90[] values() {
        return (v90[]) A.clone();
    }
}
