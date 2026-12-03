package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class iu2 {
    public static final iu2 i;
    public static final iu2 j;
    public static final iu2 k;
    public static final hu2 l;
    public static final /* synthetic */ iu2[] m;
    public final Object h;

    static {
        iu2 iu2Var = new iu2(0, null, "NULL");
        i = iu2Var;
        iu2 iu2Var2 = new iu2(1, -1, "INDEX");
        j = iu2Var2;
        iu2 iu2Var3 = new iu2(2, Boolean.FALSE, "FALSE");
        k = iu2Var3;
        hu2 hu2Var = new hu2(3, null, "MAP_GET_OR_DEFAULT");
        l = hu2Var;
        m = new iu2[]{iu2Var, iu2Var2, iu2Var3, hu2Var};
    }

    public iu2(int i2, Object obj, String str) {
        this.h = obj;
    }

    public static iu2 valueOf(String str) {
        return (iu2) Enum.valueOf(iu2.class, str);
    }

    public static iu2[] values() {
        return (iu2[]) m.clone();
    }
}
