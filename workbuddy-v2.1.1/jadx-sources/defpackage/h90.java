package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class h90 {
    public static final h90 h;
    public static final h90 i;
    public static final h90 j;
    public static final /* synthetic */ h90[] k;

    static {
        h90 h90Var = new h90("ALWAYS", 0);
        h = h90Var;
        h90 h90Var2 = new h90("AUTO", 1);
        i = h90Var2;
        h90 h90Var3 = new h90("NEVER", 2);
        j = h90Var3;
        k = new h90[]{h90Var, h90Var2, h90Var3};
    }

    public static h90 valueOf(String str) {
        return (h90) Enum.valueOf(h90.class, str);
    }

    public static h90[] values() {
        return (h90[]) k.clone();
    }
}
