package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mq1 {
    public static final mq1 h;
    public static final mq1 i;
    public static final mq1 j;
    public static final /* synthetic */ mq1[] k;

    static {
        mq1 mq1Var = new mq1("UP", 0);
        h = mq1Var;
        mq1 mq1Var2 = new mq1("DOWN", 1);
        i = mq1Var2;
        mq1 mq1Var3 = new mq1("NONE", 2);
        j = mq1Var3;
        k = new mq1[]{mq1Var, mq1Var2, mq1Var3};
    }

    public static mq1 valueOf(String str) {
        return (mq1) Enum.valueOf(mq1.class, str);
    }

    public static mq1[] values() {
        return (mq1[]) k.clone();
    }
}
