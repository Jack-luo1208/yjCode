package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x13 {
    public static final w13 h;
    public static final x13 i;
    public static final x13 j;
    public static final x13 k;
    public static final x13 l;
    public static final x13 m;
    public static final /* synthetic */ x13[] n;

    static {
        x13 x13Var = new x13("SOLID", 0);
        i = x13Var;
        x13 x13Var2 = new x13("DOUBLE", 1);
        j = x13Var2;
        x13 x13Var3 = new x13("DOTTED", 2);
        k = x13Var3;
        x13 x13Var4 = new x13("DASHED", 3);
        l = x13Var4;
        x13 x13Var5 = new x13("WAVY", 4);
        m = x13Var5;
        n = new x13[]{x13Var, x13Var2, x13Var3, x13Var4, x13Var5};
        h = new w13(0);
    }

    public static x13 valueOf(String str) {
        return (x13) Enum.valueOf(x13.class, str);
    }

    public static x13[] values() {
        return (x13[]) n.clone();
    }
}
