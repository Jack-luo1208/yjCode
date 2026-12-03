package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cy0 {
    public static final cy0 h;
    public static final cy0 i;
    public static final cy0 j;
    public static final cy0 k;
    public static final /* synthetic */ cy0[] l;

    static {
        cy0 cy0Var = new cy0("DEFAULT", 0);
        h = cy0Var;
        cy0 cy0Var2 = new cy0("RELOAD", 1);
        i = cy0Var2;
        cy0 cy0Var3 = new cy0("FORCE_CACHE", 2);
        j = cy0Var3;
        cy0 cy0Var4 = new cy0("ONLY_IF_CACHED", 3);
        k = cy0Var4;
        l = new cy0[]{cy0Var, cy0Var2, cy0Var3, cy0Var4};
    }

    public static cy0 valueOf(String str) {
        return (cy0) Enum.valueOf(cy0.class, str);
    }

    public static cy0[] values() {
        return (cy0[]) l.clone();
    }
}
