package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wm0 implements xv {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wm0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.xv
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                xm0 xm0Var = (xm0) obj;
                if (xm0Var == null) {
                    xm0Var = new xm0(-3);
                }
                ((m9) this.b).F(xm0Var);
                return;
            default:
                xm0 xm0Var2 = (xm0) obj;
                synchronized (ym0.c) {
                    try {
                        cs2 cs2Var = ym0.d;
                        ArrayList arrayList = (ArrayList) cs2Var.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        cs2Var.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((xv) arrayList.get(i)).accept(xm0Var2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
