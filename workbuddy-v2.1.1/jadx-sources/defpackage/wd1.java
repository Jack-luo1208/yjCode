package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class wd1 implements jr0 {
    public final /* synthetic */ int h;
    public final yd1 i;

    public /* synthetic */ wd1(yd1 yd1Var, int i) {
        this.h = i;
        this.i = yd1Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        yd1 yd1Var = this.i;
        switch (i) {
            case 0:
                Class<?>[] declaredClasses = yd1Var.o.a.getDeclaredClasses();
                declaredClasses.getClass();
                return us.K0(bq2.U(bq2.T(new bl0(mc.a0(declaredClasses), false, cb1.w), cb1.x)));
            case 1:
                List b = yd1Var.o.b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : b) {
                    if (((lg2) obj).a.isEnumConstant()) {
                        arrayList.add(obj);
                    }
                }
                int j0 = uj1.j0(ws.T(arrayList));
                if (j0 < 16) {
                    j0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(j0);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    linkedHashMap.put(((lg2) next).c(), next);
                }
                return linkedHashMap;
            default:
                return mq2.o0(yd1Var.d(), yd1Var.e());
        }
    }
}
