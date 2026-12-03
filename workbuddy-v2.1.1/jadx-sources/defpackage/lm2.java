package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lm2 {
    public static final lm2 h;
    public static final lm2 i;
    public static final /* synthetic */ lm2[] j;

    static {
        lm2 lm2Var = new lm2("PUSH", 0);
        h = lm2Var;
        lm2 lm2Var2 = new lm2("POP", 1);
        i = lm2Var2;
        j = new lm2[]{lm2Var, lm2Var2};
    }

    public static lm2 valueOf(String str) {
        return (lm2) Enum.valueOf(lm2.class, str);
    }

    public static lm2[] values() {
        return (lm2[]) j.clone();
    }
}
