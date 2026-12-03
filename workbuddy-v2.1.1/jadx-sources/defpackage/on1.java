package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class on1 {
    public static final /* synthetic */ on1[] i;
    public static final /* synthetic */ nd0 j;
    public final ql0 h;

    static {
        on1[] on1VarArr = {new on1("FINAL", 0, 0), new on1("OPEN", 1, 1), new on1("ABSTRACT", 2, 2), new on1("SEALED", 3, 3)};
        i = on1VarArr;
        j = new nd0(on1VarArr);
    }

    public on1(String str, int i2, int i3) {
        sl0 sl0Var = ul0.e;
        sl0Var.getClass();
        this.h = new ql0(sl0Var, i3);
    }

    public static on1 valueOf(String str) {
        return (on1) Enum.valueOf(on1.class, str);
    }

    public static on1[] values() {
        return (on1[]) i.clone();
    }
}
