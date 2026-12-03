package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fy {
    public static final fy h;
    public static final fy i;
    public static final fy j;
    public static final /* synthetic */ fy[] k;

    static {
        fy fyVar = new fy("COROUTINE_SUSPENDED", 0);
        h = fyVar;
        fy fyVar2 = new fy("UNDECIDED", 1);
        i = fyVar2;
        fy fyVar3 = new fy("RESUMED", 2);
        j = fyVar3;
        k = new fy[]{fyVar, fyVar2, fyVar3};
    }

    public static fy valueOf(String str) {
        return (fy) Enum.valueOf(fy.class, str);
    }

    public static fy[] values() {
        return (fy[]) k.clone();
    }
}
