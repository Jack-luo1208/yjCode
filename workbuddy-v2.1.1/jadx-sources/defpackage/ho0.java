package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ho0 {
    public static final ho0 h;
    public static final ho0 i;
    public static final ho0 j;
    public static final ho0 k;
    public static final /* synthetic */ ho0[] l;

    static {
        ho0 ho0Var = new ho0("DISMISSED", 0);
        h = ho0Var;
        ho0 ho0Var2 = new ho0("DISMISSING", 1);
        i = ho0Var2;
        ho0 ho0Var3 = new ho0("PRESENTED", 2);
        j = ho0Var3;
        ho0 ho0Var4 = new ho0("PRESENTING", 3);
        k = ho0Var4;
        l = new ho0[]{ho0Var, ho0Var2, ho0Var3, ho0Var4};
    }

    public static ho0 valueOf(String str) {
        return (ho0) Enum.valueOf(ho0.class, str);
    }

    public static ho0[] values() {
        return (ho0[]) l.clone();
    }
}
