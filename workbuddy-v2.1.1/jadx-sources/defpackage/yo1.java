package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yo1 {
    public static final yo1 h;
    public static final yo1 i;
    public static final /* synthetic */ yo1[] j;

    static {
        yo1 yo1Var = new yo1("READ_ONLY", 0);
        h = yo1Var;
        yo1 yo1Var2 = new yo1("MUTABLE", 1);
        i = yo1Var2;
        j = new yo1[]{yo1Var, yo1Var2};
    }

    public static yo1 valueOf(String str) {
        return (yo1) Enum.valueOf(yo1.class, str);
    }

    public static yo1[] values() {
        return (yo1[]) j.clone();
    }
}
