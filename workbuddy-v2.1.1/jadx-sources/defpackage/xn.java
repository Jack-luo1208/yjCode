package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xn {
    public static final xn h;
    public static final /* synthetic */ xn[] i;

    static {
        xn xnVar = new xn("FOR_SUBTYPING", 0);
        h = xnVar;
        i = new xn[]{xnVar, new xn("FOR_INCORPORATION", 1), new xn("FROM_EXPRESSION", 2)};
    }

    public static xn valueOf(String str) {
        return (xn) Enum.valueOf(xn.class, str);
    }

    public static xn[] values() {
        return (xn[]) i.clone();
    }
}
