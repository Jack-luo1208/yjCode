package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qs2 implements fd3 {
    public Object h;
    public Object i;

    public qs2(int i) {
        switch (i) {
            case 8:
                this.h = new cs2(0);
                this.i = new ti1();
                break;
            default:
                this.h = new ConcurrentHashMap();
                this.i = new AtomicInteger(0);
                break;
        }
    }

    public qs2(jj1 jj1Var) {
        sh1 sh1Var = new sh1("Type parameter upper bound erasure results");
        this.h = new qz2(new k73(0, this));
        this.i = sh1Var.b(new j(28, this));
    }

    public qs2(te2 te2Var) {
        this.h = te2Var;
        f5 f5Var = new f5();
        f5Var.a = 0;
        this.i = f5Var;
    }

    public static f63 c(List list) {
        return list.isEmpty() ? f63.j : new f63(list);
    }

    public static Drawable s(Drawable drawable, float f, float f2) {
        int max;
        if (drawable != null && f < f2 && (max = Math.max(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())) > 0) {
            int i = (int) (((f2 - f) * max) / (f * 2.0f));
            if (i > 0) {
                return new InsetDrawable(drawable, i);
            }
        }
        return drawable;
    }

    @Override // defpackage.fd3
    public void L(View view, String str, ReadableArray readableArray) {
        view.getClass();
        str.getClass();
        readableArray.getClass();
    }

    public void a(jf2 jf2Var, uc ucVar) {
        cs2 cs2Var = (cs2) this.h;
        dd3 dd3Var = (dd3) cs2Var.get(jf2Var);
        if (dd3Var == null) {
            dd3Var = dd3.a();
            cs2Var.put(jf2Var, dd3Var);
        }
        dd3Var.c = ucVar;
        dd3Var.a |= 8;
    }

    public void b() {
        int[] iArr = (int[]) this.h;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.i = null;
    }

    public float d(s03 s03Var) {
        Float f;
        s03Var.getClass();
        c03 appearance$react_native_screens_release = s03Var.getAppearance$react_native_screens_release();
        if (appearance$react_native_screens_release != null && (f = appearance$react_native_screens_release.h) != null) {
            if (f.floatValue() <= 0.0f) {
                f = null;
            }
            if (f != null) {
                return f.floatValue();
            }
        }
        return h();
    }

    public float e(s03 s03Var) {
        Float f;
        s03Var.getClass();
        c03 appearance$react_native_screens_release = s03Var.getAppearance$react_native_screens_release();
        if (appearance$react_native_screens_release != null && (f = appearance$react_native_screens_release.l) != null) {
            if (f.floatValue() <= 0.0f) {
                f = null;
            }
            if (f != null) {
                return f.floatValue();
            }
        }
        return (wu1.G((zy) this.h, r0.getResources().getDimensionPixelSize(R.dimen.m3_bottom_nav_item_active_indicator_height)) - h()) + d(s03Var);
    }

    @Override // defpackage.fd3
    public void e0(View view, String str, Object obj) {
        view.getClass();
        str.getClass();
        id3 id3Var = (id3) this.i;
        ViewManager viewManager = (ViewManager) this.h;
        id3Var.getClass();
        xd3 xd3Var = (xd3) id3Var.a.get(str);
        if (xd3Var != null) {
            String str2 = xd3Var.a;
            try {
                Context context = view.getContext();
                context.getClass();
                Object a = xd3Var.a(obj, context);
                Integer num = xd3Var.d;
                Method method = xd3Var.c;
                if (num == null) {
                    method.invoke(viewManager, view, a);
                } else {
                    method.invoke(viewManager, view, num, a);
                }
            } catch (Throwable th) {
                wg0.e(ViewManager.class, "Error while updating prop " + str2, th);
                throw new JSApplicationIllegalArgumentException("Error while updating property '" + str2 + "' of a view managed by: " + viewManager.getName(), th);
            }
        }
    }

    public void f(int i) {
        int[] iArr = (int[]) this.h;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.h = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.h = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.h;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public View g(int i, int i2, int i3, int i4) {
        View u;
        f5 f5Var = (f5) this.i;
        te2 te2Var = (te2) this.h;
        int d = te2Var.d();
        int c = te2Var.c();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            switch (te2Var.a) {
                case 0:
                    u = te2Var.b.u(i);
                    break;
                default:
                    u = te2Var.b.u(i);
                    break;
            }
            int b = te2Var.b(u);
            int a = te2Var.a(u);
            f5Var.b = d;
            f5Var.c = c;
            f5Var.d = b;
            f5Var.e = a;
            if (i3 != 0) {
                f5Var.a = i3;
                if (f5Var.a()) {
                    return u;
                }
            }
            if (i4 != 0) {
                f5Var.a = i4;
                if (f5Var.a()) {
                    view = u;
                }
            }
            i += i5;
        }
        return view;
    }

    public float h() {
        zy zyVar = (zy) this.h;
        return wu1.G(zyVar, zyVar.getResources().getDimension(R.dimen.mtrl_navigation_bar_item_default_icon_size));
    }

    public ea3 i(h41 h41Var) {
        ea3 P;
        ks2 ks2Var = h41Var.f;
        return (ks2Var == null || (P = ij.P(ks2Var)) == null) ? (ee0) ((qz2) this.h).getValue() : P;
    }

    public ed1 j(h73 h73Var, h41 h41Var) {
        h73Var.getClass();
        h41Var.getClass();
        return (ed1) ((nh1) this.i).invoke(new l73(h73Var, h41Var));
    }

    public int k(String str) {
        int andIncrement;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.h;
        concurrentHashMap.getClass();
        Integer num = (Integer) concurrentHashMap.get(str);
        if (num != null) {
            return num.intValue();
        }
        synchronized (concurrentHashMap) {
            try {
                Integer num2 = (Integer) concurrentHashMap.get(str);
                if (num2 != null) {
                    andIncrement = num2.intValue();
                } else {
                    andIncrement = ((AtomicInteger) this.i).getAndIncrement();
                    concurrentHashMap.putIfAbsent(str, Integer.valueOf(andIncrement));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return andIncrement;
    }

    public boolean l(View view) {
        f5 f5Var = (f5) this.i;
        te2 te2Var = (te2) this.h;
        int d = te2Var.d();
        int c = te2Var.c();
        int b = te2Var.b(view);
        int a = te2Var.a(view);
        f5Var.b = d;
        f5Var.c = c;
        f5Var.d = b;
        f5Var.e = a;
        f5Var.a = 24579;
        return f5Var.a();
    }

    public void m(int i, int i2) {
        int[] iArr = (int[]) this.h;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        f(i3);
        int[] iArr2 = (int[]) this.h;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.h, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.i;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rw2 rw2Var = (rw2) ((ArrayList) this.i).get(size);
            int i4 = rw2Var.h;
            if (i4 >= i) {
                rw2Var.h = i4 + i2;
            }
        }
    }

    public void n(int i, int i2) {
        int[] iArr = (int[]) this.h;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        f(i3);
        int[] iArr2 = (int[]) this.h;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.h;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.i;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rw2 rw2Var = (rw2) ((ArrayList) this.i).get(size);
            int i4 = rw2Var.h;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((ArrayList) this.i).remove(size);
                } else {
                    rw2Var.h = i4 - i2;
                }
            }
        }
    }

    public uc o(jf2 jf2Var, int i) {
        dd3 dd3Var;
        uc ucVar;
        cs2 cs2Var = (cs2) this.h;
        int d = cs2Var.d(jf2Var);
        if (d >= 0 && (dd3Var = (dd3) cs2Var.i(d)) != null) {
            int i2 = dd3Var.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                dd3Var.a = i3;
                if (i == 4) {
                    ucVar = dd3Var.b;
                } else if (i == 8) {
                    ucVar = dd3Var.c;
                } else {
                    ya.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    cs2Var.g(d);
                    dd3Var.a = 0;
                    dd3Var.b = null;
                    dd3Var.c = null;
                    dd3.d.a(dd3Var);
                }
                return ucVar;
            }
        }
        return null;
    }

    public void p(jf2 jf2Var) {
        dd3 dd3Var = (dd3) ((cs2) this.h).get(jf2Var);
        if (dd3Var == null) {
            return;
        }
        dd3Var.a &= -2;
    }

    public void q(jf2 jf2Var) {
        ti1 ti1Var = (ti1) this.i;
        int e = ti1Var.e() - 1;
        while (true) {
            if (e < 0) {
                break;
            }
            if (jf2Var == ti1Var.f(e)) {
                Object[] objArr = ti1Var.j;
                Object obj = objArr[e];
                Object obj2 = wa2.d;
                if (obj != obj2) {
                    objArr[e] = obj2;
                    ti1Var.h = true;
                }
            } else {
                e--;
            }
        }
        dd3 dd3Var = (dd3) ((cs2) this.h).remove(jf2Var);
        if (dd3Var != null) {
            dd3Var.a = 0;
            dd3Var.b = null;
            dd3Var.c = null;
            dd3.d.a(dd3Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r0 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        r0.setTag(r5.getTabBarItemTestID());
        defpackage.tc3.p(r0, new defpackage.bb2(9, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r(android.view.MenuItem r4, defpackage.s03 r5) {
        /*
            r3 = this;
            r4.getClass()
            r5.getClass()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L13
            java.lang.String r0 = r5.getTabBarItemAccessibilityLabel()
            defpackage.oc2.o(r4, r0)
        L13:
            int r4 = r4.getItemId()
            java.lang.Object r3 = r3.h
            zy r3 = (defpackage.zy) r3
            android.view.ViewGroup r3 = r3.getMenuViewGroup()
            r3.getClass()
            r0 = 0
        L23:
            int r1 = r3.getChildCount()
            if (r0 >= r1) goto L40
            int r1 = r0 + 1
            android.view.View r0 = r3.getChildAt(r0)
            if (r0 == 0) goto L3a
            int r2 = r0.getId()
            if (r2 != r4) goto L38
            goto L41
        L38:
            r0 = r1
            goto L23
        L3a:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            r3.<init>()
            throw r3
        L40:
            r0 = 0
        L41:
            if (r0 == 0) goto L54
            java.lang.String r3 = r5.getTabBarItemTestID()
            r0.setTag(r3)
            bb2 r3 = new bb2
            r4 = 9
            r3.<init>(r4, r5)
            defpackage.tc3.p(r0, r3)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs2.r(android.view.MenuItem, s03):void");
    }

    public jq2 t(r73 r73Var, List list, h41 h41Var) {
        ea3 ea3Var;
        p73 p73Var = r73Var.a;
        jq2 jq2Var = new jq2();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ed1 ed1Var = (ed1) it.next();
            cr c = ed1Var.h0().c();
            if (c instanceof rn1) {
                Set set = h41Var.e;
                ea3 m0 = ed1Var.m0();
                if (m0 instanceof wl0) {
                    wl0 wl0Var = (wl0) m0;
                    ks2 ks2Var = wl0Var.i;
                    if (!ks2Var.h0().getParameters().isEmpty() && ks2Var.h0().c() != null) {
                        List<h73> parameters = ks2Var.h0().getParameters();
                        parameters.getClass();
                        ArrayList arrayList = new ArrayList(ws.T(parameters));
                        for (h73 h73Var : parameters) {
                            m73 m73Var = (m73) us.l0(h73Var.getIndex(), ed1Var.d0());
                            boolean z = set != null && set.contains(h73Var);
                            if (m73Var != null && !z) {
                                ed1 b = m73Var.b();
                                b.getClass();
                                if (p73Var.d(b) != null) {
                                    arrayList.add(m73Var);
                                }
                            }
                            m73Var = new cx2(h73Var);
                            arrayList.add(m73Var);
                        }
                        ks2Var = m83.W(ks2Var, arrayList, null, 2);
                    }
                    ks2 ks2Var2 = wl0Var.j;
                    if (!ks2Var2.h0().getParameters().isEmpty() && ks2Var2.h0().c() != null) {
                        List<h73> parameters2 = ks2Var2.h0().getParameters();
                        parameters2.getClass();
                        ArrayList arrayList2 = new ArrayList(ws.T(parameters2));
                        for (h73 h73Var2 : parameters2) {
                            m73 m73Var2 = (m73) us.l0(h73Var2.getIndex(), ed1Var.d0());
                            boolean z2 = set != null && set.contains(h73Var2);
                            if (m73Var2 != null && !z2) {
                                ed1 b2 = m73Var2.b();
                                b2.getClass();
                                if (p73Var.d(b2) != null) {
                                    arrayList2.add(m73Var2);
                                }
                            }
                            m73Var2 = new cx2(h73Var2);
                            arrayList2.add(m73Var2);
                        }
                        ks2Var2 = m83.W(ks2Var2, arrayList2, null, 2);
                    }
                    ea3Var = m83.r(ks2Var, ks2Var2);
                } else {
                    if (!(m0 instanceof ks2)) {
                        ka1.a();
                        return null;
                    }
                    ks2 ks2Var3 = (ks2) m0;
                    if (ks2Var3.h0().getParameters().isEmpty() || ks2Var3.h0().c() == null) {
                        ea3Var = ks2Var3;
                    } else {
                        List<h73> parameters3 = ks2Var3.h0().getParameters();
                        parameters3.getClass();
                        ArrayList arrayList3 = new ArrayList(ws.T(parameters3));
                        for (h73 h73Var3 : parameters3) {
                            m73 m73Var3 = (m73) us.l0(h73Var3.getIndex(), ed1Var.d0());
                            boolean z3 = set != null && set.contains(h73Var3);
                            if (m73Var3 != null && !z3) {
                                ed1 b3 = m73Var3.b();
                                b3.getClass();
                                if (p73Var.d(b3) != null) {
                                    arrayList3.add(m73Var3);
                                }
                            }
                            m73Var3 = new cx2(h73Var3);
                            arrayList3.add(m73Var3);
                        }
                        ea3Var = m83.W(ks2Var3, arrayList3, null, 2);
                    }
                }
                jq2Var.add(r73Var.f(f00.O(ea3Var, m0), ib3.l));
            } else if (c instanceof h73) {
                Set set2 = h41Var.e;
                if (set2 == null || !set2.contains(c)) {
                    List upperBounds = ((h73) c).getUpperBounds();
                    upperBounds.getClass();
                    jq2Var.addAll(t(r73Var, upperBounds, h41Var));
                } else {
                    jq2Var.add(i(h41Var));
                }
            }
        }
        qj1 qj1Var = jq2Var.h;
        qj1Var.d();
        return qj1Var.p > 0 ? jq2Var : jq2.i;
    }
}
