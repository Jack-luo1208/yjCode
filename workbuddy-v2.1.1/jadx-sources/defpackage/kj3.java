package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kj3 {
    public static final kj3 h;
    public static final kj3 i;
    public static final kj3 j;
    public static final /* synthetic */ kj3[] k;

    static {
        kj3 kj3Var = new kj3("UNDEFINED", 0);
        h = kj3Var;
        kj3 kj3Var2 = new kj3("EXACTLY", 1);
        i = kj3Var2;
        kj3 kj3Var3 = new kj3("AT_MOST", 2);
        j = kj3Var3;
        k = new kj3[]{kj3Var, kj3Var2, kj3Var3};
    }

    public static kj3 valueOf(String str) {
        return (kj3) Enum.valueOf(kj3.class, str);
    }

    public static kj3[] values() {
        return (kj3[]) k.clone();
    }
}
