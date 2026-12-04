package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class li3 {
    public static final li3 j;
    public static final li3 k;
    public static final ii3 l;
    public static final ji3 m;
    public static final li3 n;
    public static final /* synthetic */ li3[] o;
    public final mi3 h;
    public final int i;

    /* JADX INFO: Fake field, exist only in values array */
    li3 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    li3 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    li3 EF2;

    static {
        li3 li3Var = new li3("DOUBLE", 0, mi3.l, 1);
        li3 li3Var2 = new li3("FLOAT", 1, mi3.k, 5);
        mi3 mi3Var = mi3.j;
        li3 li3Var3 = new li3("INT64", 2, mi3Var, 0);
        li3 li3Var4 = new li3("UINT64", 3, mi3Var, 0);
        mi3 mi3Var2 = mi3.i;
        li3 li3Var5 = new li3("INT32", 4, mi3Var2, 0);
        j = li3Var5;
        li3 li3Var6 = new li3("FIXED64", 5, mi3Var, 1);
        li3 li3Var7 = new li3("FIXED32", 6, mi3Var2, 5);
        li3 li3Var8 = new li3("BOOL", 7, mi3.m, 0);
        k = li3Var8;
        hi3 hi3Var = new hi3("STRING", 8, mi3.n, 2);
        mi3 mi3Var3 = mi3.q;
        ii3 ii3Var = new ii3("GROUP", 9, mi3Var3, 3);
        l = ii3Var;
        ji3 ji3Var = new ji3("MESSAGE", 10, mi3Var3, 2);
        m = ji3Var;
        ki3 ki3Var = new ki3("BYTES", 11, mi3.o, 2);
        li3 li3Var9 = new li3("UINT32", 12, mi3Var2, 0);
        li3 li3Var10 = new li3("ENUM", 13, mi3.p, 0);
        n = li3Var10;
        o = new li3[]{li3Var, li3Var2, li3Var3, li3Var4, li3Var5, li3Var6, li3Var7, li3Var8, hi3Var, ii3Var, ji3Var, ki3Var, li3Var9, li3Var10, new li3("SFIXED32", 14, mi3Var2, 5), new li3("SFIXED64", 15, mi3Var, 1), new li3("SINT32", 16, mi3Var2, 0), new li3("SINT64", 17, mi3Var, 0)};
    }

    public li3(String str, int i, mi3 mi3Var, int i2) {
        this.h = mi3Var;
        this.i = i2;
    }

    public static li3 valueOf(String str) {
        return (li3) Enum.valueOf(li3.class, str);
    }

    public static li3[] values() {
        return (li3[]) o.clone();
    }

    public boolean a() {
        return !(this instanceof hi3);
    }
}
