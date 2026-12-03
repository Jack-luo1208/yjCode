package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xe1 {
    public static final xe1 h;
    public static final xe1 i;
    public static final xe1 j;
    public static final /* synthetic */ xe1[] k;

    static {
        xe1 xe1Var = new xe1("SYNCHRONIZED", 0);
        h = xe1Var;
        xe1 xe1Var2 = new xe1("PUBLICATION", 1);
        i = xe1Var2;
        xe1 xe1Var3 = new xe1("NONE", 2);
        j = xe1Var3;
        k = new xe1[]{xe1Var, xe1Var2, xe1Var3};
    }

    public static xe1 valueOf(String str) {
        return (xe1) Enum.valueOf(xe1.class, str);
    }

    public static xe1[] values() {
        return (xe1[]) k.clone();
    }
}
