package defpackage;

import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zp1 extends vt0 {
    public final boolean e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public zp1(uq1 uq1Var) {
        super(uq1Var);
        this.e = uq1Var.k;
        this.f = uq1Var.y;
        this.g = uq1Var.z;
        this.h = uq1Var.o();
        this.i = uq1Var.p();
    }

    @Override // defpackage.vt0
    public final void a(WritableMap writableMap) {
        writableMap.getClass();
        super.a(writableMap);
        writableMap.putBoolean("pointerInside", this.e);
        writableMap.putDouble("x", jo0.b0(this.f));
        writableMap.putDouble("y", jo0.b0(this.g));
        writableMap.putDouble("absoluteX", jo0.b0(this.h));
        writableMap.putDouble("absoluteY", jo0.b0(this.i));
    }
}
