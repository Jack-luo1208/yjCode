package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zy0 {
    public static final is1 h;
    public static final zy0 i;
    public static final zy0 j;
    public static final zy0 k;
    public static final zy0 l;
    public static final /* synthetic */ zy0[] m;

    static {
        zy0 zy0Var = new zy0("AUTO", 0);
        i = zy0Var;
        zy0 zy0Var2 = new zy0("RESIZE", 1);
        j = zy0Var2;
        zy0 zy0Var3 = new zy0("SCALE", 2);
        k = zy0Var3;
        zy0 zy0Var4 = new zy0("NONE", 3);
        l = zy0Var4;
        m = new zy0[]{zy0Var, zy0Var2, zy0Var3, zy0Var4};
        h = new is1(20);
    }

    public static zy0 valueOf(String str) {
        return (zy0) Enum.valueOf(zy0.class, str);
    }

    public static zy0[] values() {
        return (zy0[]) m.clone();
    }
}
