package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g43 implements yc1 {
    public final /* synthetic */ int h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;

    public /* synthetic */ g43() {
        this.h = 2;
    }

    public g43(Context context) {
        this.h = 0;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.l = layoutParams;
        this.m = new Rect();
        this.n = new int[2];
        this.o = new int[2];
        this.i = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.j = inflate;
        this.k = (TextView) inflate.findViewById(R.id.message);
        layoutParams.setTitle(g43.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = WorkletsWebSocket.CLOSE_PROTOCOL_ERROR;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public g43(c9 c9Var, rn1 rn1Var, lq lqVar, List list, xt2 xt2Var) {
        this.h = 1;
        this.k = c9Var;
        this.l = rn1Var;
        this.m = lqVar;
        this.n = list;
        this.o = xt2Var;
        this.i = c9Var;
        this.j = new HashMap();
    }

    public g43(hp1 hp1Var, vn0 vn0Var, zb3 zb3Var, g43 g43Var, List list) {
        this.h = 3;
        hp1Var.getClass();
        list.getClass();
        this.i = hp1Var;
        this.j = vn0Var;
        this.k = zb3Var;
        this.l = g43Var;
        this.m = list;
        this.n = new LinkedHashMap();
        gn1.a.getClass();
        this.o = fn1.a();
    }

    public g43(ib ibVar, g43 g43Var, List list, String str, String str2) {
        Map linkedHashMap;
        this.h = 4;
        list.getClass();
        this.i = ibVar;
        this.j = g43Var;
        this.k = str;
        this.l = str2;
        sh1 sh1Var = ((w40) ibVar.a).a;
        int i = 0;
        this.m = sh1Var.c(new s63(i, this));
        this.n = sh1Var.c(new s63(1, this));
        if (list.isEmpty()) {
            linkedHashMap = ad0.h;
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                v22 v22Var = (v22) it.next();
                linkedHashMap.put(Integer.valueOf(v22Var.k), new v50((ib) this.i, v22Var, i));
                i++;
            }
        }
        this.o = linkedHashMap;
    }

    public static ks2 a(ks2 ks2Var, ed1 ed1Var) {
        vc1 o = ij.o(ks2Var);
        w6 annotations = ks2Var.getAnnotations();
        ed1 w = wa2.w(ks2Var);
        List t = wa2.t(ks2Var);
        List f0 = us.f0(wa2.z(ks2Var));
        ArrayList arrayList = new ArrayList(ws.T(f0));
        Iterator it = f0.iterator();
        while (it.hasNext()) {
            arrayList.add(((m73) it.next()).b());
        }
        return wa2.m(o, annotations, w, t, arrayList, ed1Var, true).n0(ks2Var.k0());
    }

    public static final ArrayList e(q22 q22Var, g43 g43Var) {
        List list = q22Var.k;
        list.getClass();
        q22 O = f73.O(q22Var, (vn0) ((ib) g43Var.i).d);
        Iterable e = O != null ? e(O, g43Var) : null;
        if (e == null) {
            e = zc0.h;
        }
        return us.u0(list, e);
    }

    public static f63 f(List list, w6 w6Var) {
        f63 c;
        ArrayList arrayList = new ArrayList(ws.T(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((g30) it.next()).getClass();
            if (w6Var.isEmpty()) {
                f63.i.getClass();
                c = f63.j;
            } else {
                qs2 qs2Var = f63.i;
                List w = zk2.w(new z6(w6Var));
                qs2Var.getClass();
                c = qs2.c(w);
            }
            arrayList.add(c);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            at.W(arrayList2, (Iterable) it2.next());
        }
        f63.i.getClass();
        return qs2.c(arrayList2);
    }

    public static final rn1 m(g43 g43Var, q22 q22Var, int i) {
        ib ibVar = (ib) g43Var.i;
        lq l = fr0.l((hp1) ibVar.b, i);
        zp2<q22> S = bq2.S(q22Var, new s63(2, g43Var));
        ArrayList arrayList = new ArrayList();
        for (q22 q22Var2 : S) {
            q22Var2.getClass();
            arrayList.add(Integer.valueOf(q22Var2.k.size()));
        }
        int O = bq2.O(bq2.S(l, t63.i));
        while (arrayList.size() < O) {
            arrayList.add(0);
        }
        return ((w40) ibVar.a).l.r(l, arrayList);
    }

    public Integer b(int i) {
        Integer num = (Integer) ((LinkedHashMap) this.n).get(Integer.valueOf(i));
        if (num != null) {
            return num;
        }
        g43 g43Var = (g43) this.l;
        if (g43Var != null) {
            return g43Var.b(i);
        }
        return null;
    }

    public h73 c(int i) {
        h73 h73Var = (h73) ((Map) this.o).get(Integer.valueOf(i));
        if (h73Var != null) {
            return h73Var;
        }
        g43 g43Var = (g43) this.j;
        if (g43Var != null) {
            return g43Var.c(i);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x037e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.ks2 d(defpackage.q22 r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g43.d(q22, boolean):ks2");
    }

    @Override // defpackage.yc1
    public void g() {
        c9 c9Var = (c9) this.k;
        lq lqVar = (lq) this.m;
        HashMap hashMap = (HashMap) this.j;
        hashMap.getClass();
        boolean z = false;
        if (lqVar.equals(ku2.b)) {
            Object obj = hashMap.get(gp1.e("value"));
            a81 a81Var = obj instanceof a81 ? (a81) obj : null;
            if (a81Var != null) {
                Object obj2 = a81Var.a;
                y71 y71Var = obj2 instanceof y71 ? (y71) obj2 : null;
                if (y71Var != null) {
                    z = c9Var.s(y71Var.a.a);
                }
            }
        }
        if (z || c9Var.s(lqVar)) {
            return;
        }
        ((List) this.n).add(new m6(((rn1) this.l).J(), hashMap, (xt2) this.o));
    }

    @Override // defpackage.yc1
    public void h(gp1 gp1Var, oq oqVar) {
        ((HashMap) this.j).put(gp1Var, new a81(new y71(oqVar)));
    }

    @Override // defpackage.yc1
    public zc1 i(gp1 gp1Var) {
        return new l((c9) this.i, gp1Var, this);
    }

    @Override // defpackage.yc1
    public void j(gp1 gp1Var, lq lqVar, gp1 gp1Var2) {
        ((HashMap) this.j).put(gp1Var, new sd0(lqVar, gp1Var2));
    }

    public ed1 k(q22 q22Var) {
        ib ibVar = (ib) this.i;
        q22Var.getClass();
        if ((q22Var.j & 2) != 2) {
            return d(q22Var, true);
        }
        String string = ((hp1) ibVar.b).getString(q22Var.m);
        ks2 d = d(q22Var, true);
        vn0 vn0Var = (vn0) ibVar.d;
        int i = q22Var.j;
        q22 a = (i & 4) == 4 ? q22Var.n : (i & 8) == 8 ? vn0Var.a(q22Var.o) : null;
        a.getClass();
        return ((w40) ibVar.a).j.h(q22Var, string, d, d(a, true));
    }

    @Override // defpackage.yc1
    public void l(gp1 gp1Var, Object obj) {
        bv p = jj1.p(obj, (wn1) ((c9) this.i).k);
        if (p == null) {
            p = new ie0("Unsupported annotation argument: " + gp1Var);
        }
        ((HashMap) this.j).put(gp1Var, p);
    }

    @Override // defpackage.yc1
    public yc1 n(lq lqVar, gp1 gp1Var) {
        ArrayList arrayList = new ArrayList();
        return new d10(((c9) this.i).t(lqVar, xt2.f, arrayList), this, gp1Var, arrayList);
    }

    public g43 o(List list) {
        list.getClass();
        g43 g43Var = new g43((hp1) this.i, (vn0) this.j, (zb3) this.k, this, (List) this.m);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v22 v22Var = (v22) it.next();
            ((LinkedHashMap) g43Var.n).put(Integer.valueOf(v22Var.l), Integer.valueOf(v22Var.k));
        }
        return g43Var;
    }

    public String toString() {
        switch (this.h) {
            case 4:
                String str = (String) this.k;
                g43 g43Var = (g43) this.j;
                return str.concat(g43Var == null ? "" : ". Child of ".concat((String) g43Var.k));
            default:
                return super.toString();
        }
    }
}
