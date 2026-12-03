package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class p03 {
    public static final p03 h;
    public static final p03 i;
    public static final /* synthetic */ p03[] j;

    static {
        p03 p03Var = new p03("STALE", 0);
        h = p03Var;
        p03 p03Var2 = new p03("REPEATED", 1);
        i = p03Var2;
        j = new p03[]{p03Var, p03Var2};
    }

    public static p03 valueOf(String str) {
        return (p03) Enum.valueOf(p03.class, str);
    }

    public static p03[] values() {
        return (p03[]) j.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "stale";
        }
        if (ordinal == 1) {
            return "repeated";
        }
        ka1.a();
        return null;
    }
}
