package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class aw2 {
    public static final aw2 h;
    public static final aw2 i;
    public static final aw2 j;
    public static final /* synthetic */ aw2[] k;

    static {
        aw2 aw2Var = new aw2("ACTION", 0);
        h = aw2Var;
        aw2 aw2Var2 = new aw2("TOGGLE", 1);
        i = aw2Var2;
        aw2 aw2Var3 = new aw2("AUTOMATIC", 2);
        j = aw2Var3;
        k = new aw2[]{aw2Var, aw2Var2, aw2Var3};
    }

    public static aw2 valueOf(String str) {
        return (aw2) Enum.valueOf(aw2.class, str);
    }

    public static aw2[] values() {
        return (aw2[]) k.clone();
    }
}
