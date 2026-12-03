package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.jni.ArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptArrayBuffer;
import expo.modules.kotlin.jni.JavaScriptFunction;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.jni.worklets.Worklet;
import expo.modules.kotlin.types.ValueOrUndefined;
import java.util.List;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'j' uses external variables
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
public final class qy {
    public static final qy A;
    public static final qy B;
    public static final qy C;
    public static final qy D;
    public static final qy E;
    public static final qy F;
    public static final qy G;
    public static final qy H;
    public static final qy I;
    public static final qy J;
    public static final /* synthetic */ qy[] K;
    public static final qy j;
    public static final qy k;
    public static final qy l;
    public static final qy m;
    public static final qy n;
    public static final qy o;
    public static final qy p;
    public static final qy q;
    public static final qy r;
    public static final qy s;
    public static final qy t;
    public static final qy u;
    public static final qy v;
    public static final qy w;
    public static final qy x;
    public static final qy y;
    public static final qy z;
    public final p71 h;
    public final int i;

    static {
        bh2 bh2Var = ah2.a;
        qy qyVar = new qy("NONE", 0, bh2Var.b(Void.class), 0);
        j = qyVar;
        qy qyVar2 = new qy("DOUBLE", 1, bh2Var.b(Double.TYPE));
        k = qyVar2;
        Class cls = Integer.TYPE;
        qy qyVar3 = new qy("INT", 2, bh2Var.b(cls));
        l = qyVar3;
        qy qyVar4 = new qy("LONG", 3, bh2Var.b(Long.TYPE));
        m = qyVar4;
        qy qyVar5 = new qy("FLOAT", 4, bh2Var.b(Float.TYPE));
        n = qyVar5;
        qy qyVar6 = new qy("BOOLEAN", 5, bh2Var.b(Boolean.TYPE));
        o = qyVar6;
        qy qyVar7 = new qy("STRING", 6, bh2Var.b(String.class));
        p = qyVar7;
        qy qyVar8 = new qy("JS_OBJECT", 7, bh2Var.b(JavaScriptObject.class));
        q = qyVar8;
        qy qyVar9 = new qy("JS_VALUE", 8, bh2Var.b(JavaScriptValue.class));
        r = qyVar9;
        qy qyVar10 = new qy("READABLE_ARRAY", 9, bh2Var.b(ReadableArray.class));
        s = qyVar10;
        qy qyVar11 = new qy("READABLE_MAP", 10, bh2Var.b(ReadableMap.class));
        t = qyVar11;
        qy qyVar12 = new qy("UINT8_TYPED_ARRAY", 11, bh2Var.b(byte[].class));
        u = qyVar12;
        qy qyVar13 = new qy("TYPED_ARRAY", 12, bh2Var.b(y73.class));
        v = qyVar13;
        qy qyVar14 = new qy("PRIMITIVE_ARRAY", 13, bh2Var.b(Object[].class));
        w = qyVar14;
        qy qyVar15 = new qy("ARRAY", 14, bh2Var.b(Object[].class));
        x = qyVar15;
        qy qyVar16 = new qy("LIST", 15, bh2Var.b(List.class));
        y = qyVar16;
        qy qyVar17 = new qy("MAP", 16, bh2Var.b(Map.class));
        z = qyVar17;
        qy qyVar18 = new qy("VIEW_TAG", 17, bh2Var.b(cls));
        A = qyVar18;
        qy qyVar19 = new qy("SHARED_OBJECT_ID", 18, bh2Var.b(cls));
        B = qyVar19;
        qy qyVar20 = new qy("JS_FUNCTION", 19, bh2Var.b(JavaScriptFunction.class));
        C = qyVar20;
        qy qyVar21 = new qy("ANY", 20, bh2Var.b(Object.class));
        D = qyVar21;
        qy qyVar22 = new qy("NULLABLE", 21, bh2Var.b(Object.class));
        E = qyVar22;
        qy qyVar23 = new qy("VALUE_OR_UNDEFINED", 22, bh2Var.b(ValueOrUndefined.class));
        F = qyVar23;
        qy qyVar24 = new qy("JS_ARRAY_BUFFER", 23, bh2Var.b(JavaScriptArrayBuffer.class));
        G = qyVar24;
        qy qyVar25 = new qy("NATIVE_ARRAY_BUFFER", 24, bh2Var.b(NativeArrayBuffer.class));
        H = qyVar25;
        qy qyVar26 = new qy("SERIALIZABLE", 25, bh2Var.b(Worklet.class));
        I = qyVar26;
        qy qyVar27 = new qy("ARRAY_BUFFER", 26, bh2Var.b(ArrayBuffer.class));
        J = qyVar27;
        K = new qy[]{qyVar, qyVar2, qyVar3, qyVar4, qyVar5, qyVar6, qyVar7, qyVar8, qyVar9, qyVar10, qyVar11, qyVar12, qyVar13, qyVar14, qyVar15, qyVar16, qyVar17, qyVar18, qyVar19, qyVar20, qyVar21, qyVar22, qyVar23, qyVar24, qyVar25, qyVar26, qyVar27};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public qy(java.lang.String r4, int r5, defpackage.p71 r6) {
        /*
            r3 = this;
            int r0 = defpackage.wa2.g
            r1 = 1
            int r2 = r1 << r0
            int r0 = r0 + r1
            defpackage.wa2.g = r0
            r3.<init>(r4, r5, r6, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qy.<init>(java.lang.String, int, p71):void");
    }

    public qy(String str, int i, p71 p71Var, int i2) {
        this.h = p71Var;
        this.i = i2;
    }

    public static qy valueOf(String str) {
        return (qy) Enum.valueOf(qy.class, str);
    }

    public static qy[] values() {
        return (qy[]) K.clone();
    }
}
