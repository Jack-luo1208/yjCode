package defpackage;

import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kx1 extends vt0 {
    public final /* synthetic */ int e = 0;
    public final double f;
    public final float g;
    public final float h;
    public final double i;

    public kx1(jx1 jx1Var) {
        super(jx1Var);
        this.f = jx1Var.S;
        this.g = jx1Var.U;
        this.h = jx1Var.V;
        this.i = jx1Var.T;
    }

    public kx1(zj2 zj2Var) {
        super(zj2Var);
        this.f = zj2Var.T;
        this.g = zj2Var.V;
        this.h = zj2Var.W;
        this.i = zj2Var.U;
    }

    @Override // defpackage.vt0
    public final void a(WritableMap writableMap) {
        int i = this.e;
        double d = this.i;
        float f = this.h;
        float f2 = this.g;
        double d2 = this.f;
        writableMap.getClass();
        switch (i) {
            case 0:
                super.a(writableMap);
                writableMap.putDouble("scale", d2);
                writableMap.putDouble("focalX", jo0.b0(f2));
                writableMap.putDouble("focalY", jo0.b0(f));
                writableMap.putDouble("velocity", d);
                break;
            default:
                super.a(writableMap);
                writableMap.putDouble("rotation", d2);
                writableMap.putDouble("anchorX", jo0.b0(f2));
                writableMap.putDouble("anchorY", jo0.b0(f));
                writableMap.putDouble("velocity", d);
                break;
        }
    }
}
