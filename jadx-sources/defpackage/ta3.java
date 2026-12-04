package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ta3 implements um {
    public final Method a;
    public final Method b;
    public final ArrayList c;
    public final ArrayList d;
    public final ArrayList e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    public ta3(ms0 ms0Var, i81 i81Var, String str, List list) {
        ?? w;
        i81Var.getClass();
        str.getClass();
        Method o = i81Var.o("constructor-impl", str);
        o.getClass();
        this.a = o;
        Method o2 = i81Var.o("box-impl", yx2.T0(str, "V").concat(tf2.b(i81Var.a())));
        o2.getClass();
        this.b = o2;
        ArrayList arrayList = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (true) {
            List list2 = null;
            if (!it.hasNext()) {
                break;
            }
            ed1 type = ((nw1) it.next()).getType();
            type.getClass();
            ks2 d = m83.d(type);
            ArrayList J = pa3.J(d);
            if (J == null) {
                Class C0 = pa3.C0(d);
                if (C0 != null) {
                    list2 = zk2.w(pa3.E(C0, ms0Var));
                }
            } else {
                list2 = J;
            }
            arrayList.add(list2);
        }
        this.c = arrayList;
        ArrayList arrayList2 = new ArrayList(ws.T(list));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                vs.S();
                throw null;
            }
            cr c = ((nw1) obj).getType().h0().c();
            c.getClass();
            rn1 rn1Var = (rn1) c;
            List list3 = (List) this.c.get(i);
            if (list3 != null) {
                w = new ArrayList(ws.T(list3));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    w.add(((Method) it2.next()).getReturnType());
                }
            } else {
                Class j = ma3.j(rn1Var);
                j.getClass();
                w = zk2.w(j);
            }
            arrayList2.add(w);
            i = i2;
        }
        this.d = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            at.W(arrayList3, (Iterable) it3.next());
        }
        this.e = arrayList3;
    }

    @Override // defpackage.um
    public final List a() {
        return this.e;
    }

    @Override // defpackage.um
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // defpackage.um
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    @Override // defpackage.um
    public final Object call(Object[] objArr) {
        ?? w;
        objArr.getClass();
        ArrayList arrayList = this.c;
        arrayList.getClass();
        int length = objArr.length;
        ArrayList arrayList2 = new ArrayList(Math.min(ws.T(arrayList), length));
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (i >= length) {
                break;
            }
            arrayList2.add(new Pair(objArr[i], next));
            i++;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            Object obj = pair.h;
            List list = (List) pair.i;
            if (list != null) {
                w = new ArrayList(ws.T(list));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    w.add(((Method) it3.next()).invoke(obj, null));
                }
            } else {
                w = zk2.w(obj);
            }
            at.W(arrayList3, w);
        }
        Object[] array = arrayList3.toArray(new Object[0]);
        this.a.invoke(null, Arrays.copyOf(array, array.length));
        return this.b.invoke(null, Arrays.copyOf(array, array.length));
    }

    @Override // defpackage.um
    public final Type getReturnType() {
        Class<?> returnType = this.b.getReturnType();
        returnType.getClass();
        return returnType;
    }
}
