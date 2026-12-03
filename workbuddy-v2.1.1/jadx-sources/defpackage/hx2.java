package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hx2 {
    public static final hx2 h;
    public static final hx2 i;
    public static final hx2 j;
    public static final /* synthetic */ hx2[] k;

    static {
        hx2 hx2Var = new hx2("BEGINNING", 0);
        h = hx2Var;
        hx2 hx2Var2 = new hx2("MIDDLE", 1);
        i = hx2Var2;
        hx2 hx2Var3 = new hx2("AFTER_DOT", 2);
        j = hx2Var3;
        k = new hx2[]{hx2Var, hx2Var2, hx2Var3};
    }

    public static hx2 valueOf(String str) {
        return (hx2) Enum.valueOf(hx2.class, str);
    }

    public static hx2[] values() {
        return (hx2[]) k.clone();
    }
}
