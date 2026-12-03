package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s11 {
    public static final s11 h;
    public static final s11 i;
    public static final s11 j;
    public static final /* synthetic */ s11[] k;

    static {
        s11 s11Var = new s11("Number", 0);
        h = s11Var;
        s11 s11Var2 = new s11("Color", 1);
        i = s11Var2;
        s11 s11Var3 = new s11("String", 2);
        j = s11Var3;
        k = new s11[]{s11Var, s11Var2, s11Var3};
    }

    public static s11 valueOf(String str) {
        return (s11) Enum.valueOf(s11.class, str);
    }

    public static s11[] values() {
        return (s11[]) k.clone();
    }
}
