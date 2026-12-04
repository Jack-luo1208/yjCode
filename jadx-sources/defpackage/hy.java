package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hy {
    public static final hy h;
    public static final hy i;
    public static final hy j;
    public static final /* synthetic */ hy[] k;

    static {
        hy hyVar = new hy("DEFAULT", 0);
        h = hyVar;
        hy hyVar2 = new hy("LAZY", 1);
        i = hyVar2;
        hy hyVar3 = new hy("ATOMIC", 2);
        hy hyVar4 = new hy("UNDISPATCHED", 3);
        j = hyVar4;
        k = new hy[]{hyVar, hyVar2, hyVar3, hyVar4};
    }

    public static hy valueOf(String str) {
        return (hy) Enum.valueOf(hy.class, str);
    }

    public static hy[] values() {
        return (hy[]) k.clone();
    }
}
