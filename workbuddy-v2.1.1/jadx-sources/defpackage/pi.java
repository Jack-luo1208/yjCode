package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pi {
    public static final ks1 h;
    public static final pi i;
    public static final pi j;
    public static final pi k;
    public static final /* synthetic */ pi[] l;

    static {
        pi piVar = new pi("SOLID", 0);
        i = piVar;
        pi piVar2 = new pi("DASHED", 1);
        j = piVar2;
        pi piVar3 = new pi("DOTTED", 2);
        k = piVar3;
        l = new pi[]{piVar, piVar2, piVar3};
        h = new ks1(13);
    }

    public static pi valueOf(String str) {
        return (pi) Enum.valueOf(pi.class, str);
    }

    public static pi[] values() {
        return (pi[]) l.clone();
    }
}
