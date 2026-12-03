package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ol1 {
    public static final /* synthetic */ ol1[] i;
    public static final /* synthetic */ nd0 j;
    public final ql0 h;

    static {
        ol1[] ol1VarArr = {new ol1("DECLARATION", 0, 0), new ol1("FAKE_OVERRIDE", 1, 1), new ol1("DELEGATION", 2, 2), new ol1("SYNTHESIZED", 3, 3)};
        i = ol1VarArr;
        j = new nd0(ol1VarArr);
    }

    public ol1(String str, int i2, int i3) {
        sl0 sl0Var = ul0.p;
        sl0Var.getClass();
        this.h = new ql0(sl0Var, i3);
    }

    public static ol1 valueOf(String str) {
        return (ol1) Enum.valueOf(ol1.class, str);
    }

    public static ol1[] values() {
        return (ol1[]) i.clone();
    }
}
