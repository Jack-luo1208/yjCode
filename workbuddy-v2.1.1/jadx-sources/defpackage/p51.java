package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p51 {
    public static final p51 h;
    public static final p51 i;
    public static final p51 j;
    public static final p51 k;
    public static final p51 l;
    public static final /* synthetic */ p51[] m;

    static {
        p51 p51Var = new p51("HIDDEN", 0);
        h = p51Var;
        p51 p51Var2 = new p51("VISIBLE", 1);
        i = p51Var2;
        p51 p51Var3 = new p51("DEPRECATED_LIST_METHODS", 2);
        j = p51Var3;
        p51 p51Var4 = new p51("NOT_CONSIDERED", 3);
        k = p51Var4;
        p51 p51Var5 = new p51("DROP", 4);
        l = p51Var5;
        m = new p51[]{p51Var, p51Var2, p51Var3, p51Var4, p51Var5};
    }

    public static p51 valueOf(String str) {
        return (p51) Enum.valueOf(p51.class, str);
    }

    public static p51[] values() {
        return (p51[]) m.clone();
    }
}
