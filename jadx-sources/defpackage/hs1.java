package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hs1 {
    public static final hs1 h;
    public static final hs1 i;
    public static final hs1 j;
    public static final hs1 k;
    public static final hs1 l;
    public static final hs1 m;
    public static final hs1 n;
    public static final hs1 o;
    public static final /* synthetic */ hs1[] p;

    /* JADX INFO: Fake field, exist only in values array */
    hs1 EF1;

    static {
        hs1 hs1Var = new hs1("FROM_IDE", 0);
        hs1 hs1Var2 = new hs1("FROM_BACKEND", 1);
        hs1 hs1Var3 = new hs1("FROM_TEST", 2);
        hs1 hs1Var4 = new hs1("FROM_BUILTINS", 3);
        h = hs1Var4;
        hs1 hs1Var5 = new hs1("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        hs1 hs1Var6 = new hs1("WHEN_CHECK_OVERRIDES", 5);
        hs1 hs1Var7 = new hs1("FOR_SCRIPT", 6);
        hs1 hs1Var8 = new hs1("FROM_REFLECTION", 7);
        i = hs1Var8;
        hs1 hs1Var9 = new hs1("WHEN_RESOLVE_DECLARATION", 8);
        hs1 hs1Var10 = new hs1("WHEN_GET_DECLARATION_SCOPE", 9);
        hs1 hs1Var11 = new hs1("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        hs1 hs1Var12 = new hs1("FOR_ALREADY_TRACKED", 11);
        j = hs1Var12;
        hs1 hs1Var13 = new hs1("WHEN_GET_ALL_DESCRIPTORS", 12);
        k = hs1Var13;
        hs1 hs1Var14 = new hs1("WHEN_TYPING", 13);
        hs1 hs1Var15 = new hs1("WHEN_GET_SUPER_MEMBERS", 14);
        l = hs1Var15;
        hs1 hs1Var16 = new hs1("FOR_NON_TRACKED_SCOPE", 15);
        m = hs1Var16;
        hs1 hs1Var17 = new hs1("FROM_SYNTHETIC_SCOPE", 16);
        hs1 hs1Var18 = new hs1("FROM_DESERIALIZATION", 17);
        n = hs1Var18;
        hs1 hs1Var19 = new hs1("FROM_JAVA_LOADER", 18);
        o = hs1Var19;
        p = new hs1[]{hs1Var, hs1Var2, hs1Var3, hs1Var4, hs1Var5, hs1Var6, hs1Var7, hs1Var8, hs1Var9, hs1Var10, hs1Var11, hs1Var12, hs1Var13, hs1Var14, hs1Var15, hs1Var16, hs1Var17, hs1Var18, hs1Var19, new hs1("WHEN_GET_LOCAL_VARIABLE", 19), new hs1("WHEN_FIND_BY_FQNAME", 20), new hs1("WHEN_GET_COMPANION_OBJECT", 21), new hs1("FOR_DEFAULT_IMPORTS", 22)};
    }

    public static hs1 valueOf(String str) {
        return (hs1) Enum.valueOf(hs1.class, str);
    }

    public static hs1[] values() {
        return (hs1[]) p.clone();
    }
}
