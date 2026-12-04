package defpackage;

import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ov0 extends vt0 {
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final iy2 i;

    public ov0(nv0 nv0Var) {
        super(nv0Var);
        this.e = nv0Var.y;
        this.f = nv0Var.z;
        this.g = nv0Var.o();
        this.h = nv0Var.p();
        this.i = nv0Var.U;
    }

    @Override // defpackage.vt0
    public final void a(WritableMap writableMap) {
        writableMap.getClass();
        super.a(writableMap);
        writableMap.putDouble("x", jo0.b0(this.e));
        writableMap.putDouble("y", jo0.b0(this.f));
        writableMap.putDouble("absoluteX", jo0.b0(this.g));
        writableMap.putDouble("absoluteY", jo0.b0(this.h));
        iy2 iy2Var = this.i;
        if (iy2Var.e == -1.0d) {
            return;
        }
        writableMap.putMap("stylusData", iy2Var.a());
    }
}
