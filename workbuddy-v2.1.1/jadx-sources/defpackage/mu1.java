package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mu1 {
    public static final mu1 h;
    public static final /* synthetic */ mu1[] i;

    /* JADX INFO: Fake field, exist only in values array */
    mu1 EF0;

    static {
        mu1 mu1Var = new mu1("SKIP", 0);
        mu1 mu1Var2 = new mu1("TERMINATE", 1);
        h = mu1Var2;
        i = new mu1[]{mu1Var, mu1Var2};
    }

    public static mu1 valueOf(String str) {
        return (mu1) Enum.valueOf(mu1.class, str);
    }

    public static mu1[] values() {
        return (mu1[]) i.clone();
    }
}
