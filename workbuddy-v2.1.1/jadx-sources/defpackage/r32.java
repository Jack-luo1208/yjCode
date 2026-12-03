package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r32 {
    public static final r32 h;
    public static final r32 i;
    public static final /* synthetic */ r32[] j;

    static {
        r32 r32Var = new r32("MAIN", 0);
        h = r32Var;
        r32 r32Var2 = new r32("DEFAULT", 1);
        i = r32Var2;
        j = new r32[]{r32Var, r32Var2};
    }

    public static r32 valueOf(String str) {
        return (r32) Enum.valueOf(r32.class, str);
    }

    public static r32[] values() {
        return (r32[]) j.clone();
    }
}
