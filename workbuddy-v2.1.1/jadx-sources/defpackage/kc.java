package defpackage;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class kc extends gb0 {
    public final /* synthetic */ int a;
    public final r63 b;
    public final n63 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018d  */
    /* JADX WARN: Type inference failed for: r1v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kc(defpackage.p63 r12, defpackage.r63 r13, int r14) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc.<init>(p63, r63, int):void");
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        int i = this.a;
        n63 n63Var = this.c;
        switch (i) {
            case 0:
                ExpectedType b = n63Var.b();
                b.getClass();
                return new ExpectedType(new SingleType(qy.x, new ExpectedType[]{b}));
            case 1:
                ExpectedType b2 = n63Var.b();
                b2.getClass();
                return new ExpectedType(new SingleType(qy.y, new ExpectedType[]{b2}));
            case 2:
                ExpectedType b3 = n63Var.b();
                b3.getClass();
                return new ExpectedType(new SingleType(qy.z, new ExpectedType[]{b3}));
            default:
                ExpectedType b4 = n63Var.b();
                b4.getClass();
                return new ExpectedType(new SingleType(qy.y, new ExpectedType[]{b4}));
        }
    }

    @Override // defpackage.ss1, defpackage.n63
    public final boolean c() {
        switch (this.a) {
        }
        return this.c.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    @Override // defpackage.gb0
    public final Object e(Object obj, xa xaVar, boolean z) {
        int i = this.a;
        s52 s52Var = s52.a;
        int i2 = 0;
        r63 r63Var = this.b;
        n63 n63Var = this.c;
        ?? r4 = zc0.h;
        switch (i) {
            case 0:
                if (n63Var.c() && !z) {
                    return (Object[]) obj;
                }
                Object[] objArr = (Object[]) obj;
                ArrayList arrayList = new ArrayList(objArr.length);
                for (Object obj2 : objArr) {
                    try {
                        arrayList.add(n63Var.a(obj2, xaVar, z));
                    } catch (Throwable th) {
                        CodedException unexpectedException = th instanceof CodedException ? th : new UnexpectedException(th);
                        t52 t52Var = r63Var.a;
                        if (!(t52Var instanceof r52)) {
                            if (t52Var instanceof q52) {
                                ArrayList arrayList2 = ((q52) t52Var).d;
                                r4 = new ArrayList(ws.T(arrayList2));
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        vs.S();
                                        throw null;
                                    }
                                    r4.add(new r63((t52) next, new n71(i2, 1, r63Var)));
                                    i2 = i3;
                                }
                            } else if (!a21.h(t52Var, s52Var)) {
                                ka1.a();
                                return null;
                            }
                        }
                        r63 r63Var2 = (r63) us.i0(r4);
                        obj2.getClass();
                        throw new tb(r63Var, r63Var2, ah2.a.b(obj2.getClass()), unexpectedException);
                    }
                }
                return arrayList.toArray(new Object[0]);
            case 1:
                if (n63Var.c() && !z) {
                    return (List) obj;
                }
                List list = (List) obj;
                ArrayList arrayList3 = new ArrayList(ws.T(list));
                for (Object obj3 : list) {
                    try {
                        arrayList3.add(n63Var.a(obj3, xaVar, z));
                    } catch (Throwable th2) {
                        CodedException unexpectedException2 = th2 instanceof CodedException ? th2 : new UnexpectedException(th2);
                        t52 t52Var2 = r63Var.a;
                        if (!(t52Var2 instanceof r52)) {
                            if (t52Var2 instanceof q52) {
                                ArrayList arrayList4 = ((q52) t52Var2).d;
                                r4 = new ArrayList(ws.T(arrayList4));
                                Iterator it2 = arrayList4.iterator();
                                while (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    int i4 = i2 + 1;
                                    if (i2 < 0) {
                                        vs.S();
                                        throw null;
                                    }
                                    r4.add(new r63((t52) next2, new n71(i2, 1, r63Var)));
                                    i2 = i4;
                                }
                            } else if (!a21.h(t52Var2, s52Var)) {
                                ka1.a();
                                return null;
                            }
                        }
                        r63 r63Var3 = (r63) us.i0(r4);
                        obj3.getClass();
                        throw new tb(r63Var, r63Var3, ah2.a.b(obj3.getClass()), unexpectedException2);
                    }
                }
                return arrayList3;
            case 2:
                if (n63Var.c() && !z) {
                    return (Map) obj;
                }
                Map map = (Map) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    try {
                        linkedHashMap.put(key, n63Var.a(value, xaVar, z));
                    } catch (Throwable th3) {
                        CodedException unexpectedException3 = th3 instanceof CodedException ? th3 : new UnexpectedException(th3);
                        t52 t52Var3 = r63Var.a;
                        if (!(t52Var3 instanceof r52)) {
                            if (t52Var3 instanceof q52) {
                                ArrayList arrayList5 = ((q52) t52Var3).d;
                                r4 = new ArrayList(ws.T(arrayList5));
                                Iterator it3 = arrayList5.iterator();
                                while (it3.hasNext()) {
                                    Object next3 = it3.next();
                                    int i5 = i2 + 1;
                                    if (i2 < 0) {
                                        vs.S();
                                        throw null;
                                    }
                                    r4.add(new r63((t52) next3, new n71(i2, 1, r63Var)));
                                    i2 = i5;
                                }
                            } else if (!a21.h(t52Var3, s52Var)) {
                                ka1.a();
                                return null;
                            }
                        }
                        r63 r63Var4 = (r63) r4.get(1);
                        value.getClass();
                        throw new tb(r63Var, r63Var4, ah2.a.b(value.getClass()), unexpectedException3);
                    }
                }
                return linkedHashMap;
            default:
                if (n63Var.c() && !z) {
                    return us.K0((List) obj);
                }
                List list2 = (List) obj;
                ArrayList arrayList6 = new ArrayList(ws.T(list2));
                for (Object obj4 : list2) {
                    try {
                        arrayList6.add(n63Var.a(obj4, xaVar, z));
                    } catch (Throwable th4) {
                        CodedException unexpectedException4 = th4 instanceof CodedException ? th4 : new UnexpectedException(th4);
                        t52 t52Var4 = r63Var.a;
                        if (!(t52Var4 instanceof r52)) {
                            if (t52Var4 instanceof q52) {
                                ArrayList arrayList7 = ((q52) t52Var4).d;
                                r4 = new ArrayList(ws.T(arrayList7));
                                Iterator it4 = arrayList7.iterator();
                                while (it4.hasNext()) {
                                    Object next4 = it4.next();
                                    int i6 = i2 + 1;
                                    if (i2 < 0) {
                                        vs.S();
                                        throw null;
                                    }
                                    r4.add(new r63((t52) next4, new n71(i2, 1, r63Var)));
                                    i2 = i6;
                                }
                            } else if (!a21.h(t52Var4, s52Var)) {
                                ka1.a();
                                return null;
                            }
                        }
                        r63 r63Var5 = (r63) us.i0(r4);
                        obj4.getClass();
                        throw new tb(r63Var, r63Var5, ah2.a.b(obj4.getClass()), unexpectedException4);
                    }
                }
                return us.K0(arrayList6);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x030c  */
    /* JADX WARN: Type inference failed for: r8v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.List] */
    @Override // defpackage.gb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(com.facebook.react.bridge.Dynamic r18, defpackage.xa r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc.f(com.facebook.react.bridge.Dynamic, xa, boolean):java.lang.Object");
    }
}
