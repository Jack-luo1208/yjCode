package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zw0 {
    public static final /* synthetic */ zw0[] h = {new zw0("UPPER", 0), new zw0("LOWER", 1), new zw0("FALSE", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    zw0 EF5;

    public static zw0 valueOf(String str) {
        return (zw0) Enum.valueOf(zw0.class, str);
    }

    public static zw0[] values() {
        return (zw0[]) h.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "upper";
        }
        if (ordinal == 1) {
            return "lower";
        }
        if (ordinal == 2) {
            return "false";
        }
        w82.a();
        return null;
    }
}
