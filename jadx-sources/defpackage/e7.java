package defpackage;

import android.net.Uri;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptValue;
import io.github.expo.kolibri.binary.BinaryTag;
import java.io.File;
import java.net.URI;
import java.net.URL;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class e7 implements jr0 {
    public final /* synthetic */ int h;
    public static final e7 i = new e7(0);
    public static final e7 j = new e7(1);
    public static final e7 k = new e7(2);
    public static final e7 l = new e7(3);
    public static final e7 m = new e7(4);
    public static final e7 n = new e7(5);
    public static final e7 o = new e7(6);
    public static final e7 p = new e7(7);
    public static final e7 q = new e7(8);
    public static final e7 r = new e7(9);
    public static final e7 s = new e7(10);
    public static final e7 t = new e7(11);
    public static final e7 u = new e7(12);
    public static final e7 v = new e7(13);
    public static final e7 w = new e7(14);
    public static final e7 x = new e7(15);
    public static final e7 y = new e7(16);
    public static final e7 z = new e7(17);
    public static final e7 A = new e7(18);
    public static final e7 B = new e7(19);
    public static final e7 C = new e7(20);
    public static final e7 D = new e7(21);
    public static final e7 E = new e7(22);
    public static final e7 F = new e7(23);
    public static final e7 G = new e7(24);
    public static final e7 H = new e7(25);
    public static final e7 I = new e7(26);
    public static final e7 J = new e7(27);
    public static final e7 K = new e7(28);
    public static final e7 L = new e7(29);

    public /* synthetic */ e7(int i2) {
        this.h = i2;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        switch (this.h) {
            case 0:
                return ah2.d(boolean[].class);
            case 1:
                return ah2.d(float[].class);
            case 2:
                return ah2.d(double[].class);
            case 3:
                return ah2.d(JavaScriptValue.class);
            case 4:
                return ah2.d(JavaScriptObject.class);
            case BinaryTag.DOUBLE /* 5 */:
                return ah2.d(y73.class);
            case BinaryTag.LIST /* 6 */:
                return ah2.d(v01.class);
            case BinaryTag.MAP /* 7 */:
                return ah2.d(r01.class);
            case 8:
                return ah2.d(t01.class);
            case 9:
                return ah2.d(d93.class);
            case 10:
                return ah2.d(Integer.TYPE);
            case 11:
                return ah2.d(f93.class);
            case 12:
                return ah2.d(z83.class);
            case 13:
                return ah2.d(b93.class);
            case 14:
                return ah2.d(dm0.class);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return ah2.d(fm0.class);
            case 16:
                return ah2.d(ng.class);
            case 17:
                return ah2.d(qg.class);
            case 18:
                return ah2.d(ReadableArray.class);
            case 19:
                return ah2.d(ReadableMap.class);
            case 20:
                return ah2.d(URL.class);
            case 21:
                return ah2.d(Float.TYPE);
            case 22:
                return ah2.d(Uri.class);
            case 23:
                return ah2.d(URI.class);
            case 24:
                return ah2.d(File.class);
            case 25:
                return ah2.d(Object.class);
            case 26:
                return ah2.d(Unit.class);
            case 27:
                return ah2.d(jj1.class);
            case 28:
                return ah2.b(Integer.class);
            default:
                return ah2.b(Float.class);
        }
    }
}
