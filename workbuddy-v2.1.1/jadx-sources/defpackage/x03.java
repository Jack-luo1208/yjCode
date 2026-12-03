package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x03 {
    public static final ls1 h;
    public static final x03 i;
    public static final x03 j;
    public static final x03 k;
    public static final /* synthetic */ x03[] l;

    static {
        x03 x03Var = new x03("DEFAULT", 0);
        i = x03Var;
        x03 x03Var2 = new x03("TINTED", 1);
        j = x03Var2;
        x03 x03Var3 = new x03("ORIGINAL", 2);
        k = x03Var3;
        l = new x03[]{x03Var, x03Var2, x03Var3};
        h = new ls1(29);
    }

    public static x03 valueOf(String str) {
        return (x03) Enum.valueOf(x03.class, str);
    }

    public static x03[] values() {
        return (x03[]) l.clone();
    }
}
