package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public abstract class bq2 extends cq2 {
    public static int O(zp2 zp2Var) {
        Iterator it = zp2Var.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                throw new ArithmeticException("Count overflow has happened.");
            }
        }
        return i;
    }

    public static zp2 P(zp2 zp2Var, int i) {
        if (i >= 0) {
            return i == 0 ? zp2Var : zp2Var instanceof ra0 ? ((ra0) zp2Var).a(i) : new qa0(zp2Var, i);
        }
        ya.f(st2.g("Requested element count ", i, " is less than zero."));
        return null;
    }

    public static Object Q(zp2 zp2Var) {
        Iterator it = zp2Var.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final qk0 R(zp2 zp2Var) {
        xp xpVar = new xp(26);
        if (!(zp2Var instanceof d53)) {
            return new qk0(zp2Var, new xp(27), xpVar);
        }
        d53 d53Var = (d53) zp2Var;
        return new qk0(d53Var.a, d53Var.b, xpVar);
    }

    public static zp2 S(Object obj, Function1 function1) {
        return obj == null ? cd0.a : new ta0(new c7(23, obj), function1, 2);
    }

    public static bl0 T(zp2 zp2Var, Function1 function1) {
        return new bl0(new d53(zp2Var, function1), false, new xp(28));
    }

    public static List U(zp2 zp2Var) {
        Iterator it = zp2Var.iterator();
        if (!it.hasNext()) {
            return zc0.h;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return zk2.w(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
