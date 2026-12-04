package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mx0 {
    public static final mx0 h;
    public static final /* synthetic */ mx0[] i;

    /* JADX INFO: Fake field, exist only in values array */
    mx0 EF0;

    static {
        mx0 mx0Var = new mx0("LONG", 0);
        mx0 mx0Var2 = new mx0("LONGOFFSET", 1);
        mx0 mx0Var3 = new mx0("LONGGENERIC", 2);
        mx0 mx0Var4 = new mx0("SHORT", 3);
        mx0 mx0Var5 = new mx0("SHORTOFFSET", 4);
        mx0 mx0Var6 = new mx0("SHORTGENERIC", 5);
        mx0 mx0Var7 = new mx0("UNDEFINED", 6);
        h = mx0Var7;
        i = new mx0[]{mx0Var, mx0Var2, mx0Var3, mx0Var4, mx0Var5, mx0Var6, mx0Var7};
    }

    public static mx0 valueOf(String str) {
        return (mx0) Enum.valueOf(mx0.class, str);
    }

    public static mx0[] values() {
        return (mx0[]) i.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        switch (ordinal()) {
            case 0:
                return "long";
            case 1:
                return "longOffset";
            case 2:
                return "longGeneric";
            case 3:
                return "short";
            case 4:
                return "shortOffset";
            case BinaryTag.DOUBLE /* 5 */:
                return "shortGeneric";
            case BinaryTag.LIST /* 6 */:
                return "";
            default:
                w82.a();
                return null;
        }
    }
}
