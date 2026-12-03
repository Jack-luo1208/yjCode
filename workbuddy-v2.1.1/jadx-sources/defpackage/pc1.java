package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pc1 {
    public static final pc1 h;
    public static final pc1 i;
    public static final pc1 j;
    public static final /* synthetic */ pc1[] k;

    static {
        pc1 pc1Var = new pc1("INVARIANT", 0);
        h = pc1Var;
        pc1 pc1Var2 = new pc1("IN", 1);
        i = pc1Var2;
        pc1 pc1Var3 = new pc1("OUT", 2);
        j = pc1Var3;
        k = new pc1[]{pc1Var, pc1Var2, pc1Var3};
    }

    public static pc1 valueOf(String str) {
        return (pc1) Enum.valueOf(pc1.class, str);
    }

    public static pc1[] values() {
        return (pc1[]) k.clone();
    }
}
