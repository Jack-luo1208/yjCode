package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ft0 extends et0 implements en1 {
    public sh0 i = sh0.c;
    public boolean j;

    public final void f(gt0 gt0Var) {
        xs2 xs2Var;
        if (!this.j) {
            this.i = this.i.clone();
            this.j = true;
        }
        sh0 sh0Var = this.i;
        sh0 sh0Var2 = gt0Var.h;
        sh0Var.getClass();
        int i = 0;
        while (true) {
            int size = sh0Var2.a.i.size();
            xs2Var = sh0Var2.a;
            if (i >= size) {
                break;
            }
            sh0Var.g((Map.Entry) xs2Var.i.get(i));
            i++;
        }
        Iterator it = xs2Var.c().iterator();
        while (it.hasNext()) {
            sh0Var.g((Map.Entry) it.next());
        }
    }
}
