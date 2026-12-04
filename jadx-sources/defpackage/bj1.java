package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bj1 {
    public static final bj1 h;
    public static final bj1 i;
    public static final bj1 j;
    public static final bj1 k;
    public static final /* synthetic */ bj1[] l;

    static {
        bj1 bj1Var = new bj1("QUEUED", 0);
        h = bj1Var;
        bj1 bj1Var2 = new bj1("RUNNING", 1);
        i = bj1Var2;
        bj1 bj1Var3 = new bj1("CANCELLED", 2);
        j = bj1Var3;
        bj1 bj1Var4 = new bj1("FINISHED", 3);
        k = bj1Var4;
        l = new bj1[]{bj1Var, bj1Var2, bj1Var3, bj1Var4};
    }

    public static bj1 valueOf(String str) {
        return (bj1) Enum.valueOf(bj1.class, str);
    }

    public static bj1[] values() {
        return (bj1[]) l.clone();
    }
}
