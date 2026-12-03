package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rm2 {
    public static final rm2 h;
    public static final rm2 i;
    public static final rm2 j;
    public static final /* synthetic */ rm2[] k;

    static {
        rm2 rm2Var = new rm2("INITIALIZED", 0);
        h = rm2Var;
        rm2 rm2Var2 = new rm2("START_DISPATCHED", 1);
        i = rm2Var2;
        rm2 rm2Var3 = new rm2("END_DISPATCHED", 2);
        j = rm2Var3;
        k = new rm2[]{rm2Var, rm2Var2, rm2Var3};
    }

    public static rm2 valueOf(String str) {
        return (rm2) Enum.valueOf(rm2.class, str);
    }

    public static rm2[] values() {
        return (rm2[]) k.clone();
    }
}
