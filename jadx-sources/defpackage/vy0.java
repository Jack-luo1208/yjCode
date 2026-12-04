package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vy0 {
    public static final vy0 h;
    public static final vy0 i;
    public static final vy0 j;
    public static final /* synthetic */ vy0[] k;

    static {
        vy0 vy0Var = new vy0("SMALL", 0);
        h = vy0Var;
        vy0 vy0Var2 = new vy0("DEFAULT", 1);
        i = vy0Var2;
        vy0 vy0Var3 = new vy0("DYNAMIC", 2);
        j = vy0Var3;
        k = new vy0[]{vy0Var, vy0Var2, vy0Var3};
    }

    public static vy0 valueOf(String str) {
        return (vy0) Enum.valueOf(vy0.class, str);
    }

    public static vy0[] values() {
        return (vy0[]) k.clone();
    }
}
