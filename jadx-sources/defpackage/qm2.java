package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qm2 {
    public static final qm2 h;
    public static final qm2 i;
    public static final /* synthetic */ qm2[] j;

    static {
        qm2 qm2Var = new qm2("ENTER", 0);
        h = qm2Var;
        qm2 qm2Var2 = new qm2("EXIT", 1);
        i = qm2Var2;
        j = new qm2[]{qm2Var, qm2Var2};
    }

    public static qm2 valueOf(String str) {
        return (qm2) Enum.valueOf(qm2.class, str);
    }

    public static qm2[] values() {
        return (qm2[]) j.clone();
    }
}
