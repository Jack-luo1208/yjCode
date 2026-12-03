package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class if1 {
    public static final if1 h;
    public static final if1 i;
    public static final if1 j;
    public static final if1 k;
    public static final if1 l;
    public static final /* synthetic */ if1[] m;

    static {
        if1 if1Var = new if1("DESTROYED", 0);
        h = if1Var;
        if1 if1Var2 = new if1("INITIALIZED", 1);
        i = if1Var2;
        if1 if1Var3 = new if1("CREATED", 2);
        j = if1Var3;
        if1 if1Var4 = new if1("STARTED", 3);
        k = if1Var4;
        if1 if1Var5 = new if1("RESUMED", 4);
        l = if1Var5;
        m = new if1[]{if1Var, if1Var2, if1Var3, if1Var4, if1Var5};
    }

    public static if1 valueOf(String str) {
        return (if1) Enum.valueOf(if1.class, str);
    }

    public static if1[] values() {
        return (if1[]) m.clone();
    }
}
