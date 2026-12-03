package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rh1 {
    public static final rh1 h;
    public static final rh1 i;
    public static final rh1 j;
    public static final /* synthetic */ rh1[] k;

    static {
        rh1 rh1Var = new rh1("NOT_COMPUTED", 0);
        h = rh1Var;
        rh1 rh1Var2 = new rh1("COMPUTING", 1);
        i = rh1Var2;
        rh1 rh1Var3 = new rh1("RECURSION_WAS_DETECTED", 2);
        j = rh1Var3;
        k = new rh1[]{rh1Var, rh1Var2, rh1Var3};
    }

    public static rh1 valueOf(String str) {
        return (rh1) Enum.valueOf(rh1.class, str);
    }

    public static rh1[] values() {
        return (rh1[]) k.clone();
    }
}
