package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gu implements cw1 {
    public final List a;
    public final String b;

    public gu(List list, String str) {
        this.a = list;
        this.b = str;
        list.size();
        us.K0(list).size();
    }

    @Override // defpackage.cw1
    public final boolean a(xo0 xo0Var) {
        xo0Var.getClass();
        List list = this.a;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!pa3.R((cw1) it.next(), xo0Var)) {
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
            pa3.k((cw1) it.next(), xo0Var, arrayList);
        }
    }

    @Override // defpackage.cw1
    public final Collection f(xo0 xo0Var, Function1 function1) {
        xo0Var.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((cw1) it.next()).f(xo0Var, function1));
        }
        return hashSet;
    }

    public final String toString() {
        return this.b;
    }
}
