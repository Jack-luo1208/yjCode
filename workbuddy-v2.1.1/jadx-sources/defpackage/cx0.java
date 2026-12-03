package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cx0 {
    public static final cx0 h;
    public static final /* synthetic */ cx0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    cx0 EF0;

    static {
        cx0 cx0Var = new cx0("FULL", 0);
        cx0 cx0Var2 = new cx0("LONG", 1);
        cx0 cx0Var3 = new cx0("MEDIUM", 2);
        cx0 cx0Var4 = new cx0("SHORT", 3);
        cx0 cx0Var5 = new cx0("UNDEFINED", 4);
        h = cx0Var5;
        i = new cx0[]{cx0Var, cx0Var2, cx0Var3, cx0Var4, cx0Var5};
    }

    public static cx0 valueOf(String str) {
        return (cx0) Enum.valueOf(cx0.class, str);
    }

    public static cx0[] values() {
        return (cx0[]) i.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "full";
        }
        if (ordinal == 1) {
            return "long";
        }
        if (ordinal == 2) {
            return "medium";
        }
        if (ordinal == 3) {
            return "short";
        }
        if (ordinal == 4) {
            return "";
        }
        w82.a();
        return null;
    }
}
