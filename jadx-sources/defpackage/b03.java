package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b03 {
    public static final b03 h;
    public static final b03 i;
    public static final /* synthetic */ b03[] j;

    static {
        b03 b03Var = new b03("USER", 0);
        h = b03Var;
        b03 b03Var2 = new b03("PROGRAMMATIC_JS", 1);
        i = b03Var2;
        j = new b03[]{b03Var, b03Var2, new b03("PROGRAMMATIC_NATIVE", 2)};
    }

    public static b03 valueOf(String str) {
        return (b03) Enum.valueOf(b03.class, str);
    }

    public static b03[] values() {
        return (b03[]) j.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "user";
        }
        if (ordinal == 1) {
            return "programmatic-js";
        }
        if (ordinal == 2) {
            return "programmatic-native";
        }
        ka1.a();
        return null;
    }
}
