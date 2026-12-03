package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yh0 {
    public static final yh0 h;
    public static final yh0 i;
    public static final /* synthetic */ yh0[] j;

    static {
        yh0 yh0Var = new yh0("READ", 0);
        h = yh0Var;
        yh0 yh0Var2 = new yh0("WRITE", 1);
        i = yh0Var2;
        j = new yh0[]{yh0Var, yh0Var2};
    }

    public static yh0 valueOf(String str) {
        return (yh0) Enum.valueOf(yh0.class, str);
    }

    public static yh0[] values() {
        return (yh0[]) j.clone();
    }
}
