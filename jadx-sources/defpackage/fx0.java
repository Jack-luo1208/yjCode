package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fx0 {
    public static final /* synthetic */ fx0[] h = {new fx0("BESTFIT", 0), new fx0("BASIC", 1)};

    /* JADX INFO: Fake field, exist only in values array */
    fx0 EF5;

    public static fx0 valueOf(String str) {
        return (fx0) Enum.valueOf(fx0.class, str);
    }

    public static fx0[] values() {
        return (fx0[]) h.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "best fit";
        }
        if (ordinal == 1) {
            return "basic";
        }
        w82.a();
        return null;
    }
}
