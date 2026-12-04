package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uk0 {
    public static final uk0 h;
    public static final uk0 i;
    public static final /* synthetic */ uk0[] j;

    static {
        uk0 uk0Var = new uk0("TOP_DOWN", 0);
        h = uk0Var;
        uk0 uk0Var2 = new uk0("BOTTOM_UP", 1);
        i = uk0Var2;
        j = new uk0[]{uk0Var, uk0Var2};
    }

    public static uk0 valueOf(String str) {
        return (uk0) Enum.valueOf(uk0.class, str);
    }

    public static uk0[] values() {
        return (uk0[]) j.clone();
    }
}
