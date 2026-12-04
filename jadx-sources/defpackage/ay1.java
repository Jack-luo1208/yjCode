package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ay1 {
    public static final ls1 h;
    public static final ay1 i;
    public static final ay1 j;
    public static final ay1 k;
    public static final ay1 l;
    public static final /* synthetic */ ay1[] m;

    static {
        ay1 ay1Var = new ay1("NONE", 0);
        i = ay1Var;
        ay1 ay1Var2 = new ay1("BOX_NONE", 1);
        j = ay1Var2;
        ay1 ay1Var3 = new ay1("BOX_ONLY", 2);
        k = ay1Var3;
        ay1 ay1Var4 = new ay1("AUTO", 3);
        l = ay1Var4;
        m = new ay1[]{ay1Var, ay1Var2, ay1Var3, ay1Var4};
        h = new ls1(24);
    }

    public static ay1 valueOf(String str) {
        return (ay1) Enum.valueOf(ay1.class, str);
    }

    public static ay1[] values() {
        return (ay1[]) m.clone();
    }
}
