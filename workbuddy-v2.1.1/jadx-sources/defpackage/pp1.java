package defpackage;

import android.util.SparseArray;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pp1 extends op1 {
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public pp1(int i, String str, ReadableMap readableMap) {
        this.c = i;
        this.d = str;
        this.e = readableMap;
    }

    public pp1(NativeAnimatedModule nativeAnimatedModule, int i, ReadableArray readableArray) {
        this.d = nativeAnimatedModule;
        this.c = i;
        this.e = readableArray;
    }

    @Override // defpackage.op1
    public final void a(yp1 yp1Var) {
        int i = this.b;
        int i2 = this.c;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                yp1Var.getClass();
                yp1Var.a(i2, (String) obj, (ReadableMap) obj2);
                break;
            default:
                ReadableArray readableArray = (ReadableArray) obj2;
                yp1Var.getClass();
                SparseArray sparseArray = yp1Var.b;
                NativeAnimatedModule nativeAnimatedModule = (NativeAnimatedModule) obj;
                nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = i3 + 1;
                    int i5 = readableArray.getInt(i3);
                    lp1.h.getClass();
                    lp1[] lp1VarArr = lp1.i;
                    if (lp1VarArr == null) {
                        lp1VarArr = lp1.values();
                    }
                    if (lp1.i == null) {
                        lp1.i = lp1VarArr;
                    }
                    switch (lp1VarArr[i5 - 1].ordinal()) {
                        case 0:
                            int i6 = i3 + 2;
                            int i7 = readableArray.getInt(i4);
                            i3 += 3;
                            ReadableMap map = readableArray.getMap(i6);
                            if (map == null) {
                                w82.r("Required value was null.");
                                break;
                            } else {
                                yp1Var.d(i7, map);
                                break;
                            }
                        case 1:
                            int i8 = i3 + 2;
                            int i9 = readableArray.getInt(i4);
                            i3 += 3;
                            ReadableMap map2 = readableArray.getMap(i8);
                            if (map2 == null) {
                                w82.r("Required value was null.");
                                break;
                            } else {
                                yp1Var.u(i9, map2);
                                break;
                            }
                        case 2:
                            i3 += 2;
                            yp1Var.j(readableArray.getInt(i4), null);
                            break;
                        case 3:
                            i3 += 2;
                            int i10 = readableArray.getInt(i4);
                            yp1Var.q(i10, new kp1(i10, 1, nativeAnimatedModule));
                            break;
                        case 4:
                            i3 += 2;
                            yp1Var.t(readableArray.getInt(i4));
                            break;
                        case BinaryTag.DOUBLE /* 5 */:
                            int i11 = i3 + 2;
                            i3 += 3;
                            yp1Var.c(readableArray.getInt(i4), readableArray.getInt(i11));
                            break;
                        case BinaryTag.LIST /* 6 */:
                            int i12 = i3 + 2;
                            i3 += 3;
                            yp1Var.f(readableArray.getInt(i4), readableArray.getInt(i12));
                            break;
                        case BinaryTag.MAP /* 7 */:
                            int i13 = readableArray.getInt(i4);
                            int i14 = i3 + 3;
                            int i15 = readableArray.getInt(i3 + 2);
                            i3 += 4;
                            ReadableMap map3 = readableArray.getMap(i14);
                            if (map3 == null) {
                                w82.r("Required value was null.");
                                break;
                            } else {
                                yp1Var.p(i13, i15, map3, null);
                                break;
                            }
                        case 8:
                            i3 += 2;
                            yp1Var.r(readableArray.getInt(i4));
                            break;
                        case 9:
                            int i16 = i3 + 2;
                            i3 += 3;
                            yp1Var.o(readableArray.getInt(i4), readableArray.getDouble(i16));
                            break;
                        case 10:
                            int i17 = i3 + 2;
                            i3 += 3;
                            yp1Var.n(readableArray.getInt(i4), readableArray.getDouble(i17));
                            break;
                        case 11:
                            i3 += 2;
                            yp1Var.h(readableArray.getInt(i4));
                            break;
                        case 12:
                            i3 += 2;
                            yp1Var.g(readableArray.getInt(i4));
                            break;
                        case 13:
                            int i18 = i3 + 2;
                            i3 += 3;
                            yp1Var.b(readableArray.getInt(i4), readableArray.getInt(i18));
                            break;
                        case 14:
                            int i19 = i3 + 2;
                            i3 += 3;
                            yp1Var.e(readableArray.getInt(i4), readableArray.getInt(i19));
                            break;
                        case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                            i3 += 2;
                            l5 l5Var = (l5) sparseArray.get(readableArray.getInt(i4));
                            if (l5Var != null && !(l5Var instanceof y02)) {
                                w82.g("Animated node connected to view [?] should be of type PropsAnimatedNode");
                                break;
                            }
                            break;
                        case 16:
                            i3 += 2;
                            int i20 = readableArray.getInt(i4);
                            sparseArray.remove(i20);
                            yp1Var.d.remove(i20);
                            break;
                        case 17:
                            int i21 = readableArray.getInt(i4);
                            int i22 = i3 + 3;
                            String string = readableArray.getString(i3 + 2);
                            if (string == null) {
                                w82.r("Required value was null.");
                                break;
                            } else {
                                i3 += 4;
                                ReadableMap map4 = readableArray.getMap(i22);
                                if (map4 == null) {
                                    w82.r("Required value was null.");
                                    break;
                                } else {
                                    yp1Var.a(i21, string, map4);
                                    break;
                                }
                            }
                        case 18:
                            int i23 = readableArray.getInt(i4);
                            int i24 = i3 + 3;
                            String string2 = readableArray.getString(i3 + 2);
                            if (string2 == null) {
                                w82.r("Required value was null.");
                                break;
                            } else {
                                i3 += 4;
                                yp1Var.l(i23, readableArray.getInt(i24), string2);
                                break;
                            }
                        case 19:
                        case 20:
                            i3 += 2;
                            break;
                        default:
                            ka1.a();
                            break;
                    }
                }
                break;
        }
    }
}
