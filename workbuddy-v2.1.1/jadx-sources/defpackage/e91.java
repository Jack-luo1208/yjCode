package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e91 {
    public static final e91 h;
    public static final e91 i;
    public static final e91 j;
    public static final /* synthetic */ e91[] k;

    static {
        e91 e91Var = new e91("INSTANCE", 0);
        h = e91Var;
        e91 e91Var2 = new e91("CONTEXT", 1);
        e91 e91Var3 = new e91("EXTENSION_RECEIVER", 2);
        i = e91Var3;
        e91 e91Var4 = new e91("VALUE", 3);
        j = e91Var4;
        k = new e91[]{e91Var, e91Var2, e91Var3, e91Var4};
    }

    public static e91 valueOf(String str) {
        return (e91) Enum.valueOf(e91.class, str);
    }

    public static e91[] values() {
        return (e91[]) k.clone();
    }
}
