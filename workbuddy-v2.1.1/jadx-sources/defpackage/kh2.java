package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kh2 {
    public static final kh2 h;
    public static final /* synthetic */ kh2[] i;

    /* JADX INFO: Fake field, exist only in values array */
    kh2 EF0;

    static {
        kh2 kh2Var = new kh2("EXPERIMENTAL", 0);
        kh2 kh2Var2 = new kh2("CANARY", 1);
        kh2 kh2Var3 = new kh2("STABLE", 2);
        h = kh2Var3;
        i = new kh2[]{kh2Var, kh2Var2, kh2Var3};
    }

    public static kh2 valueOf(String str) {
        return (kh2) Enum.valueOf(kh2.class, str);
    }

    public static kh2[] values() {
        return (kh2[]) i.clone();
    }
}
