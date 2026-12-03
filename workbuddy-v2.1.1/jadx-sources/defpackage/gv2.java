package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gv2 {
    public static final gv2 h;
    public static final gv2 i;
    public static final /* synthetic */ gv2[] j;

    static {
        gv2 gv2Var = new gv2("OFF", 0);
        h = gv2Var;
        gv2 gv2Var2 = new gv2("PARALLAX", 1);
        i = gv2Var2;
        j = new gv2[]{gv2Var, gv2Var2};
    }

    public static gv2 valueOf(String str) {
        return (gv2) Enum.valueOf(gv2.class, str);
    }

    public static gv2[] values() {
        return (gv2[]) j.clone();
    }
}
