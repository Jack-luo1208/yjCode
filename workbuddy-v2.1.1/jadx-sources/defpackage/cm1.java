package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cm1 {
    public static final cm1 h;
    public static final cm1 i;
    public static final cm1 j;
    public static final cm1 k;
    public static final cm1 l;
    public static final /* synthetic */ cm1[] m;

    static {
        cm1 cm1Var = new cm1("OnCloseToDalvikHeapLimit", 0);
        h = cm1Var;
        cm1 cm1Var2 = new cm1("OnSystemMemoryCriticallyLowWhileAppInForeground", 1);
        i = cm1Var2;
        cm1 cm1Var3 = new cm1("OnSystemLowMemoryWhileAppInForeground", 2);
        j = cm1Var3;
        cm1 cm1Var4 = new cm1("OnSystemLowMemoryWhileAppInBackgroundLowSeverity", 3);
        k = cm1Var4;
        cm1 cm1Var5 = new cm1("OnSystemModerateMemory", 4);
        cm1 cm1Var6 = new cm1("OnAppBackgrounded", 5);
        l = cm1Var6;
        m = new cm1[]{cm1Var, cm1Var2, cm1Var3, cm1Var4, cm1Var5, cm1Var6, new cm1("OnJavaMemoryRed", 6), new cm1("OnJavaMemoryYellow", 7), new cm1("OnSystemMemoryRed", 8), new cm1("OnSystemMemoryYellow", 9), new cm1("OnAddressSpaceMemoryRed", 10), new cm1("OnSystemUiHidden", 11)};
    }

    public static cm1 valueOf(String str) {
        return (cm1) Enum.valueOf(cm1.class, str);
    }

    public static cm1[] values() {
        return (cm1[]) m.clone();
    }
}
