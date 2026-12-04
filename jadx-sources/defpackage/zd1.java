package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class zd1 implements jr0 {
    public final /* synthetic */ int h;
    public final ae1 i;

    public /* synthetic */ zd1(ae1 ae1Var, int i) {
        this.h = i;
        this.i = ae1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        ae1 ae1Var = this.i;
        switch (i) {
            case 0:
                ls1 ls1Var = ((v31) ae1Var.o.i).l;
                String str = ae1Var.l.a.a;
                ls1Var.getClass();
                str.getClass();
                return tj1.s0(new ArrayList());
            case 1:
                ae1Var.n.getClass();
                return new ArrayList(ws.T(zc0.h));
            default:
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : ((Map) pa3.N(ae1Var.p, ae1.t[0])).entrySet()) {
                    String str2 = (String) entry.getKey();
                    wg2 wg2Var = (wg2) entry.getValue();
                    v51 c = v51.c(str2);
                    xv0 xv0Var = wg2Var.b;
                    wc1 wc1Var = (wc1) xv0Var.c;
                    int ordinal = wc1Var.ordinal();
                    if (ordinal == 2) {
                        hashMap.put(c, c);
                    } else if (ordinal == 5) {
                        String str3 = (String) xv0Var.h;
                        if (wc1Var != wc1.MULTIFILE_CLASS_PART) {
                            str3 = null;
                        }
                        if (str3 != null) {
                            hashMap.put(c, v51.c(str3));
                        }
                    }
                }
                return hashMap;
        }
    }
}
