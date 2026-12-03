package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class yq0 {
    public static final yq0 h;
    public static final yq0 i;
    public static final yq0 j;
    public static final /* synthetic */ yq0[] k;

    static {
        yq0 yq0Var = new yq0("SUCCESS", 0);
        h = yq0Var;
        yq0 yq0Var2 = new yq0("NEAREST", 1);
        i = yq0Var2;
        yq0 yq0Var3 = new yq0("MISSING", 2);
        j = yq0Var3;
        k = new yq0[]{yq0Var, yq0Var2, yq0Var3};
    }

    public static yq0 valueOf(String str) {
        return (yq0) Enum.valueOf(yq0.class, str);
    }

    public static yq0[] values() {
        return (yq0[]) k.clone();
    }
}
