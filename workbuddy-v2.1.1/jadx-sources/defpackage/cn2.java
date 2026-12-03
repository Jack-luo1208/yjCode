package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cn2 {
    public static final cn2 h;
    public static final cn2 i;
    public static final cn2 j;
    public static final cn2 k;
    public static final /* synthetic */ cn2[] l;

    static {
        cn2 cn2Var = new cn2("DID_APPEAR", 0);
        h = cn2Var;
        cn2 cn2Var2 = new cn2("WILL_APPEAR", 1);
        i = cn2Var2;
        cn2 cn2Var3 = new cn2("DID_DISAPPEAR", 2);
        j = cn2Var3;
        cn2 cn2Var4 = new cn2("WILL_DISAPPEAR", 3);
        k = cn2Var4;
        l = new cn2[]{cn2Var, cn2Var2, cn2Var3, cn2Var4};
    }

    public static cn2 valueOf(String str) {
        return (cn2) Enum.valueOf(cn2.class, str);
    }

    public static cn2[] values() {
        return (cn2[]) l.clone();
    }
}
