package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s51 implements cw1 {
    public final sh1 a;
    public final wn1 b;
    public w40 c;
    public final ji0 d;

    public s51(sh1 sh1Var, fg2 fg2Var, wn1 wn1Var) {
        this.a = sh1Var;
        this.b = wn1Var;
        this.d = sh1Var.c(new j(2, this));
    }

    @Override // defpackage.cw1
    public final boolean a(xo0 xo0Var) {
        xo0Var.getClass();
        ji0 ji0Var = this.d;
        Object obj = ((ConcurrentHashMap) ji0Var.j).get(xo0Var);
        return ((obj == null || obj == rh1.i) ? c(xo0Var) : (zv1) ji0Var.invoke(xo0Var)) == null;
    }

    @Override // defpackage.cw1
    public final void b(xo0 xo0Var, ArrayList arrayList) {
        xo0Var.getClass();
        Object invoke = this.d.invoke(xo0Var);
        if (invoke != null) {
            arrayList.add(invoke);
        }
    }

    public final fl c(xo0 xo0Var) {
        InputStream a;
        xo0Var.getClass();
        if (xo0Var.c(ax2.k)) {
            zk.m.getClass();
            a = hl.a(zk.a(xo0Var));
        } else {
            a = null;
        }
        if (a != null) {
            return tx2.t(xo0Var, this.a, this.b, a);
        }
        return null;
    }

    @Override // defpackage.cw1
    public final Collection f(xo0 xo0Var, Function1 function1) {
        xo0Var.getClass();
        return dd0.h;
    }
}
