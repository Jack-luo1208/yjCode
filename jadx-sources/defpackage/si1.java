package defpackage;

import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class si1 extends vt0 {
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;

    public si1(ri1 ri1Var) {
        super(ri1Var);
        this.e = ri1Var.y;
        this.f = ri1Var.z;
        this.g = ri1Var.o();
        this.h = ri1Var.p();
        this.i = (int) (ri1Var.Y - ri1Var.X);
    }

    @Override // defpackage.vt0
    public final void a(WritableMap writableMap) {
        writableMap.getClass();
        super.a(writableMap);
        writableMap.putDouble("x", jo0.b0(this.e));
        writableMap.putDouble("y", jo0.b0(this.f));
        writableMap.putDouble("absoluteX", jo0.b0(this.g));
        writableMap.putDouble("absoluteY", jo0.b0(this.h));
        writableMap.putInt("duration", this.i);
    }
}
