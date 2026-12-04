package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l42 {
    public static final l42 h;
    public static final l42 i;
    public static final l42 j;
    public static final l42 k;
    public static final l42 l;
    public static final l42 m;
    public static final l42 n;
    public static final /* synthetic */ l42[] o;

    static {
        l42 l42Var = new l42("Press", 0);
        h = l42Var;
        l42 l42Var2 = new l42("PressIn", 1);
        i = l42Var2;
        l42 l42Var3 = new l42("PressOut", 2);
        j = l42Var3;
        l42 l42Var4 = new l42("LongPress", 3);
        k = l42Var4;
        l42 l42Var5 = new l42("HoverIn", 4);
        l = l42Var5;
        l42 l42Var6 = new l42("HoverOut", 5);
        m = l42Var6;
        l42 l42Var7 = new l42("InteractionFinished", 6);
        n = l42Var7;
        o = new l42[]{l42Var, l42Var2, l42Var3, l42Var4, l42Var5, l42Var6, l42Var7};
    }

    public static l42 valueOf(String str) {
        return (l42) Enum.valueOf(l42.class, str);
    }

    public static l42[] values() {
        return (l42[]) o.clone();
    }
}
