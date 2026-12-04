package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o63 extends gb0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExpectedType b;

    public /* synthetic */ o63(ExpectedType expectedType, int i) {
        this.a = i;
        this.b = expectedType;
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        int i = this.a;
        return this.b;
    }

    @Override // defpackage.gb0
    public final Object e(Object obj, xa xaVar, boolean z) {
        switch (this.a) {
            case 0:
                return (Integer) obj;
            case 1:
                return (Long) obj;
            case 2:
                return (Double) obj;
            case 3:
                return (Float) obj;
            case 4:
                return (Boolean) obj;
            case BinaryTag.DOUBLE /* 5 */:
                return (String) obj;
            case BinaryTag.LIST /* 6 */:
                return (ReadableArray) obj;
            case BinaryTag.MAP /* 7 */:
                return (ReadableMap) obj;
            case 8:
                return (Dynamic) obj;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return obj;
            case 14:
                return (int[]) obj;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return (long[]) obj;
            case 16:
                return (double[]) obj;
            case 17:
                return (float[]) obj;
            default:
                return (boolean[]) obj;
        }
    }

    @Override // defpackage.gb0
    public final Object f(Dynamic dynamic, xa xaVar, boolean z) {
        int i = 0;
        switch (this.a) {
            case 0:
                return Integer.valueOf((int) dynamic.asDouble());
            case 1:
                return Long.valueOf((long) dynamic.asDouble());
            case 2:
                return Double.valueOf(dynamic.asDouble());
            case 3:
                return Float.valueOf((float) dynamic.asDouble());
            case 4:
                return Boolean.valueOf(dynamic.asBoolean());
            case BinaryTag.DOUBLE /* 5 */:
                String asString = dynamic.asString();
                if (asString != null) {
                    return asString;
                }
                throw new DynamicCastException(ah2.a.b(String.class));
            case BinaryTag.LIST /* 6 */:
                ReadableArray asArray = dynamic.asArray();
                if (asArray != null) {
                    return asArray;
                }
                throw new DynamicCastException(ah2.a.b(ReadableArray.class));
            case BinaryTag.MAP /* 7 */:
                ReadableMap asMap = dynamic.asMap();
                if (asMap != null) {
                    return asMap;
                }
                throw new DynamicCastException(ah2.a.b(ReadableMap.class));
            case 8:
                return dynamic;
            case 9:
                throw new tl2(ah2.a.b(Object.class));
            case 10:
                throw new tl2(ah2.a.b(Object.class));
            case 11:
                throw new tl2(ah2.a.b(Object.class));
            case 12:
                throw new tl2(ah2.a.b(Object.class));
            case 13:
                throw new tl2(ah2.a.b(Object.class));
            case 14:
                ReadableArray asArray2 = dynamic.asArray();
                if (asArray2 == null) {
                    throw new DynamicCastException(ah2.a.b(ReadableArray.class));
                }
                int size = asArray2.size();
                int[] iArr = new int[size];
                while (i < size) {
                    iArr[i] = asArray2.getInt(i);
                    i++;
                }
                return iArr;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                ReadableArray asArray3 = dynamic.asArray();
                if (asArray3 == null) {
                    throw new DynamicCastException(ah2.a.b(ReadableArray.class));
                }
                int size2 = asArray3.size();
                long[] jArr = new long[size2];
                while (i < size2) {
                    jArr[i] = (long) asArray3.getDouble(i);
                    i++;
                }
                return jArr;
            case 16:
                ReadableArray asArray4 = dynamic.asArray();
                if (asArray4 == null) {
                    throw new DynamicCastException(ah2.a.b(ReadableArray.class));
                }
                int size3 = asArray4.size();
                double[] dArr = new double[size3];
                while (i < size3) {
                    dArr[i] = asArray4.getDouble(i);
                    i++;
                }
                return dArr;
            case 17:
                ReadableArray asArray5 = dynamic.asArray();
                if (asArray5 == null) {
                    throw new DynamicCastException(ah2.a.b(ReadableArray.class));
                }
                int size4 = asArray5.size();
                float[] fArr = new float[size4];
                while (i < size4) {
                    fArr[i] = (float) asArray5.getDouble(i);
                    i++;
                }
                return fArr;
            default:
                ReadableArray asArray6 = dynamic.asArray();
                if (asArray6 == null) {
                    throw new DynamicCastException(ah2.a.b(ReadableArray.class));
                }
                int size5 = asArray6.size();
                boolean[] zArr = new boolean[size5];
                while (i < size5) {
                    zArr[i] = asArray6.getBoolean(i);
                    i++;
                }
                return zArr;
        }
    }
}
