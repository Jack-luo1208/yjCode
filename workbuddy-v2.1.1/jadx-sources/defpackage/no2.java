package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class no2 {
    public static final no2 h;
    public static final no2 i;
    public static final no2 j;
    public static final no2 k;
    public static final /* synthetic */ no2[] l;

    static {
        no2 no2Var = new no2("NONE", 0);
        h = no2Var;
        no2 no2Var2 = new no2("WORDS", 1);
        i = no2Var2;
        no2 no2Var3 = new no2("SENTENCES", 2);
        j = no2Var3;
        no2 no2Var4 = new no2("CHARACTERS", 3);
        k = no2Var4;
        l = new no2[]{no2Var, no2Var2, no2Var3, no2Var4};
    }

    public static no2 valueOf(String str) {
        return (no2) Enum.valueOf(no2.class, str);
    }

    public static no2[] values() {
        return (no2[]) l.clone();
    }
}
