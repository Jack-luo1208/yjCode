package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class co2 {
    public static final js1 h;
    public static final co2 i;
    public static final co2 j;
    public static final co2 k;
    public static final co2 l;
    public static final co2 m;
    public static final /* synthetic */ co2[] n;

    static {
        co2 co2Var = new co2("BEGIN_DRAG", 0);
        i = co2Var;
        co2 co2Var2 = new co2("END_DRAG", 1);
        j = co2Var2;
        co2 co2Var3 = new co2("SCROLL", 2);
        k = co2Var3;
        co2 co2Var4 = new co2("MOMENTUM_BEGIN", 3);
        l = co2Var4;
        co2 co2Var5 = new co2("MOMENTUM_END", 4);
        m = co2Var5;
        n = new co2[]{co2Var, co2Var2, co2Var3, co2Var4, co2Var5};
        h = new js1(28);
    }

    public static co2 valueOf(String str) {
        return (co2) Enum.valueOf(co2.class, str);
    }

    public static co2[] values() {
        return (co2[]) n.clone();
    }
}
