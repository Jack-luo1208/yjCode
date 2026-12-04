package defpackage;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import io.github.expo.kolibri.binary.BinaryTag;
import java.net.URL;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class f7 implements jr0 {
    public final /* synthetic */ int h;
    public static final f7 i = new f7(0);
    public static final f7 j = new f7(1);
    public static final f7 k = new f7(2);
    public static final f7 l = new f7(3);
    public static final f7 m = new f7(4);
    public static final f7 n = new f7(5);
    public static final f7 o = new f7(6);
    public static final f7 p = new f7(7);
    public static final f7 q = new f7(8);
    public static final f7 r = new f7(9);
    public static final f7 s = new f7(10);
    public static final f7 t = new f7(11);
    public static final f7 u = new f7(12);
    public static final f7 v = new f7(13);
    public static final f7 w = new f7(14);
    public static final f7 x = new f7(15);
    public static final f7 y = new f7(16);
    public static final f7 z = new f7(17);
    public static final f7 A = new f7(18);
    public static final f7 B = new f7(19);
    public static final f7 C = new f7(20);
    public static final f7 D = new f7(21);
    public static final f7 E = new f7(22);
    public static final f7 F = new f7(23);
    public static final f7 G = new f7(24);
    public static final f7 H = new f7(25);
    public static final f7 I = new f7(26);
    public static final f7 J = new f7(27);
    public static final f7 K = new f7(28);
    public static final f7 L = new f7(29);

    public /* synthetic */ f7(int i2) {
        this.h = i2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        switch (this.h) {
            case 0:
                return ah2.b(Double.class);
            case 1:
                return ah2.b(Long.class);
            case 2:
                return ah2.d(Double.TYPE);
            case 3:
                return ah2.b(Boolean.class);
            case 4:
                return ah2.b(String.class);
            case BinaryTag.DOUBLE /* 5 */:
                return ah2.b(byte[].class);
            case BinaryTag.LIST /* 6 */:
                return ah2.b(long[].class);
            case BinaryTag.MAP /* 7 */:
                return ah2.b(int[].class);
            case 8:
                return ah2.b(boolean[].class);
            case 9:
                return ah2.b(float[].class);
            case 10:
                return ah2.b(double[].class);
            case 11:
                return ah2.b(JavaScriptValue.class);
            case 12:
                return ah2.b(JavaScriptObject.class);
            case 13:
                return ah2.d(Long.TYPE);
            case 14:
                return ah2.b(y73.class);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return ah2.b(v01.class);
            case 16:
                return ah2.b(r01.class);
            case 17:
                return ah2.b(t01.class);
            case 18:
                return ah2.b(d93.class);
            case 19:
                return ah2.b(f93.class);
            case 20:
                return ah2.b(z83.class);
            case 21:
                return ah2.b(b93.class);
            case 22:
                return ah2.b(dm0.class);
            case 23:
                return ah2.b(fm0.class);
            case 24:
                return ah2.d(Boolean.TYPE);
            case 25:
                return ah2.b(ng.class);
            case 26:
                return ah2.b(qg.class);
            case 27:
                return ah2.b(ReadableArray.class);
            case 28:
                return ah2.b(ReadableMap.class);
            default:
                return ah2.b(URL.class);
        }
    }
}
