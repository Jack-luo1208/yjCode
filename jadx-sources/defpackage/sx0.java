package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sx0 {
    public static final sx0 h;
    public static final sx0 i;
    public static final sx0 j;
    public static final /* synthetic */ sx0[] k;

    /* JADX INFO: Fake field, exist only in values array */
    sx0 EF0;

    static {
        sx0 sx0Var = new sx0("STANDARD", 0);
        sx0 sx0Var2 = new sx0("SCIENTIFIC", 1);
        h = sx0Var2;
        sx0 sx0Var3 = new sx0("ENGINEERING", 2);
        i = sx0Var3;
        sx0 sx0Var4 = new sx0("COMPACT", 3);
        j = sx0Var4;
        k = new sx0[]{sx0Var, sx0Var2, sx0Var3, sx0Var4};
    }

    public static sx0 valueOf(String str) {
        return (sx0) Enum.valueOf(sx0.class, str);
    }

    public static sx0[] values() {
        return (sx0[]) k.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "standard";
        }
        if (ordinal == 1) {
            return "scientific";
        }
        if (ordinal == 2) {
            return "engineering";
        }
        if (ordinal == 3) {
            return "compact";
        }
        w82.a();
        return null;
    }
}
