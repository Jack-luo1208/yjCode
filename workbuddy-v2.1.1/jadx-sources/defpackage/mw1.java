package defpackage;

import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class mw1 extends vt0 {
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final iy2 m;

    public mw1(lw1 lw1Var) {
        super(lw1Var);
        this.e = lw1Var.y;
        this.f = lw1Var.z;
        this.g = lw1Var.o();
        this.h = lw1Var.p();
        this.i = (lw1Var.p0 - lw1Var.l0) + lw1Var.n0;
        this.j = (lw1Var.q0 - lw1Var.m0) + lw1Var.o0;
        this.k = lw1Var.S;
        this.l = lw1Var.T;
        this.m = lw1Var.w0;
    }

    @Override // defpackage.vt0
    public final void a(WritableMap writableMap) {
        writableMap.getClass();
        super.a(writableMap);
        writableMap.putDouble("x", jo0.b0(this.e));
        writableMap.putDouble("y", jo0.b0(this.f));
        writableMap.putDouble("absoluteX", jo0.b0(this.g));
        writableMap.putDouble("absoluteY", jo0.b0(this.h));
        writableMap.putDouble("translationX", jo0.b0(this.i));
        writableMap.putDouble("translationY", jo0.b0(this.j));
        writableMap.putDouble("velocityX", jo0.b0(this.k));
        writableMap.putDouble("velocityY", jo0.b0(this.l));
        iy2 iy2Var = this.m;
        if (iy2Var.e == -1.0d) {
            return;
        }
        writableMap.putMap("stylusData", iy2Var.a());
    }
}
