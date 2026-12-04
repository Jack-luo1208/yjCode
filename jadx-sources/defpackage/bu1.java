package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class bu1 {
    public boolean h;
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public jr0 j;

    public bu1(boolean z) {
        this.h = z;
    }

    public void a() {
    }

    public abstract void c();

    public void e(oe oeVar) {
        oeVar.getClass();
    }

    public void f(oe oeVar) {
        oeVar.getClass();
    }

    public final void g() {
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ((pn) it.next()).cancel();
        }
    }

    public final void h(boolean z) {
        this.h = z;
        jr0 jr0Var = this.j;
        if (jr0Var != null) {
            jr0Var.invoke();
        }
    }
}
