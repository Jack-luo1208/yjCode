package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c40 {
    public static final c40 h;
    public static final /* synthetic */ c40[] i;

    /* JADX INFO: Fake field, exist only in values array */
    c40 EF0;

    static {
        c40 c40Var = new c40("WARNING", 0);
        c40 c40Var2 = new c40("ERROR", 1);
        h = c40Var2;
        i = new c40[]{c40Var, c40Var2, new c40("HIDDEN", 2)};
    }

    public static c40 valueOf(String str) {
        return (c40) Enum.valueOf(c40.class, str);
    }

    public static c40[] values() {
        return (c40[]) i.clone();
    }
}
