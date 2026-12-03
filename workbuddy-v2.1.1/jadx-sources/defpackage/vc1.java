package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class vc1 {
    public static final gp1 e = gp1.g("<built-ins module>");
    public wn1 a;
    public final qh1 b;
    public final nh1 c;
    public final sh1 d;

    public vc1(sh1 sh1Var) {
        this.d = sh1Var;
        sh1Var.a(new tc1(this, 0));
        int i = 1;
        this.b = new qh1(sh1Var, new tc1(this, i));
        this.c = sh1Var.b(new s6(this, i));
    }

    public static boolean A(ed1 ed1Var, yo0 yo0Var) {
        if (ed1Var == null) {
            a(97);
            throw null;
        }
        if (yo0Var != null) {
            return H(ed1Var.h0(), yo0Var);
        }
        a(98);
        throw null;
    }

    public static boolean B(ed1 ed1Var, yo0 yo0Var) {
        if (yo0Var != null) {
            return A(ed1Var, yo0Var) && !ed1Var.k0();
        }
        a(135);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean C(n00 n00Var) {
        if (n00Var.a().getAnnotations().b(zw2.m)) {
            return true;
        }
        if (!(n00Var instanceof r02)) {
            return false;
        }
        r02 r02Var = (r02) n00Var;
        boolean w = r02Var.w();
        u02 b = r02Var.b();
        x02 e2 = r02Var.e();
        if (b == null || !C(b)) {
            return false;
        }
        if (w) {
            return e2 != null && C(e2);
        }
        return true;
    }

    public static boolean D(ed1 ed1Var, yo0 yo0Var) {
        if (ed1Var == null) {
            a(105);
            throw null;
        }
        if (yo0Var != null) {
            return !ed1Var.k0() && A(ed1Var, yo0Var);
        }
        a(106);
        throw null;
    }

    public static boolean E(ed1 ed1Var) {
        if (ed1Var == null) {
            a(136);
            throw null;
        }
        if (ed1Var != null) {
            return A(ed1Var, zw2.b) && !u73.e(ed1Var);
        }
        a(138);
        throw null;
    }

    public static boolean F(ed1 ed1Var) {
        if (ed1Var.k0()) {
            return false;
        }
        cr c = ed1Var.h0().c();
        return (c instanceof rn1) && t((rn1) c) != null;
    }

    public static boolean G(ed1 ed1Var) {
        return D(ed1Var, zw2.f);
    }

    public static boolean H(k63 k63Var, yo0 yo0Var) {
        if (k63Var == null) {
            a(WorkletsWebSocket.HTTP_SWITCHING_PROTOCOLS);
            throw null;
        }
        if (yo0Var != null) {
            cr c = k63Var.c();
            return (c instanceof rn1) && b((rn1) c, yo0Var);
        }
        a(102);
        throw null;
    }

    public static boolean I(cr crVar) {
        if (crVar == null) {
            a(10);
            throw null;
        }
        for (cr crVar2 = crVar; crVar2 != null; crVar2 = crVar2.i()) {
            if (crVar2 instanceof zv1) {
                return ((aw1) ((zv1) crVar2)).l.c(ax2.k);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0409 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0058 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0369  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r23) {
        /*
            Method dump skipped, instructions count: 2222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc1.a(int):void");
    }

    public static boolean b(rn1 rn1Var, yo0 yo0Var) {
        if (rn1Var == null) {
            a(103);
            throw null;
        }
        if (yo0Var != null) {
            return rn1Var.getName().equals(yo0Var.f()) && yo0Var.equals(r40.g(rn1Var));
        }
        a(104);
        throw null;
    }

    public static gz1 r(cr crVar) {
        if (crVar == null) {
            a(77);
            throw null;
        }
        if (zw2.e0.contains(crVar.getName())) {
            return (gz1) zw2.g0.get(r40.g(crVar));
        }
        return null;
    }

    public static gz1 t(rn1 rn1Var) {
        if (zw2.d0.contains(rn1Var.getName())) {
            return (gz1) zw2.f0.get(r40.g(rn1Var));
        }
        return null;
    }

    public static boolean x(ed1 ed1Var) {
        if (ed1Var != null) {
            return A(ed1Var, zw2.a);
        }
        a(139);
        throw null;
    }

    public static boolean y(ed1 ed1Var) {
        if (ed1Var != null) {
            return A(ed1Var, zw2.g);
        }
        a(88);
        throw null;
    }

    public static boolean z(k00 k00Var) {
        if (k00Var != null) {
            return r40.i(k00Var, fl.class, false) != null;
        }
        a(9);
        throw null;
    }

    public final void c() {
        gp1 gp1Var = e;
        gp1Var.getClass();
        sh1 sh1Var = this.d;
        wn1 wn1Var = new wn1(gp1Var, sh1Var, this, 48);
        this.a = wn1Var;
        cl.a.getClass();
        cl clVar = (cl) bl.b.getValue();
        wn1 wn1Var2 = this.a;
        Iterable m = m();
        sx1 p = p();
        x3 d = d();
        el elVar = (el) clVar;
        elVar.getClass();
        wn1Var2.getClass();
        m.getClass();
        p.getClass();
        d.getClass();
        Set<xo0> set = ax2.r;
        dl dlVar = new dl(1, elVar.b, hl.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0, 0);
        set.getClass();
        ArrayList arrayList = new ArrayList();
        for (xo0 xo0Var : set) {
            zk.m.getClass();
            InputStream inputStream = (InputStream) dlVar.invoke(zk.a(xo0Var));
            fl t = inputStream != null ? tx2.t(xo0Var, sh1Var, wn1Var2, inputStream) : null;
            if (t != null) {
                arrayList.add(t);
            }
        }
        bw1 bw1Var = new bw1(arrayList);
        l lVar = new l(sh1Var, wn1Var2);
        tw2 tw2Var = new tw2(24, bw1Var);
        zk zkVar = zk.m;
        w40 w40Var = new w40(sh1Var, wn1Var2, tw2Var, new m9(wn1Var2, lVar, zkVar), bw1Var, m, lVar, d, p, zkVar.a, null, new ls1(sh1Var), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((fl) it.next()).J0(w40Var);
        }
        wn1Var.o = bw1Var;
        wn1 wn1Var3 = this.a;
        wn1Var3.getClass();
        wn1Var3.n = new vn0(1, mc.C0(new wn1[]{wn1Var3}));
    }

    public x3 d() {
        return nb0.i;
    }

    public final ks2 e() {
        ks2 J = k("Any").J();
        if (J != null) {
            return J;
        }
        a(51);
        throw null;
    }

    public final ed1 f(ed1 ed1Var) {
        if (ed1Var == null) {
            a(68);
            throw null;
        }
        ed1 g = g(ed1Var);
        if (g != null) {
            return g;
        }
        ya.l("not array: ", ed1Var);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ed1 g(defpackage.ed1 r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L90
            boolean r1 = y(r4)
            r2 = 0
            if (r1 == 0) goto L26
            java.util.List r3 = r4.d0()
            int r3 = r3.size()
            r1 = 1
            if (r3 == r1) goto L17
            goto L8f
        L17:
            java.util.List r3 = r4.d0()
            java.lang.Object r3 = r3.get(r2)
            m73 r3 = (defpackage.m73) r3
            ed1 r3 = r3.b()
            return r3
        L26:
            ea3 r4 = defpackage.u73.g(r4, r2)
            qh1 r3 = r3.b
            java.lang.Object r3 = r3.invoke()
            uc1 r3 = (defpackage.uc1) r3
            java.util.HashMap r3 = r3.b
            java.lang.Object r3 = r3.get(r4)
            ed1 r3 = (defpackage.ed1) r3
            if (r3 == 0) goto L3d
            return r3
        L3d:
            int r3 = defpackage.r40.a
            k63 r3 = r4.h0()
            cr r3 = r3.c()
            if (r3 != 0) goto L4b
            r3 = r0
            goto L4f
        L4b:
            vn1 r3 = defpackage.r40.e(r3)
        L4f:
            if (r3 == 0) goto L8f
            k63 r4 = r4.h0()
            cr r4 = r4.c()
            if (r4 != 0) goto L5d
        L5b:
            r3 = r0
            goto L8c
        L5d:
            java.util.Set r1 = defpackage.ca3.a
            gp1 r1 = r4.getName()
            r1.getClass()
            java.util.LinkedHashSet r2 = defpackage.ca3.d
            boolean r1 = r2.contains(r1)
            if (r1 != 0) goto L6f
            goto L5b
        L6f:
            lq r4 = defpackage.t40.f(r4)
            if (r4 != 0) goto L76
            goto L5b
        L76:
            java.util.HashMap r1 = defpackage.ca3.b
            java.lang.Object r4 = r1.get(r4)
            lq r4 = (defpackage.lq) r4
            if (r4 != 0) goto L81
            goto L5b
        L81:
            rn1 r3 = defpackage.tx2.A(r3, r4)
            if (r3 != 0) goto L88
            goto L5b
        L88:
            ks2 r3 = r3.J()
        L8c:
            if (r3 == 0) goto L8f
            return r3
        L8f:
            return r0
        L90:
            r3 = 70
            a(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vc1.g(ed1):ed1");
    }

    public final ks2 h(ea3 ea3Var) {
        if (ea3Var != null) {
            return i(ib3.j, ea3Var, js1.j);
        }
        a(83);
        throw null;
    }

    public final ks2 i(ib3 ib3Var, ed1 ed1Var, w6 w6Var) {
        if (ed1Var != null) {
            return m83.b0(ir0.C0(w6Var), k("Array"), Collections.singletonList(new cx2(ed1Var, ib3Var)));
        }
        a(79);
        throw null;
    }

    public final rn1 j(xo0 xo0Var) {
        if (xo0Var == null) {
            a(12);
            throw null;
        }
        rn1 w0 = ir0.w0(l(), xo0Var);
        if (w0 != null) {
            return w0;
        }
        a(13);
        throw null;
    }

    public final rn1 k(String str) {
        if (str != null) {
            return (rn1) this.c.invoke(gp1.e(str));
        }
        a(14);
        throw null;
    }

    public final wn1 l() {
        this.a.getClass();
        wn1 wn1Var = this.a;
        if (wn1Var != null) {
            return wn1Var;
        }
        a(7);
        throw null;
    }

    public Iterable m() {
        List singletonList = Collections.singletonList(new yk(this.d, l()));
        if (singletonList != null) {
            return singletonList;
        }
        a(5);
        throw null;
    }

    public final ks2 n() {
        ks2 J = k("Nothing").J();
        if (J != null) {
            return J;
        }
        a(49);
        throw null;
    }

    public final ks2 o() {
        ks2 n0 = e().n0(true);
        if (n0 != null) {
            return n0;
        }
        a(52);
        throw null;
    }

    public sx1 p() {
        return nb0.r;
    }

    public final ks2 q(gz1 gz1Var) {
        if (gz1Var == null) {
            a(73);
            throw null;
        }
        ks2 ks2Var = (ks2) ((uc1) this.b.invoke()).a.get(gz1Var);
        if (ks2Var != null) {
            return ks2Var;
        }
        a(74);
        throw null;
    }

    public final ks2 s(gz1 gz1Var) {
        if (gz1Var == null) {
            a(54);
            throw null;
        }
        ks2 J = k(gz1Var.h.b()).J();
        if (J != null) {
            return J;
        }
        a(55);
        throw null;
    }

    public final ks2 u() {
        ks2 J = k("String").J();
        if (J != null) {
            return J;
        }
        a(66);
        throw null;
    }

    public final rn1 v(int i) {
        return j(ax2.f.a(gp1.e(vs0.c.b + i)));
    }

    public final ks2 w() {
        ks2 J = k("Unit").J();
        if (J != null) {
            return J;
        }
        a(65);
        throw null;
    }
}
