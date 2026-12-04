package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hf3 {
    public static final hf3 h;
    public static final hf3 i;
    public static final hf3 j;
    public static final /* synthetic */ hf3[] k;

    static {
        hf3 hf3Var = new hf3("Unknown", 0);
        h = hf3Var;
        hf3 hf3Var2 = new hf3("Rendered", 1);
        i = hf3Var2;
        hf3 hf3Var3 = new hf3("None", 2);
        j = hf3Var3;
        k = new hf3[]{hf3Var, hf3Var2, hf3Var3};
    }

    public static hf3 valueOf(String str) {
        return (hf3) Enum.valueOf(hf3.class, str);
    }

    public static hf3[] values() {
        return (hf3[]) k.clone();
    }
}
