package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class jx0 {
    public static final jx0 h;
    public static final /* synthetic */ jx0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    jx0 EF0;

    static {
        jx0 jx0Var = new jx0("NUMERIC", 0);
        jx0 jx0Var2 = new jx0("DIGIT2", 1);
        jx0 jx0Var3 = new jx0("LONG", 2);
        jx0 jx0Var4 = new jx0("SHORT", 3);
        jx0 jx0Var5 = new jx0("NARROW", 4);
        jx0 jx0Var6 = new jx0("UNDEFINED", 5);
        h = jx0Var6;
        i = new jx0[]{jx0Var, jx0Var2, jx0Var3, jx0Var4, jx0Var5, jx0Var6};
    }

    public static jx0 valueOf(String str) {
        return (jx0) Enum.valueOf(jx0.class, str);
    }

    public static jx0[] values() {
        return (jx0[]) i.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "numeric";
        }
        if (ordinal == 1) {
            return "2-digit";
        }
        if (ordinal == 2) {
            return "long";
        }
        if (ordinal == 3) {
            return "short";
        }
        if (ordinal == 4) {
            return "narrow";
        }
        if (ordinal == 5) {
            return "";
        }
        w82.a();
        return null;
    }
}
