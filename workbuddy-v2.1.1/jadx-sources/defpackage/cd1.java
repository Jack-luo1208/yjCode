package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cd1 {
    public static final cd1 h;
    public static final cd1 i;
    public static final cd1 j;
    public static final /* synthetic */ cd1[] k;

    static {
        cd1 cd1Var = new cd1("RUNTIME", 0);
        h = cd1Var;
        cd1 cd1Var2 = new cd1("BINARY", 1);
        i = cd1Var2;
        cd1 cd1Var3 = new cd1("SOURCE", 2);
        j = cd1Var3;
        k = new cd1[]{cd1Var, cd1Var2, cd1Var3};
    }

    public static cd1 valueOf(String str) {
        return (cd1) Enum.valueOf(cd1.class, str);
    }

    public static cd1[] values() {
        return (cd1[]) k.clone();
    }
}
