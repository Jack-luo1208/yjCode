package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class s71 implements jr0 {
    public final /* synthetic */ int h;
    public final t71 i;
    public final w71 j;

    public /* synthetic */ s71(t71 t71Var, w71 w71Var, int i) {
        this.h = i;
        this.i = t71Var;
        this.j = w71Var;
    }

    public s71(w71 w71Var, t71 t71Var) {
        this.h = 0;
        this.j = w71Var;
        this.i = t71Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        Boolean bool;
        Class[] clsArr;
        ArrayList arrayList;
        Field declaredField;
        int i = this.h;
        int i2 = 0;
        ArrayList arrayList2 = null;
        w71 w71Var = this.j;
        t71 t71Var = this.i;
        switch (i) {
            case 0:
                Class cls = w71Var.i;
                ClassLoader d = tf2.d(cls);
                yb1 yb1Var = (yb1) t71Var.c.getValue();
                if (yb1Var != null) {
                    ArrayList arrayList3 = yb1Var.l;
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        str.getClass();
                        Class h = ma3.h(d, f73.g0(str), 0);
                        p71 b = h != null ? ah2.a.b(h) : null;
                        if (b != null) {
                            arrayList4.add(b);
                        }
                    }
                    return arrayList4;
                }
                Method method = (Method) wu1.C().i;
                if (method == null) {
                    bool = null;
                } else {
                    Object invoke = method.invoke(cls, null);
                    invoke.getClass();
                    bool = (Boolean) invoke;
                }
                if (a21.h(bool, Boolean.TRUE)) {
                    Method method2 = (Method) wu1.C().j;
                    if (method2 == null) {
                        clsArr = null;
                    } else {
                        Object invoke2 = method2.invoke(cls, null);
                        invoke2.getClass();
                        clsArr = (Class[]) invoke2;
                    }
                    if (clsArr != null) {
                        arrayList2 = new ArrayList(clsArr.length);
                        int length = clsArr.length;
                        while (i2 < length) {
                            arrayList2.add(pa3.I(clsArr[i2]));
                            i2++;
                        }
                    }
                    if (arrayList2 != null) {
                        return arrayList2;
                    }
                }
                return zc0.h;
            case 1:
                Class cls2 = w71Var.i;
                yb1 yb1Var2 = (yb1) t71Var.c.getValue();
                if (yb1Var2 != null) {
                    String str2 = yb1Var2.b;
                    if (str2 == null) {
                        a21.Z("name");
                        throw null;
                    }
                    lq g0 = f73.g0(str2);
                    ClassLoader d2 = tf2.d(cls2);
                    ArrayList arrayList5 = yb1Var2.i;
                    arrayList = new ArrayList();
                    Iterator it2 = arrayList5.iterator();
                    while (it2.hasNext()) {
                        Class h2 = ma3.h(d2, g0.d(gp1.e((String) it2.next())), 0);
                        p71 b2 = h2 != null ? ah2.a.b(h2) : null;
                        if (b2 != null) {
                            arrayList.add(b2);
                        }
                    }
                } else {
                    Class<?>[] declaredClasses = cls2.getDeclaredClasses();
                    declaredClasses.getClass();
                    arrayList = new ArrayList();
                    int length2 = declaredClasses.length;
                    while (i2 < length2) {
                        Class<?> cls3 = declaredClasses[i2];
                        cls3.getClass();
                        arrayList.add(ah2.a.b(cls3));
                        i2++;
                    }
                }
                return arrayList;
            case 2:
                Class cls4 = w71Var.i;
                yb1 yb1Var3 = (yb1) t71Var.c.getValue();
                if (yb1Var3 == null) {
                    return null;
                }
                if (zd.a(yb1Var3) != mq.i && zd.a(yb1Var3) != mq.j) {
                    return null;
                }
                if (zd.a(yb1Var3) == mq.j) {
                    LinkedHashSet linkedHashSet = rt.a;
                    String str3 = yb1Var3.b;
                    if (str3 == null) {
                        a21.Z("name");
                        throw null;
                    }
                    if (!us.d0(linkedHashSet, f73.g0(str3).e())) {
                        Class<?> enclosingClass = cls4.getEnclosingClass();
                        String str4 = yb1Var3.b;
                        if (str4 == null) {
                            a21.Z("name");
                            throw null;
                        }
                        if (gy2.D0(str4, ".", false)) {
                            ya.f("Local class is not supported: ".concat(str4));
                            return null;
                        }
                        declaredField = enclosingClass.getDeclaredField(yx2.b1(yx2.b1(str4, '/'), '.'));
                        Object obj = declaredField.get(null);
                        obj.getClass();
                        return obj;
                    }
                }
                declaredField = cls4.getDeclaredField("INSTANCE");
                Object obj2 = declaredField.get(null);
                obj2.getClass();
                return obj2;
            case 3:
                List<h73> g02 = t71Var.b().g0();
                g02.getClass();
                ArrayList arrayList6 = new ArrayList(ws.T(g02));
                for (h73 h73Var : g02) {
                    h73Var.getClass();
                    arrayList6.add(new ga1(w71Var, h73Var));
                }
                return arrayList6;
            default:
                Collection<ed1> d3 = t71Var.b().s().d();
                d3.getClass();
                ArrayList arrayList7 = new ArrayList(d3.size());
                for (ed1 ed1Var : d3) {
                    ed1Var.getClass();
                    arrayList7.add(new fa1(ed1Var, new c1(ed1Var, t71Var, w71Var, 2)));
                }
                rn1 b3 = t71Var.b();
                gp1 gp1Var = vc1.e;
                if (!vc1.b(b3, zw2.a) && !vc1.b(b3, zw2.b)) {
                    if (!arrayList7.isEmpty()) {
                        Iterator it3 = arrayList7.iterator();
                        while (it3.hasNext()) {
                            nq m = r40.c(((fa1) it3.next()).h).m();
                            m.getClass();
                            if (m == nq.i || m == nq.l) {
                            }
                        }
                    }
                    arrayList7.add(new fa1(t40.e(t71Var.b()).e(), vj0.D));
                }
                return wa2.h(arrayList7);
        }
    }
}
