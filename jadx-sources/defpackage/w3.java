package defpackage;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class w3 extends sa3 {
    public final /* synthetic */ int h;
    public final yp1 i;
    public final int[] j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(ReadableMap readableMap, yp1 yp1Var, int i) {
        super(null);
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        this.h = i;
        int i2 = 0;
        switch (i) {
            case 1:
                super(null);
                this.i = yp1Var;
                ReadableArray array = readableMap.getArray("input");
                if (array == null) {
                    iArr = new int[0];
                } else {
                    int size = array.size();
                    int[] iArr5 = new int[size];
                    while (i2 < size) {
                        iArr5[i2] = array.getInt(i2);
                        i2++;
                    }
                    iArr = iArr5;
                }
                this.j = iArr;
                break;
            case 2:
                super(null);
                this.i = yp1Var;
                ReadableArray array2 = readableMap.getArray("input");
                if (array2 == null) {
                    iArr2 = new int[0];
                } else {
                    int size2 = array2.size();
                    int[] iArr6 = new int[size2];
                    while (i2 < size2) {
                        iArr6[i2] = array2.getInt(i2);
                        i2++;
                    }
                    iArr2 = iArr6;
                }
                this.j = iArr2;
                break;
            case 3:
                super(null);
                this.i = yp1Var;
                ReadableArray array3 = readableMap.getArray("input");
                if (array3 == null) {
                    iArr3 = new int[0];
                } else {
                    int size3 = array3.size();
                    int[] iArr7 = new int[size3];
                    while (i2 < size3) {
                        iArr7[i2] = array3.getInt(i2);
                        i2++;
                    }
                    iArr3 = iArr7;
                }
                this.j = iArr3;
                break;
            default:
                this.i = yp1Var;
                ReadableArray array4 = readableMap.getArray("input");
                if (array4 == null) {
                    iArr4 = new int[0];
                } else {
                    int size4 = array4.size();
                    int[] iArr8 = new int[size4];
                    while (i2 < size4) {
                        iArr8[i2] = array4.getInt(i2);
                        i2++;
                    }
                    iArr4 = iArr8;
                }
                this.j = iArr4;
                break;
        }
    }

    @Override // defpackage.sa3, defpackage.l5
    public final String c() {
        int i = this.h;
        int[] iArr = this.j;
        switch (i) {
            case 0:
                return "AdditionAnimatedNode[" + this.d + "]: input nodes: " + mc.t0(iArr, 63) + " - super: " + super.c();
            case 1:
                return "DivisionAnimatedNode[" + this.d + "]: input nodes: " + iArr + " - super: " + super.c();
            case 2:
                return "MultiplicationAnimatedNode[" + this.d + "]: input nodes: " + iArr + " - super: " + super.c();
            default:
                return "SubtractionAnimatedNode[" + this.d + "]: input nodes: " + iArr + " - super: " + super.c();
        }
    }

    @Override // defpackage.l5
    public final void d() {
        int i = this.h;
        yp1 yp1Var = this.i;
        int[] iArr = this.j;
        int i2 = 0;
        switch (i) {
            case 0:
                this.e = 0.0d;
                int length = iArr.length;
                double d = 0.0d;
                while (i2 < length) {
                    l5 i3 = yp1Var.i(iArr[i2]);
                    if (!(i3 instanceof sa3)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.Add node");
                    }
                    d += ((sa3) i3).f();
                    i2++;
                }
                this.e = 0.0d + d;
                return;
            case 1:
                int length2 = iArr.length;
                int i4 = 0;
                while (i2 < length2) {
                    int i5 = i4 + 1;
                    l5 i6 = yp1Var.i(iArr[i2]);
                    if (i6 == null || !(i6 instanceof sa3)) {
                        throw new JSApplicationCausedNativeException(jv1.d(this.d, "Illegal node ID set as an input for Animated.divide node with Animated ID "));
                    }
                    double d2 = ((sa3) i6).e;
                    if (i4 == 0) {
                        this.e = d2;
                    } else {
                        if (d2 == 0.0d) {
                            throw new JSApplicationCausedNativeException(jv1.d(this.d, "Detected a division by zero in Animated.divide node with Animated ID "));
                        }
                        this.e /= d2;
                    }
                    i2++;
                    i4 = i5;
                }
                return;
            case 2:
                this.e = 1.0d;
                int length3 = iArr.length;
                while (i2 < length3) {
                    l5 i7 = yp1Var.i(iArr[i2]);
                    if (i7 == null || !(i7 instanceof sa3)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.multiply node");
                    }
                    this.e *= ((sa3) i7).f();
                    i2++;
                }
                return;
            default:
                int length4 = iArr.length;
                while (i2 < length4) {
                    l5 i8 = yp1Var.i(iArr[i2]);
                    if (i8 == null || !(i8 instanceof sa3)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.subtract node");
                    }
                    double f = ((sa3) i8).f();
                    if (i2 == 0) {
                        this.e = f;
                    } else {
                        this.e -= f;
                    }
                    i2++;
                }
                return;
        }
    }
}
