package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bw1 implements cw1 {
    public final ArrayList a;

    public bw1(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.cw1
    public final boolean a(xo0 xo0Var) {
        xo0Var.getClass();
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (a21.h(((aw1) ((zv1) it.next())).l, xo0Var)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.cw1
    public final void b(xo0 xo0Var, ArrayList arrayList) {
        xo0Var.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (a21.h(((aw1) ((zv1) next)).l, xo0Var)) {
                arrayList.add(next);
            }
        }
    }

    @Override // defpackage.cw1
    public final Collection f(xo0 xo0Var, Function1 function1) {
        xo0Var.getClass();
        return bq2.U(new bl0(new d53(new pc(1, this.a), cb1.s), true, new eu(xo0Var, 1)));
    }
}
