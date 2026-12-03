package defpackage;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class np1 {
    public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();
    public op1 b;

    public final void a(long j, yp1 yp1Var) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.a;
        ArrayList<op1> arrayList = null;
        if (!concurrentLinkedQueue.isEmpty() || this.b != null) {
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                op1 op1Var = this.b;
                if (op1Var != null) {
                    if (op1Var.a > j) {
                        break;
                    }
                    arrayList2.add(op1Var);
                    this.b = null;
                }
                op1 op1Var2 = (op1) concurrentLinkedQueue.poll();
                if (op1Var2 == null) {
                    break;
                }
                if (op1Var2.a > j) {
                    this.b = op1Var2;
                    break;
                }
                arrayList2.add(op1Var2);
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            for (op1 op1Var3 : arrayList) {
                if (yp1Var == null) {
                    w82.r("Required value was null.");
                    return;
                }
                op1Var3.a(yp1Var);
            }
        }
    }
}
