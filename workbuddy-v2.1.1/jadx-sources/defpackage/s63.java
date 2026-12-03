package defpackage;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class s63 implements Function1 {
    public final /* synthetic */ int h;
    public final g43 i;

    public /* synthetic */ s63(int i, g43 g43Var) {
        this.h = i;
        this.i = g43Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.h;
        g43 g43Var = this.i;
        switch (i) {
            case 0:
                int intValue = ((Number) obj).intValue();
                ib ibVar = (ib) g43Var.i;
                lq l = fr0.l((hp1) ibVar.b, intValue);
                boolean z = l.c;
                w40 w40Var = (w40) ibVar.a;
                if (!z) {
                    return tx2.B(w40Var.b, l);
                }
                kq kqVar = w40Var.t;
                Set set = kq.c;
                return kqVar.a(l, null);
            case 1:
                int intValue2 = ((Number) obj).intValue();
                ib ibVar2 = (ib) g43Var.i;
                lq l2 = fr0.l((hp1) ibVar2.b, intValue2);
                if (l2.c) {
                    return null;
                }
                vn1 vn1Var = ((w40) ibVar2.a).b;
                vn1Var.getClass();
                cr B = tx2.B(vn1Var, l2);
                if (B instanceof u50) {
                    return (u50) B;
                }
                return null;
            default:
                q22 q22Var = (q22) obj;
                q22Var.getClass();
                return f73.O(q22Var, (vn0) ((ib) g43Var.i).d);
        }
    }
}
