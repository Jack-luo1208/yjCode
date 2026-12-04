package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class rh2 {
    public static final qh2 h;
    public static final ph2 i;
    public static final /* synthetic */ rh2[] j;

    static {
        qh2 qh2Var = new qh2();
        h = qh2Var;
        ph2 ph2Var = new ph2();
        i = ph2Var;
        j = new rh2[]{qh2Var, ph2Var};
    }

    public static rh2 valueOf(String str) {
        return (rh2) Enum.valueOf(rh2.class, str);
    }

    public static rh2[] values() {
        return (rh2[]) j.clone();
    }

    public abstract String a(String str);
}
