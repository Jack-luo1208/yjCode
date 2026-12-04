package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g81 {
    public static final g81 h;
    public static final g81 i;
    public static final /* synthetic */ g81[] j;

    static {
        g81 g81Var = new g81("DECLARED", 0);
        h = g81Var;
        g81 g81Var2 = new g81("INHERITED", 1);
        i = g81Var2;
        j = new g81[]{g81Var, g81Var2};
    }

    public static g81 valueOf(String str) {
        return (g81) Enum.valueOf(g81.class, str);
    }

    public static g81[] values() {
        return (g81[]) j.clone();
    }
}
