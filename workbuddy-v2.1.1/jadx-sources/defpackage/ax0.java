package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ax0 {
    public static final ax0 h;
    public static final ax0 i;
    public static final ax0 j;
    public static final ax0 k;
    public static final ax0 l;
    public static final /* synthetic */ ax0[] m;

    static {
        ax0 ax0Var = new ax0("BASE", 0);
        h = ax0Var;
        ax0 ax0Var2 = new ax0("ACCENT", 1);
        i = ax0Var2;
        ax0 ax0Var3 = new ax0("CASE", 2);
        j = ax0Var3;
        ax0 ax0Var4 = new ax0("VARIANT", 3);
        k = ax0Var4;
        ax0 ax0Var5 = new ax0("LOCALE", 4);
        l = ax0Var5;
        m = new ax0[]{ax0Var, ax0Var2, ax0Var3, ax0Var4, ax0Var5};
    }

    public static ax0 valueOf(String str) {
        return (ax0) Enum.valueOf(ax0.class, str);
    }

    public static ax0[] values() {
        return (ax0[]) m.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "base";
        }
        if (ordinal == 1) {
            return "accent";
        }
        if (ordinal == 2) {
            return "case";
        }
        if (ordinal == 3) {
            return "variant";
        }
        if (ordinal == 4) {
            return "";
        }
        w82.a();
        return null;
    }
}
