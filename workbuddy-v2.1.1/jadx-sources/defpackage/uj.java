package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class uj {
    public static final uj h;
    public static final uj i;
    public static final uj j;
    public static final uj k;
    public static final /* synthetic */ uj[] l;

    static {
        uj ujVar = new uj("Init", 0);
        h = ujVar;
        uj ujVar2 = new uj("Creating", 1);
        i = ujVar2;
        uj ujVar3 = new uj("Success", 2);
        j = ujVar3;
        uj ujVar4 = new uj("Failure", 3);
        k = ujVar4;
        l = new uj[]{ujVar, ujVar2, ujVar3, ujVar4};
    }

    public static uj valueOf(String str) {
        return (uj) Enum.valueOf(uj.class, str);
    }

    public static uj[] values() {
        return (uj[]) l.clone();
    }
}
