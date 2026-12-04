package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vx0 {
    public static final /* synthetic */ vx0[] h = {new vx0("SHORT", 0), new vx0("NARROW", 1), new vx0("LONG", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    vx0 EF5;

    public static vx0 valueOf(String str) {
        return (vx0) Enum.valueOf(vx0.class, str);
    }

    public static vx0[] values() {
        return (vx0[]) h.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "short";
        }
        if (ordinal == 1) {
            return "narrow";
        }
        if (ordinal == 2) {
            return "long";
        }
        w82.a();
        return null;
    }
}
