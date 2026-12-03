package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class n43 {
    public static final n43 h;
    public static final n43 i;
    public static final /* synthetic */ n43[] j;

    static {
        n43 n43Var = new n43("SELF", 0);
        h = n43Var;
        n43 n43Var2 = new n43("CHILD", 1);
        i = n43Var2;
        j = new n43[]{n43Var, n43Var2};
    }

    public static n43 valueOf(String str) {
        return (n43) Enum.valueOf(n43.class, str);
    }

    public static n43[] values() {
        return (n43[]) j.clone();
    }
}
