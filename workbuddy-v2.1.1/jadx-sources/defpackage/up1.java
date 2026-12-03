package defpackage;

import com.facebook.react.bridge.Callback;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class up1 extends op1 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ up1(int i, int i2, Object obj) {
        this.b = i2;
        this.c = i;
        this.d = obj;
    }

    @Override // defpackage.op1
    public final void a(yp1 yp1Var) {
        int i = this.b;
        Object obj = this.d;
        int i2 = this.c;
        yp1Var.getClass();
        switch (i) {
            case 0:
                yp1Var.j(i2, (Callback) obj);
                break;
            default:
                yp1Var.q(i2, (kp1) obj);
                break;
        }
    }
}
