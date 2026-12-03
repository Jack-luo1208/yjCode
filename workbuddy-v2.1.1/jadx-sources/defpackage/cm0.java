package defpackage;

import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cm0 extends vt0 {
    public final /* synthetic */ int e = 1;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public cm0(a13 a13Var) {
        super(a13Var);
        this.f = a13Var.y;
        this.g = a13Var.z;
        this.h = a13Var.o();
        this.i = a13Var.p();
    }

    public cm0(bm0 bm0Var) {
        super(bm0Var);
        this.f = bm0Var.y;
        this.g = bm0Var.z;
        this.h = bm0Var.o();
        this.i = bm0Var.p();
    }

    @Override // defpackage.vt0
    public final void a(WritableMap writableMap) {
        int i = this.e;
        float f = this.i;
        float f2 = this.h;
        float f3 = this.g;
        float f4 = this.f;
        writableMap.getClass();
        switch (i) {
            case 0:
                super.a(writableMap);
                writableMap.putDouble("x", jo0.b0(f4));
                writableMap.putDouble("y", jo0.b0(f3));
                writableMap.putDouble("absoluteX", jo0.b0(f2));
                writableMap.putDouble("absoluteY", jo0.b0(f));
                break;
            default:
                super.a(writableMap);
                writableMap.putDouble("x", jo0.b0(f4));
                writableMap.putDouble("y", jo0.b0(f3));
                writableMap.putDouble("absoluteX", jo0.b0(f2));
                writableMap.putDouble("absoluteY", jo0.b0(f));
                break;
        }
    }
}
