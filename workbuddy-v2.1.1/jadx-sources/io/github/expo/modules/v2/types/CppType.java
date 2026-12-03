package io.github.expo.modules.v2.types;

import defpackage.mc;
import defpackage.st2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087@\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0080\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0080\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\"\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b+\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f\u0088\u0001\u0002¨\u0006-"}, d2 = {"Lio/github/expo/modules/v2/types/CppType;", "", "code", "", "constructor-impl", "(I)I", "getCode", "()I", "nullable", "isNullable", "", "nullable-IpqU398", "(IZ)I", "plus", "Lio/github/expo/modules/v2/types/TypeCodes;", "tail", "plus-wHJnekk", "(I[I)[I", "schemaId", "Lio/github/expo/modules/v2/records/SchemaId;", "plus-xzi7F-U$react_release", "(II)[I", "classId", "Lio/github/expo/modules/v2/sharedobjects/SharedClassId;", "plus-SrtlfEY$react_release", "toTypeCodes", "toTypeCodes-pj4Pta4", "(I)[I", "codeWithoutHeader", "getCodeWithoutHeader-impl", "isNullable-impl", "(I)Z", "usesBuffer", "getUsesBuffer-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "equals", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "Companion", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CppType {
    public static final int HEAD_FLAGS = 768;
    public static final int NULLABLE = 256;
    public static final int USES_BUFFER = 512;
    private final int code;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int BOOLEAN = m197constructorimpl(0);
    private static final int STRING = m197constructorimpl(1);
    private static final int INT = m197constructorimpl(2);
    private static final int LONG = m197constructorimpl(3);
    private static final int FLOAT = m197constructorimpl(4);
    private static final int DOUBLE = m197constructorimpl(5);
    private static final int LIST = m197constructorimpl(6);
    private static final int MAP = m197constructorimpl(7);
    private static final int ANY = m197constructorimpl(8);
    private static final int DOUBLE_ARRAY = m197constructorimpl(9);
    private static final int INT_ARRAY = m197constructorimpl(10);
    private static final int LONG_ARRAY = m197constructorimpl(11);
    private static final int FLOAT_ARRAY = m197constructorimpl(12);
    private static final int BOOLEAN_ARRAY = m197constructorimpl(13);
    private static final int BYTE_ARRAY = m197constructorimpl(14);
    private static final int RECORD = m197constructorimpl(15);
    private static final int JS_VALUE = m197constructorimpl(16);
    private static final int JS_OBJECT = m197constructorimpl(17);
    private static final int UNIT = m197constructorimpl(18);
    private static final int BOX_INT = m197constructorimpl(19);
    private static final int BOX_BOOLEAN = m197constructorimpl(20);
    private static final int BOX_LONG = m197constructorimpl(21);
    private static final int BOX_FLOAT = m197constructorimpl(22);
    private static final int BOX_DOUBLE = m197constructorimpl(23);
    private static final int SHARED_OBJECT = m197constructorimpl(24);

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0013\u0010\r\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0013\u0010\u000f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0018\u0010\u0007R\u0013\u0010\u0019\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001a\u0010\u0007R\u0013\u0010\u001b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001c\u0010\u0007R\u0013\u0010\u001d\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001e\u0010\u0007R\u0013\u0010\u001f\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b \u0010\u0007R\u0013\u0010!\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\"\u0010\u0007R\u0013\u0010#\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b$\u0010\u0007R\u0013\u0010%\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b&\u0010\u0007R\u0013\u0010'\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b(\u0010\u0007R\u0013\u0010)\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b*\u0010\u0007R\u0013\u0010+\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b,\u0010\u0007R\u0013\u0010-\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b.\u0010\u0007R\u0013\u0010/\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b0\u0010\u0007R\u0013\u00101\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b2\u0010\u0007R\u0013\u00103\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b4\u0010\u0007R\u0013\u00105\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b6\u0010\u0007R\u0013\u00107\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b8\u0010\u0007R\u000e\u00109\u001a\u00020:X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020:X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020:X\u0080T¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lio/github/expo/modules/v2/types/CppType$Companion;", "", "<init>", "()V", "BOOLEAN", "Lio/github/expo/modules/v2/types/CppType;", "getBOOLEAN-z4oZP-Q", "()I", "I", "STRING", "getSTRING-z4oZP-Q", "INT", "getINT-z4oZP-Q", "LONG", "getLONG-z4oZP-Q", "FLOAT", "getFLOAT-z4oZP-Q", "DOUBLE", "getDOUBLE-z4oZP-Q", "LIST", "getLIST-z4oZP-Q", "MAP", "getMAP-z4oZP-Q", "ANY", "getANY-z4oZP-Q", "DOUBLE_ARRAY", "getDOUBLE_ARRAY-z4oZP-Q", "INT_ARRAY", "getINT_ARRAY-z4oZP-Q", "LONG_ARRAY", "getLONG_ARRAY-z4oZP-Q", "FLOAT_ARRAY", "getFLOAT_ARRAY-z4oZP-Q", "BOOLEAN_ARRAY", "getBOOLEAN_ARRAY-z4oZP-Q", "BYTE_ARRAY", "getBYTE_ARRAY-z4oZP-Q", "RECORD", "getRECORD-z4oZP-Q", "JS_VALUE", "getJS_VALUE-z4oZP-Q", "JS_OBJECT", "getJS_OBJECT-z4oZP-Q", "UNIT", "getUNIT-z4oZP-Q", "BOX_INT", "getBOX_INT-z4oZP-Q", "BOX_BOOLEAN", "getBOX_BOOLEAN-z4oZP-Q", "BOX_LONG", "getBOX_LONG-z4oZP-Q", "BOX_FLOAT", "getBOX_FLOAT-z4oZP-Q", "BOX_DOUBLE", "getBOX_DOUBLE-z4oZP-Q", "SHARED_OBJECT", "getSHARED_OBJECT-z4oZP-Q", "NULLABLE", "", "USES_BUFFER", "HEAD_FLAGS", "react_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: getANY-z4oZP-Q, reason: not valid java name */
        public final int m212getANYz4oZPQ() {
            return CppType.ANY;
        }

        /* renamed from: getBOOLEAN-z4oZP-Q, reason: not valid java name */
        public final int m213getBOOLEANz4oZPQ() {
            return CppType.BOOLEAN;
        }

        /* renamed from: getBOOLEAN_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m214getBOOLEAN_ARRAYz4oZPQ() {
            return CppType.BOOLEAN_ARRAY;
        }

        /* renamed from: getBOX_BOOLEAN-z4oZP-Q, reason: not valid java name */
        public final int m215getBOX_BOOLEANz4oZPQ() {
            return CppType.BOX_BOOLEAN;
        }

        /* renamed from: getBOX_DOUBLE-z4oZP-Q, reason: not valid java name */
        public final int m216getBOX_DOUBLEz4oZPQ() {
            return CppType.BOX_DOUBLE;
        }

        /* renamed from: getBOX_FLOAT-z4oZP-Q, reason: not valid java name */
        public final int m217getBOX_FLOATz4oZPQ() {
            return CppType.BOX_FLOAT;
        }

        /* renamed from: getBOX_INT-z4oZP-Q, reason: not valid java name */
        public final int m218getBOX_INTz4oZPQ() {
            return CppType.BOX_INT;
        }

        /* renamed from: getBOX_LONG-z4oZP-Q, reason: not valid java name */
        public final int m219getBOX_LONGz4oZPQ() {
            return CppType.BOX_LONG;
        }

        /* renamed from: getBYTE_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m220getBYTE_ARRAYz4oZPQ() {
            return CppType.BYTE_ARRAY;
        }

        /* renamed from: getDOUBLE-z4oZP-Q, reason: not valid java name */
        public final int m221getDOUBLEz4oZPQ() {
            return CppType.DOUBLE;
        }

        /* renamed from: getDOUBLE_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m222getDOUBLE_ARRAYz4oZPQ() {
            return CppType.DOUBLE_ARRAY;
        }

        /* renamed from: getFLOAT-z4oZP-Q, reason: not valid java name */
        public final int m223getFLOATz4oZPQ() {
            return CppType.FLOAT;
        }

        /* renamed from: getFLOAT_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m224getFLOAT_ARRAYz4oZPQ() {
            return CppType.FLOAT_ARRAY;
        }

        /* renamed from: getINT-z4oZP-Q, reason: not valid java name */
        public final int m225getINTz4oZPQ() {
            return CppType.INT;
        }

        /* renamed from: getINT_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m226getINT_ARRAYz4oZPQ() {
            return CppType.INT_ARRAY;
        }

        /* renamed from: getJS_OBJECT-z4oZP-Q, reason: not valid java name */
        public final int m227getJS_OBJECTz4oZPQ() {
            return CppType.JS_OBJECT;
        }

        /* renamed from: getJS_VALUE-z4oZP-Q, reason: not valid java name */
        public final int m228getJS_VALUEz4oZPQ() {
            return CppType.JS_VALUE;
        }

        /* renamed from: getLIST-z4oZP-Q, reason: not valid java name */
        public final int m229getLISTz4oZPQ() {
            return CppType.LIST;
        }

        /* renamed from: getLONG-z4oZP-Q, reason: not valid java name */
        public final int m230getLONGz4oZPQ() {
            return CppType.LONG;
        }

        /* renamed from: getLONG_ARRAY-z4oZP-Q, reason: not valid java name */
        public final int m231getLONG_ARRAYz4oZPQ() {
            return CppType.LONG_ARRAY;
        }

        /* renamed from: getMAP-z4oZP-Q, reason: not valid java name */
        public final int m232getMAPz4oZPQ() {
            return CppType.MAP;
        }

        /* renamed from: getRECORD-z4oZP-Q, reason: not valid java name */
        public final int m233getRECORDz4oZPQ() {
            return CppType.RECORD;
        }

        /* renamed from: getSHARED_OBJECT-z4oZP-Q, reason: not valid java name */
        public final int m234getSHARED_OBJECTz4oZPQ() {
            return CppType.SHARED_OBJECT;
        }

        /* renamed from: getSTRING-z4oZP-Q, reason: not valid java name */
        public final int m235getSTRINGz4oZPQ() {
            return CppType.STRING;
        }

        /* renamed from: getUNIT-z4oZP-Q, reason: not valid java name */
        public final int m236getUNITz4oZPQ() {
            return CppType.UNIT;
        }
    }

    private /* synthetic */ CppType(int i) {
        this.code = i;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ CppType m196boximpl(int i) {
        return new CppType(i);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m197constructorimpl(int i) {
        return i;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m198equalsimpl(int i, Object obj) {
        return (obj instanceof CppType) && i == ((CppType) obj).m211unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m199equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* renamed from: getCodeWithoutHeader-impl, reason: not valid java name */
    public static final int m200getCodeWithoutHeaderimpl(int i) {
        return i & (-769);
    }

    /* renamed from: getUsesBuffer-impl, reason: not valid java name */
    public static final boolean m201getUsesBufferimpl(int i) {
        return (i & 512) != 0;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m202hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* renamed from: isNullable-impl, reason: not valid java name */
    public static final boolean m203isNullableimpl(int i) {
        return (i & 256) != 0;
    }

    /* renamed from: nullable-IpqU398, reason: not valid java name */
    public static final int m204nullableIpqU398(int i, boolean z) {
        return z ? m197constructorimpl(i | 256) : i;
    }

    /* renamed from: nullable-IpqU398$default, reason: not valid java name */
    public static /* synthetic */ int m205nullableIpqU398$default(int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        return m204nullableIpqU398(i, z);
    }

    /* renamed from: plus-wHJnekk, reason: not valid java name */
    public static final int[] m207pluswHJnekk(int i, int[] iArr) {
        iArr.getClass();
        int[] iArr2 = new int[TypeCodes.m245getSizeimpl(iArr) + 1];
        iArr2[0] = i;
        mc.g0(0, 12, iArr, iArr2);
        return TypeCodes.m238constructorimpl(iArr2);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m209toStringimpl(int i) {
        int m197constructorimpl = m197constructorimpl(m200getCodeWithoutHeaderimpl(i));
        return st2.k(m199equalsimpl0(m197constructorimpl, BOOLEAN) ? "boolean" : m199equalsimpl0(m197constructorimpl, STRING) ? "string" : m199equalsimpl0(m197constructorimpl, INT) ? "int" : m199equalsimpl0(m197constructorimpl, LONG) ? "long" : m199equalsimpl0(m197constructorimpl, FLOAT) ? "float" : m199equalsimpl0(m197constructorimpl, DOUBLE) ? "double" : m199equalsimpl0(m197constructorimpl, LIST) ? "list" : m199equalsimpl0(m197constructorimpl, MAP) ? "map" : m199equalsimpl0(m197constructorimpl, ANY) ? "any" : m199equalsimpl0(m197constructorimpl, DOUBLE_ARRAY) ? "double_array" : m199equalsimpl0(m197constructorimpl, INT_ARRAY) ? "int_array" : m199equalsimpl0(m197constructorimpl, LONG_ARRAY) ? "long_array" : m199equalsimpl0(m197constructorimpl, FLOAT_ARRAY) ? "float_array" : m199equalsimpl0(m197constructorimpl, BOOLEAN_ARRAY) ? "boolean_array" : m199equalsimpl0(m197constructorimpl, BYTE_ARRAY) ? "byte_array" : m199equalsimpl0(m197constructorimpl, RECORD) ? "record" : m199equalsimpl0(m197constructorimpl, JS_VALUE) ? "js_value" : m199equalsimpl0(m197constructorimpl, JS_OBJECT) ? "js_object" : m199equalsimpl0(m197constructorimpl, UNIT) ? "unit" : m199equalsimpl0(m197constructorimpl, BOX_INT) ? "box_int" : m199equalsimpl0(m197constructorimpl, BOX_BOOLEAN) ? "box_boolean" : m199equalsimpl0(m197constructorimpl, BOX_LONG) ? "box_long" : m199equalsimpl0(m197constructorimpl, BOX_FLOAT) ? "box_float" : m199equalsimpl0(m197constructorimpl, BOX_DOUBLE) ? "box_double" : m199equalsimpl0(m197constructorimpl, SHARED_OBJECT) ? "shared_object" : st2.g("unknown(code=", i, ")"), m203isNullableimpl(i) ? "?" : "", m201getUsesBufferimpl(i) ? " (buffered)" : "");
    }

    /* renamed from: toTypeCodes-pj4Pta4, reason: not valid java name */
    public static final int[] m210toTypeCodespj4Pta4(int i) {
        return TypeCodes.INSTANCE.m254ofDWjln38(i);
    }

    public boolean equals(Object obj) {
        return m198equalsimpl(this.code, obj);
    }

    public final int getCode() {
        return this.code;
    }

    public int hashCode() {
        return m202hashCodeimpl(this.code);
    }

    public String toString() {
        return m209toStringimpl(this.code);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m211unboximpl() {
        return this.code;
    }
}
