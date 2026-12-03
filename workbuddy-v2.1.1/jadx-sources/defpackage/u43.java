package defpackage;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u43 extends l5 {
    public final yp1 e;
    public final JavaOnlyMap f;
    public final int g;
    public final int h;
    public final int i;

    public u43(ReadableMap readableMap, yp1 yp1Var) {
        this.e = yp1Var;
        this.f = JavaOnlyMap.INSTANCE.deepClone(readableMap.getMap("animationConfig"));
        this.g = readableMap.getInt("animationId");
        this.h = readableMap.getInt("toValue");
        this.i = readableMap.getInt("value");
    }

    @Override // defpackage.l5
    public final String c() {
        StringBuilder p = st2.p("TrackingAnimatedNode[", this.d, "]: animationID: ", this.g, " toValueNode: ");
        p.append(this.h);
        p.append(" valueNode: ");
        p.append(this.i);
        p.append(" animationConfig: ");
        p.append(this.f);
        return p.toString();
    }

    @Override // defpackage.l5
    public final void d() {
        int i = this.h;
        yp1 yp1Var = this.e;
        l5 i2 = yp1Var.i(i);
        sa3 sa3Var = i2 instanceof sa3 ? (sa3) i2 : null;
        int i3 = this.i;
        JavaOnlyMap javaOnlyMap = this.f;
        if (sa3Var != null) {
            javaOnlyMap.putDouble("toValue", sa3Var.f());
        } else {
            l5 i4 = yp1Var.i(i3);
            sa3 sa3Var2 = i4 instanceof sa3 ? (sa3) i4 : null;
            if (sa3Var2 == null) {
                return;
            } else {
                javaOnlyMap.putDouble("toValue", sa3Var2.f());
            }
        }
        yp1Var.p(this.g, i3, javaOnlyMap, null);
    }
}
