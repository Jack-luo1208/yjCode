package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b40 {
    public static final b40 h;
    public static final b40 i;
    public static final b40 j;
    public static final /* synthetic */ b40[] k;

    static {
        b40 b40Var = new b40("WARNING", 0);
        h = b40Var;
        b40 b40Var2 = new b40("ERROR", 1);
        i = b40Var2;
        b40 b40Var3 = new b40("HIDDEN", 2);
        j = b40Var3;
        k = new b40[]{b40Var, b40Var2, b40Var3};
    }

    public static b40 valueOf(String str) {
        return (b40) Enum.valueOf(b40.class, str);
    }

    public static b40[] values() {
        return (b40[]) k.clone();
    }
}
