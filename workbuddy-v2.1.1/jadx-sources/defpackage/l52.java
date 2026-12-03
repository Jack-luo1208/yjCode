package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class l52 {
    public static final nb0 h;
    public static final l52 i;
    public static final l52 j;
    public static final /* synthetic */ l52[] k;

    static {
        l52 l52Var = new l52("CIRCLE", 0);
        i = l52Var;
        l52 l52Var2 = new l52("ELLIPSE", 1);
        j = l52Var2;
        k = new l52[]{l52Var, l52Var2};
        h = new nb0(26);
    }

    public static l52 valueOf(String str) {
        return (l52) Enum.valueOf(l52.class, str);
    }

    public static l52[] values() {
        return (l52[]) k.clone();
    }
}
