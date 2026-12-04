package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fw2 {
    public static final fw2 h;
    public static final fw2 i;
    public static final /* synthetic */ fw2[] j;

    static {
        fw2 fw2Var = new fw2("DETACHED", 0);
        h = fw2Var;
        fw2 fw2Var2 = new fw2("ATTACHED", 1);
        i = fw2Var2;
        j = new fw2[]{fw2Var, fw2Var2};
    }

    public static fw2 valueOf(String str) {
        return (fw2) Enum.valueOf(fw2.class, str);
    }

    public static fw2[] values() {
        return (fw2[]) j.clone();
    }
}
