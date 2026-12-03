package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class od3 {
    public static final od3 h;
    public static final od3 i;
    public static final /* synthetic */ od3[] j;

    static {
        od3 od3Var = new od3("SIMPLE", 0);
        h = od3Var;
        od3 od3Var2 = new od3("GROUP", 1);
        i = od3Var2;
        j = new od3[]{od3Var, od3Var2};
    }

    public static od3 valueOf(String str) {
        return (od3) Enum.valueOf(od3.class, str);
    }

    public static od3[] values() {
        return (od3[]) j.clone();
    }
}
