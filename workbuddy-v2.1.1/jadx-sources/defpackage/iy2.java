package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class iy2 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;

    public /* synthetic */ iy2() {
        this(0.0d, 0.0d, 0.0d, 0.0d, -1.0d);
    }

    public iy2(double d, double d2, double d3, double d4, double d5) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
    }

    public final WritableMap a() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("tiltX", this.a);
        createMap.putDouble("tiltY", this.b);
        createMap.putDouble("altitudeAngle", this.c);
        createMap.putDouble("azimuthAngle", this.d);
        createMap.putDouble("pressure", this.e);
        return createMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy2)) {
            return false;
        }
        iy2 iy2Var = (iy2) obj;
        return Double.compare(this.a, iy2Var.a) == 0 && Double.compare(this.b, iy2Var.b) == 0 && Double.compare(this.c, iy2Var.c) == 0 && Double.compare(this.d, iy2Var.d) == 0 && Double.compare(this.e, iy2Var.e) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.e) + ((Double.hashCode(this.d) + ((Double.hashCode(this.c) + ((Double.hashCode(this.b) + (Double.hashCode(this.a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StylusData(tiltX=" + this.a + ", tiltY=" + this.b + ", altitudeAngle=" + this.c + ", azimuthAngle=" + this.d + ", pressure=" + this.e + ")";
    }
}
