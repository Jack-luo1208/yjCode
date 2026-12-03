package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class am0 extends tx2 {
    public final /* synthetic */ int o;

    public /* synthetic */ am0(int i) {
        this.o = i;
    }

    @Override // defpackage.tx2
    public final String E() {
        switch (this.o) {
            case 0:
                return "FlingGestureHandler";
            case 1:
                return "HoverGestureHandler";
            case 2:
                return "LongPressGestureHandler";
            case 3:
                return "ManualGestureHandler";
            case 4:
                return "NativeViewGestureHandler";
            case BinaryTag.DOUBLE /* 5 */:
                return "PanGestureHandler";
            case BinaryTag.LIST /* 6 */:
                return "PinchGestureHandler";
            case BinaryTag.MAP /* 7 */:
                return "RotationGestureHandler";
            default:
                return "TapGestureHandler";
        }
    }

    @Override // defpackage.tx2
    public final Class G() {
        switch (this.o) {
            case 0:
                return bm0.class;
            case 1:
                return nv0.class;
            case 2:
                return ri1.class;
            case 3:
                return hj1.class;
            case 4:
                return uq1.class;
            case BinaryTag.DOUBLE /* 5 */:
                return lw1.class;
            case BinaryTag.LIST /* 6 */:
                return jx1.class;
            case BinaryTag.MAP /* 7 */:
                return zj2.class;
            default:
                return a13.class;
        }
    }

    @Override // defpackage.tx2
    public void Z(ut0 ut0Var, ReadableMap readableMap) {
        switch (this.o) {
            case 0:
                bm0 bm0Var = (bm0) ut0Var;
                super.Z(bm0Var, readableMap);
                if (readableMap.hasKey("numberOfPointers")) {
                    bm0Var.R = readableMap.getInt("numberOfPointers");
                }
                if (readableMap.hasKey("direction")) {
                    bm0Var.S = readableMap.getInt("direction");
                    break;
                }
                break;
            case 1:
            case 3:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            default:
                super.Z(ut0Var, readableMap);
                break;
            case 2:
                ri1 ri1Var = (ri1) ut0Var;
                super.Z(ri1Var, readableMap);
                if (readableMap.hasKey("minDurationMs")) {
                    ri1Var.R = readableMap.getInt("minDurationMs");
                }
                if (readableMap.hasKey("maxDist")) {
                    ri1Var.T = jo0.c0((float) readableMap.getDouble("maxDist"));
                }
                if (readableMap.hasKey("numberOfPointers")) {
                    ri1Var.U = readableMap.getInt("numberOfPointers");
                    break;
                }
                break;
            case 4:
                uq1 uq1Var = (uq1) ut0Var;
                super.Z(uq1Var, readableMap);
                if (readableMap.hasKey("shouldActivateOnStart")) {
                    uq1Var.S = readableMap.getBoolean("shouldActivateOnStart");
                }
                if (readableMap.hasKey("disallowInterruption")) {
                    uq1Var.T = readableMap.getBoolean("disallowInterruption");
                }
                if (readableMap.hasKey("yieldsToContinuousGestures")) {
                    uq1Var.U = readableMap.getBoolean("yieldsToContinuousGestures");
                }
                if (readableMap.hasKey("delaysChildPressedState")) {
                    uq1Var.V = Boolean.valueOf(readableMap.getBoolean("delaysChildPressedState"));
                    break;
                }
                break;
            case BinaryTag.DOUBLE /* 5 */:
                lw1 lw1Var = (lw1) ut0Var;
                super.Z(lw1Var, readableMap);
                if (readableMap.hasKey("activeOffsetXStart")) {
                    lw1Var.Y = jo0.c0((float) readableMap.getDouble("activeOffsetXStart"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("activeOffsetXEnd")) {
                    lw1Var.Z = jo0.c0((float) readableMap.getDouble("activeOffsetXEnd"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("failOffsetXStart")) {
                    lw1Var.a0 = jo0.c0((float) readableMap.getDouble("failOffsetXStart"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("failOffsetXEnd")) {
                    lw1Var.b0 = jo0.c0((float) readableMap.getDouble("failOffsetXEnd"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("activeOffsetYStart")) {
                    lw1Var.c0 = jo0.c0((float) readableMap.getDouble("activeOffsetYStart"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("activeOffsetYEnd")) {
                    lw1Var.d0 = jo0.c0((float) readableMap.getDouble("activeOffsetYEnd"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("failOffsetYStart")) {
                    lw1Var.e0 = jo0.c0((float) readableMap.getDouble("failOffsetYStart"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("failOffsetYEnd")) {
                    lw1Var.f0 = jo0.c0((float) readableMap.getDouble("failOffsetYEnd"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("minVelocity")) {
                    lw1Var.i0 = jo0.c0((float) readableMap.getDouble("minVelocity"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("minVelocityX")) {
                    lw1Var.g0 = jo0.c0((float) readableMap.getDouble("minVelocityX"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("minVelocityY")) {
                    lw1Var.h0 = jo0.c0((float) readableMap.getDouble("minVelocityY"));
                    lw1Var.W = true;
                }
                if (readableMap.hasKey("minDist")) {
                    lw1Var.V = jo0.c0((float) readableMap.getDouble("minDist"));
                    lw1Var.X = true;
                } else if (lw1Var.W && !lw1Var.X) {
                    lw1Var.V = Float.MAX_VALUE;
                }
                if (readableMap.hasKey("minPointers")) {
                    lw1Var.j0 = readableMap.getInt("minPointers");
                }
                if (readableMap.hasKey("maxPointers")) {
                    lw1Var.k0 = readableMap.getInt("maxPointers");
                }
                if (readableMap.hasKey("avgTouches")) {
                    lw1Var.s0 = readableMap.getBoolean("avgTouches");
                }
                if (readableMap.hasKey("activateAfterLongPress")) {
                    lw1Var.t0 = readableMap.getInt("activateAfterLongPress");
                    break;
                }
                break;
            case 8:
                a13 a13Var = (a13) ut0Var;
                super.Z(a13Var, readableMap);
                if (readableMap.hasKey("numberOfTaps")) {
                    a13Var.W = readableMap.getInt("numberOfTaps");
                }
                if (readableMap.hasKey("maxDurationMs")) {
                    a13Var.U = readableMap.getInt("maxDurationMs");
                }
                if (readableMap.hasKey("maxDelayMs")) {
                    a13Var.V = readableMap.getInt("maxDelayMs");
                }
                if (readableMap.hasKey("maxDeltaX")) {
                    a13Var.R = jo0.c0((float) readableMap.getDouble("maxDeltaX"));
                }
                if (readableMap.hasKey("maxDeltaY")) {
                    a13Var.S = jo0.c0((float) readableMap.getDouble("maxDeltaY"));
                }
                if (readableMap.hasKey("maxDist")) {
                    a13Var.T = jo0.c0((float) readableMap.getDouble("maxDist"));
                }
                if (readableMap.hasKey("minPointers")) {
                    a13Var.X = readableMap.getInt("minPointers");
                    break;
                }
                break;
        }
    }

    @Override // defpackage.tx2
    public final ut0 u(ReactApplicationContext reactApplicationContext) {
        switch (this.o) {
            case 0:
                return new bm0();
            case 1:
                return new nv0();
            case 2:
                reactApplicationContext.getClass();
                return new ri1(reactApplicationContext);
            case 3:
                return new hj1();
            case 4:
                return new uq1();
            case BinaryTag.DOUBLE /* 5 */:
                return new lw1(reactApplicationContext);
            case BinaryTag.LIST /* 6 */:
                return new jx1();
            case BinaryTag.MAP /* 7 */:
                return new zj2();
            default:
                return new a13();
        }
    }

    @Override // defpackage.tx2
    public final vt0 v(ut0 ut0Var) {
        switch (this.o) {
            case 0:
                return new cm0((bm0) ut0Var);
            case 1:
                return new ov0((nv0) ut0Var);
            case 2:
                return new si1((ri1) ut0Var);
            case 3:
                return new ij1((hj1) ut0Var);
            case 4:
                return new zp1((uq1) ut0Var);
            case BinaryTag.DOUBLE /* 5 */:
                return new mw1((lw1) ut0Var);
            case BinaryTag.LIST /* 6 */:
                return new kx1((jx1) ut0Var);
            case BinaryTag.MAP /* 7 */:
                return new kx1((zj2) ut0Var);
            default:
                return new cm0((a13) ut0Var);
        }
    }
}
