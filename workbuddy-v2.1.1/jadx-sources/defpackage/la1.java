package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class la1 {
    public static final la1 h;
    public static final la1 i;
    public static final la1 j;
    public static final /* synthetic */ la1[] k;

    static {
        la1 la1Var = new la1("INVARIANT", 0);
        h = la1Var;
        la1 la1Var2 = new la1("IN", 1);
        i = la1Var2;
        la1 la1Var3 = new la1("OUT", 2);
        j = la1Var3;
        k = new la1[]{la1Var, la1Var2, la1Var3};
    }

    public static la1 valueOf(String str) {
        return (la1) Enum.valueOf(la1.class, str);
    }

    public static la1[] values() {
        return (la1[]) k.clone();
    }
}
