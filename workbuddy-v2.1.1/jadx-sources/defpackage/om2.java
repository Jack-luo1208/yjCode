package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class om2 {
    public static final om2 h;
    public static final om2 i;
    public static final om2 j;
    public static final om2 k;
    public static final /* synthetic */ om2[] l;

    static {
        om2 om2Var = new om2("ORIENTATION", 0);
        h = om2Var;
        om2 om2Var2 = new om2("STYLE", 1);
        i = om2Var2;
        om2 om2Var3 = new om2("HIDDEN", 2);
        j = om2Var3;
        om2 om2Var4 = new om2("ANIMATED", 3);
        om2 om2Var5 = new om2("NAVIGATION_BAR_HIDDEN", 4);
        k = om2Var5;
        l = new om2[]{om2Var, om2Var2, om2Var3, om2Var4, om2Var5};
    }

    public static om2 valueOf(String str) {
        return (om2) Enum.valueOf(om2.class, str);
    }

    public static om2[] values() {
        return (om2[]) l.clone();
    }
}
