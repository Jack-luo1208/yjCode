package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class sp1 extends op1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ReadableMap d;

    public /* synthetic */ sp1(int i, ReadableMap readableMap, int i2) {
        this.b = i2;
        this.c = i;
        this.d = readableMap;
    }

    @Override // defpackage.op1
    public final void a(yp1 yp1Var) {
        int i = this.b;
        ReadableMap readableMap = this.d;
        int i2 = this.c;
        yp1Var.getClass();
        switch (i) {
            case 0:
                yp1Var.d(i2, readableMap);
                break;
            default:
                yp1Var.u(i2, readableMap);
                break;
        }
    }
}
