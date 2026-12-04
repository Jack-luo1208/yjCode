package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nm2 {
    public static final nm2 h;
    public static final nm2 i;
    public static final nm2 j;
    public static final nm2 k;
    public static final /* synthetic */ nm2[] l;

    static {
        nm2 nm2Var = new nm2("PUSH", 0);
        h = nm2Var;
        nm2 nm2Var2 = new nm2("MODAL", 1);
        i = nm2Var2;
        nm2 nm2Var3 = new nm2("TRANSPARENT_MODAL", 2);
        j = nm2Var3;
        nm2 nm2Var4 = new nm2("FORM_SHEET", 3);
        k = nm2Var4;
        l = new nm2[]{nm2Var, nm2Var2, nm2Var3, nm2Var4};
    }

    public static nm2 valueOf(String str) {
        return (nm2) Enum.valueOf(nm2.class, str);
    }

    public static nm2[] values() {
        return (nm2[]) l.clone();
    }
}
