package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p23 {
    public static final o23 h;
    public static final p23 i;
    public static final p23 j;
    public static final p23 k;
    public static final p23 l;
    public static final p23 m;
    public static final /* synthetic */ p23[] n;

    static {
        p23 p23Var = new p23("NONE", 0);
        i = p23Var;
        p23 p23Var2 = new p23("UPPERCASE", 1);
        j = p23Var2;
        p23 p23Var3 = new p23("LOWERCASE", 2);
        k = p23Var3;
        p23 p23Var4 = new p23("CAPITALIZE", 3);
        l = p23Var4;
        p23 p23Var5 = new p23("UNSET", 4);
        m = p23Var5;
        n = new p23[]{p23Var, p23Var2, p23Var3, p23Var4, p23Var5};
        h = new o23();
    }

    public static p23 valueOf(String str) {
        return (p23) Enum.valueOf(p23.class, str);
    }

    public static p23[] values() {
        return (p23[]) n.clone();
    }
}
