package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class so2 {
    public static final ro2 h;
    public static final qo2 i;
    public static final po2 j;
    public static final oo2 k;
    public static final /* synthetic */ so2[] l;

    static {
        ro2 ro2Var = new ro2();
        h = ro2Var;
        qo2 qo2Var = new qo2();
        i = qo2Var;
        po2 po2Var = new po2();
        j = po2Var;
        oo2 oo2Var = new oo2();
        k = oo2Var;
        l = new so2[]{ro2Var, qo2Var, po2Var, oo2Var};
    }

    public static so2 valueOf(String str) {
        return (so2) Enum.valueOf(so2.class, str);
    }

    public static so2[] values() {
        return (so2[]) l.clone();
    }

    public abstract int a(no2 no2Var);
}
