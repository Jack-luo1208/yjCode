package defpackage;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c63 implements je2 {
    public void a(w6 w6Var, w6 w6Var2) {
        HashSet hashSet = new HashSet();
        Iterator it = w6Var.iterator();
        while (it.hasNext()) {
            hashSet.add(((l6) it.next()).e());
        }
        Iterator it2 = w6Var2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(((l6) it2.next()).e());
        }
    }

    public ks2 b(l lVar, f63 f63Var, boolean z, int i, boolean z2) {
        f63 c;
        u50 u50Var = (u50) lVar.j;
        m73 c2 = c(new cx2(u50Var.K0(), ib3.j), lVar, null, i);
        ed1 b = c2.b();
        b.getClass();
        ks2 d = m83.d(b);
        if (pa3.S(d)) {
            return d;
        }
        c2.a();
        a(d.getAnnotations(), a7.a(f63Var));
        if (!pa3.S(d)) {
            if (pa3.S(d)) {
                c = d.e0();
            } else {
                f63 e0 = d.e0();
                qs2 qs2Var = f63.i;
                e0.getClass();
                if (f63Var.isEmpty() && e0.isEmpty()) {
                    c = f63Var;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Collection values = ((ConcurrentHashMap) qs2Var.h).values();
                    values.getClass();
                    Iterator it = values.iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        z6 z6Var = (z6) f63Var.h.get(intValue);
                        z6 z6Var2 = (z6) e0.h.get(intValue);
                        if (z6Var != null) {
                            if (z6Var2 != null) {
                                w6 w6Var = z6Var.a;
                                w6 w6Var2 = z6Var2.a;
                                w6Var.getClass();
                                w6Var2.getClass();
                                if (w6Var.isEmpty()) {
                                    w6Var = w6Var2;
                                } else if (!w6Var2.isEmpty()) {
                                    w6Var = new y6(new w6[]{w6Var, w6Var2});
                                }
                                z6Var = new z6(w6Var);
                            }
                            z6Var2 = z6Var;
                        } else if (z6Var2 == null) {
                            z6Var2 = null;
                        } else if (z6Var != null) {
                            w6 w6Var3 = z6Var2.a;
                            w6 w6Var4 = z6Var.a;
                            w6Var3.getClass();
                            w6Var4.getClass();
                            if (w6Var3.isEmpty()) {
                                w6Var3 = w6Var4;
                            } else if (!w6Var4.isEmpty()) {
                                w6Var3 = new y6(new w6[]{w6Var3, w6Var4});
                            }
                            z6Var2 = new z6(w6Var3);
                        }
                        if (z6Var2 != null) {
                            arrayList.add(z6Var2);
                        }
                    }
                    c = qs2.c(arrayList);
                }
            }
            d = m83.W(d, null, c, 1);
        }
        ks2 i2 = u73.i(d, z);
        if (!z2) {
            return i2;
        }
        z0 z0Var = u50Var.o;
        z0Var.getClass();
        return a21.g0(i2, m83.d0(rl1.b, f63Var, z0Var, (List) lVar.k, z));
    }

    public m73 c(m73 m73Var, l lVar, h73 h73Var, int i) {
        ib3 ib3Var;
        u50 u50Var = (u50) lVar.j;
        if (i > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + u50Var.getName());
        }
        if (m73Var.c()) {
            h73Var.getClass();
            return u73.j(h73Var);
        }
        ed1 b = m73Var.b();
        b.getClass();
        k63 h0 = b.h0();
        h0.getClass();
        cr c = h0.c();
        m73 m73Var2 = c instanceof h73 ? (m73) ((Map) lVar.l).get(c) : null;
        int i2 = 0;
        ib3 ib3Var2 = ib3.j;
        if (m73Var2 == null) {
            ks2 d = m83.d(m73Var.b().m0());
            if (!pa3.S(d) && u73.c(d, y63.p, null)) {
                k63 h02 = d.h0();
                cr c2 = h02.c();
                h02.getParameters().size();
                d.d0().size();
                if (!(c2 instanceof h73)) {
                    if (!(c2 instanceof u50)) {
                        ks2 d2 = d(d, lVar, i);
                        r73.d(d2);
                        for (Object obj : d2.d0()) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                vs.S();
                                throw null;
                            }
                            m73 m73Var3 = (m73) obj;
                            if (!m73Var3.c()) {
                                ed1 b2 = m73Var3.b();
                                b2.getClass();
                                if (!u73.c(b2, y63.o, null)) {
                                }
                            }
                            i2 = i3;
                        }
                        return new cx2(d2, m73Var.a());
                    }
                    u50 u50Var2 = (u50) c2;
                    if (lVar.y(u50Var2)) {
                        return new cx2(he0.c(ge0.m, u50Var2.getName().h), ib3Var2);
                    }
                    List d0 = d.d0();
                    int i4 = 0;
                    ArrayList arrayList = new ArrayList(ws.T(d0));
                    for (Object obj2 : d0) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            vs.S();
                            throw null;
                        }
                        arrayList.add(c((m73) obj2, lVar, (h73) h02.getParameters().get(i4), i + 1));
                        i4 = i5;
                    }
                    List parameters = u50Var2.o.getParameters();
                    ArrayList arrayList2 = new ArrayList(ws.T(parameters));
                    Iterator it = parameters.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((h73) it.next()).a());
                    }
                    return new cx2(a21.g0(b(new l(lVar, u50Var2, arrayList, tj1.s0(us.M0(arrayList2, arrayList)), 22), d.e0(), d.k0(), i + 1, false), d(d, lVar, i)), m73Var.a());
                }
            }
            return m73Var;
        }
        if (m73Var2.c()) {
            h73Var.getClass();
            return u73.j(h73Var);
        }
        ea3 m0 = m73Var2.b().m0();
        ib3 a = m73Var2.a();
        a.getClass();
        ib3 a2 = m73Var.a();
        a2.getClass();
        if (a2 != a && a2 != ib3Var2 && a == ib3Var2) {
            a = a2;
        }
        if (h73Var == null || (ib3Var = h73Var.R()) == null) {
            ib3Var = ib3Var2;
        }
        if (ib3Var == a || ib3Var == ib3Var2 || a != ib3Var2) {
            ib3Var2 = a;
        }
        a(b.getAnnotations(), m0.getAnnotations());
        ks2 i6 = u73.i(m83.d(m0), b.k0());
        f63 e0 = b.e0();
        if (!pa3.S(i6)) {
            if (pa3.S(i6)) {
                e0 = i6.e0();
            } else {
                f63 e02 = i6.e0();
                e0.getClass();
                qs2 qs2Var = f63.i;
                e02.getClass();
                if (!e0.isEmpty() || !e02.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Collection values = ((ConcurrentHashMap) qs2Var.h).values();
                    values.getClass();
                    Iterator it2 = values.iterator();
                    while (it2.hasNext()) {
                        int intValue = ((Number) it2.next()).intValue();
                        z6 z6Var = (z6) e0.h.get(intValue);
                        z6 z6Var2 = (z6) e02.h.get(intValue);
                        if (z6Var != null) {
                            if (z6Var2 != null) {
                                w6 w6Var = z6Var.a;
                                w6 w6Var2 = z6Var2.a;
                                w6Var.getClass();
                                w6Var2.getClass();
                                if (w6Var.isEmpty()) {
                                    w6Var = w6Var2;
                                } else if (!w6Var2.isEmpty()) {
                                    w6Var = new y6(new w6[]{w6Var, w6Var2});
                                }
                                z6Var = new z6(w6Var);
                            }
                            z6Var2 = z6Var;
                        } else if (z6Var2 == null) {
                            z6Var2 = null;
                        } else if (z6Var != null) {
                            w6 w6Var3 = z6Var2.a;
                            w6 w6Var4 = z6Var.a;
                            w6Var3.getClass();
                            w6Var4.getClass();
                            if (w6Var3.isEmpty()) {
                                w6Var3 = w6Var4;
                            } else if (!w6Var4.isEmpty()) {
                                w6Var3 = new y6(new w6[]{w6Var3, w6Var4});
                            }
                            z6Var2 = new z6(w6Var3);
                        }
                        if (z6Var2 != null) {
                            arrayList3.add(z6Var2);
                        }
                    }
                    e0 = qs2.c(arrayList3);
                }
            }
            i6 = m83.W(i6, null, e0, 1);
        }
        return new cx2(i6, ib3Var2);
    }

    public ks2 d(ks2 ks2Var, l lVar, int i) {
        k63 h0 = ks2Var.h0();
        List d0 = ks2Var.d0();
        ArrayList arrayList = new ArrayList(ws.T(d0));
        int i2 = 0;
        for (Object obj : d0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                vs.S();
                throw null;
            }
            m73 m73Var = (m73) obj;
            m73 c = c(m73Var, lVar, (h73) h0.getParameters().get(i2), i + 1);
            if (!c.c()) {
                c = new cx2(u73.h(c.b(), m73Var.b().k0()), c.a());
            }
            arrayList.add(c);
            i2 = i3;
        }
        return m83.W(ks2Var, arrayList, null, 2);
    }

    @Override // defpackage.je2
    public boolean i(UnsatisfiedLinkError unsatisfiedLinkError, mt2[] mt2VarArr) {
        for (mt2 mt2Var : mt2VarArr) {
            if (mt2Var instanceof v93) {
                v93 v93Var = (v93) mt2Var;
                Log.e("SoLoader", "Waiting on SoSource ".concat(mt2Var.b()));
                File file = v93Var.a;
                try {
                    uz2.d(file, new File(file, "dso_lock")).close();
                } catch (Exception e) {
                    Log.e("fb-UnpackingSoSource", "Encountered exception during wait for unpacking trying to acquire file lock for " + v93Var.getClass().getName() + " (" + file + "): ", e);
                }
            }
        }
        return true;
    }
}
