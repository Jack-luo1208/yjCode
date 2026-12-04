package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hs0 extends p {
    public final /* synthetic */ is0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs0(is0 is0Var) {
        super(is0Var.l);
        this.c = is0Var;
    }

    @Override // defpackage.k63
    public final boolean a() {
        return true;
    }

    @Override // defpackage.p, defpackage.k63
    public final cr c() {
        return this.c;
    }

    @Override // defpackage.b1
    public final Collection e() {
        List<lq> P;
        Iterable iterable;
        is0 is0Var = this.c;
        int i = is0Var.o;
        ws0 ws0Var = is0Var.n;
        ss0 ss0Var = ss0.c;
        if (a21.h(ws0Var, ss0Var)) {
            P = zk2.w(is0.s);
        } else if (a21.h(ws0Var, ts0.c)) {
            P = vs.P(is0.t, new lq(ax2.l, ss0Var.a(i)));
        } else {
            vs0 vs0Var = vs0.c;
            if (a21.h(ws0Var, vs0Var)) {
                P = zk2.w(is0.s);
            } else {
                if (!a21.h(ws0Var, us0.c)) {
                    int i2 = v3.a;
                    w82.r("should not be called");
                    return null;
                }
                P = vs.P(is0.t, new lq(ax2.f, vs0Var.a(i)));
            }
        }
        vn1 i3 = ((aw1) is0Var.m).i();
        ArrayList arrayList = new ArrayList(ws.T(P));
        for (lq lqVar : P) {
            rn1 A = tx2.A(i3, lqVar);
            if (A == null) {
                throw new IllegalStateException(("Built-in class " + lqVar + " not found").toString());
            }
            List list = is0Var.r;
            int size = A.s().getParameters().size();
            list.getClass();
            if (size < 0) {
                ya.f(st2.g("Requested element count ", size, " is less than zero."));
                return null;
            }
            if (size == 0) {
                iterable = zc0.h;
            } else {
                int size2 = list.size();
                if (size >= size2) {
                    iterable = us.G0(list);
                } else if (size == 1) {
                    iterable = zk2.w(us.q0(list));
                } else {
                    ArrayList arrayList2 = new ArrayList(size);
                    if (list instanceof RandomAccess) {
                        for (int i4 = size2 - size; i4 < size2; i4++) {
                            arrayList2.add(list.get(i4));
                        }
                    } else {
                        ListIterator listIterator = list.listIterator(size2 - size);
                        while (listIterator.hasNext()) {
                            arrayList2.add(listIterator.next());
                        }
                    }
                    iterable = arrayList2;
                }
            }
            ArrayList arrayList3 = new ArrayList(ws.T(iterable));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList3.add(new cx2(((h73) it.next()).J()));
            }
            f63.i.getClass();
            arrayList.add(m83.b0(f63.j, A, arrayList3));
        }
        return us.G0(arrayList);
    }

    @Override // defpackage.b1
    public final is1 g() {
        return is1.t;
    }

    @Override // defpackage.k63
    public final List getParameters() {
        return this.c.r;
    }

    @Override // defpackage.p
    /* renamed from: m */
    public final rn1 c() {
        return this.c;
    }

    public final String toString() {
        return this.c.toString();
    }
}
