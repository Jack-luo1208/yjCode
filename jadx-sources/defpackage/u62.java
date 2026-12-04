package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u62 {
    public static final u62 i;
    public static final u62 j;
    public static final u62 k;
    public static final u62 l;
    public static final /* synthetic */ u62[] m;
    public static final /* synthetic */ nd0 n;
    public final int h;

    static {
        u62 u62Var = new u62("PERF_MARKERS", 0, 0);
        u62 u62Var2 = new u62("DISPATCH_UI", 1, 1);
        i = u62Var2;
        u62 u62Var3 = new u62("NATIVE_ANIMATED_MODULE", 2, 2);
        j = u62Var3;
        u62 u62Var4 = new u62("TIMERS_EVENTS", 3, 3);
        k = u62Var4;
        u62 u62Var5 = new u62("IDLE_EVENT", 4, 4);
        l = u62Var5;
        u62[] u62VarArr = {u62Var, u62Var2, u62Var3, u62Var4, u62Var5};
        m = u62VarArr;
        n = new nd0(u62VarArr);
    }

    public u62(String str, int i2, int i3) {
        this.h = i3;
    }

    public static u62 valueOf(String str) {
        return (u62) Enum.valueOf(u62.class, str);
    }

    public static u62[] values() {
        return (u62[]) m.clone();
    }
}
