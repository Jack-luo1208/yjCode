package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pn1 {
    public static final js1 h;
    public static final pn1 i;
    public static final pn1 j;
    public static final pn1 k;
    public static final pn1 l;
    public static final /* synthetic */ pn1[] m;

    static {
        pn1 pn1Var = new pn1("FINAL", 0);
        i = pn1Var;
        pn1 pn1Var2 = new pn1("SEALED", 1);
        j = pn1Var2;
        pn1 pn1Var3 = new pn1("OPEN", 2);
        k = pn1Var3;
        pn1 pn1Var4 = new pn1("ABSTRACT", 3);
        l = pn1Var4;
        m = new pn1[]{pn1Var, pn1Var2, pn1Var3, pn1Var4};
        h = new js1(22);
    }

    public static pn1 valueOf(String str) {
        return (pn1) Enum.valueOf(pn1.class, str);
    }

    public static pn1[] values() {
        return (pn1[]) m.clone();
    }
}
