package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nl1 {
    public final ib a;
    public final m9 b;

    public nl1(ib ibVar) {
        this.a = ibVar;
        w40 w40Var = (w40) ibVar.a;
        this.b = new m9(w40Var.b, w40Var.l);
    }

    public final h32 a(k00 k00Var) {
        if (k00Var instanceof zv1) {
            xo0 xo0Var = ((aw1) ((zv1) k00Var)).l;
            ib ibVar = this.a;
            return new g32(xo0Var, (hp1) ibVar.b, (vn0) ibVar.d, (i50) ibVar.g);
        }
        if (k00Var instanceof g50) {
            return ((g50) k00Var).B;
        }
        return null;
    }

    public final w6 b(gt0 gt0Var, int i, int i2) {
        return !ul0.c.c(i).booleanValue() ? js1.j : new rs1(((w40) this.a.a).a, new kl1(this, gt0Var, i2, 0));
    }

    public final w6 c(g22 g22Var, boolean z) {
        return !ul0.c.c(g22Var.k).booleanValue() ? js1.j : new rs1(((w40) this.a.a).a, new ll1(this, z, g22Var));
    }

    public final z40 d(l12 l12Var, boolean z) {
        ib a;
        u40 u40Var;
        ib ibVar = this.a;
        k00 k00Var = (k00) ibVar.c;
        k00Var.getClass();
        rn1 rn1Var = (rn1) k00Var;
        z40 z40Var = new z40(rn1Var, null, b(l12Var, l12Var.k, 1), z, 1, l12Var, (hp1) ibVar.b, (vn0) ibVar.d, (zb3) ibVar.e, (i50) ibVar.g, null);
        a = ibVar.a(z40Var, zc0.h, (hp1) ibVar.b, (vn0) ibVar.d, (zb3) ibVar.e, (tg) ibVar.f);
        nl1 nl1Var = (nl1) a.i;
        List list = l12Var.l;
        list.getClass();
        List g = nl1Var.g(list, l12Var, 1);
        e32 e32Var = (e32) ul0.d.c(l12Var.k);
        switch (e32Var == null ? -1 : j32.b[e32Var.ordinal()]) {
            case 1:
                u40Var = v40.d;
                u40Var.getClass();
                break;
            case 2:
                u40Var = v40.a;
                u40Var.getClass();
                break;
            case 3:
                u40Var = v40.b;
                u40Var.getClass();
                break;
            case 4:
                u40Var = v40.c;
                u40Var.getClass();
                break;
            case BinaryTag.DOUBLE /* 5 */:
                u40Var = v40.e;
                u40Var.getClass();
                break;
            case BinaryTag.LIST /* 6 */:
                u40Var = v40.f;
                u40Var.getClass();
                break;
            default:
                u40Var = v40.a;
                u40Var.getClass();
                break;
        }
        z40Var.W0(g, u40Var);
        z40Var.S0(rn1Var.J());
        z40Var.y = rn1Var.O();
        z40Var.C = !ul0.o.c(l12Var.k).booleanValue();
        return z40Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0098, code lost:
    
        if (r5 != 4) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.t50 e(defpackage.y12 r28) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl1.e(y12):t50");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x028c  */
    /* JADX WARN: Type inference failed for: r12v22, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.s50 f(defpackage.g22 r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl1.f(g22, boolean):s50");
    }

    public final List g(List list, gt0 gt0Var, int i) {
        int i2;
        w6 w6Var;
        nl1 nl1Var = this;
        ib ibVar = nl1Var.a;
        vn0 vn0Var = (vn0) ibVar.d;
        g43 g43Var = (g43) ibVar.h;
        k00 k00Var = (k00) ibVar.c;
        k00Var.getClass();
        mm mmVar = (mm) k00Var;
        k00 i3 = mmVar.i();
        i3.getClass();
        h32 a = nl1Var.a(i3);
        ArrayList arrayList = new ArrayList(ws.T(list));
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            ed1 ed1Var = null;
            if (i4 < 0) {
                vs.S();
                throw null;
            }
            y22 y22Var = (y22) obj;
            int i6 = (y22Var.j & 1) == 1 ? y22Var.k : 0;
            if (a == null || !ul0.c.c(i6).booleanValue()) {
                i2 = i4;
                w6Var = js1.j;
            } else {
                i2 = i4;
                w6Var = new rs1(((w40) ibVar.a).a, new ml1(nl1Var, a, gt0Var, i, i2, y22Var));
            }
            gp1 r = fr0.r((hp1) ibVar.b, y22Var.l);
            ed1 k = g43Var.k(f73.h0(y22Var, vn0Var));
            boolean booleanValue = ul0.H.c(i6).booleanValue();
            boolean booleanValue2 = ul0.I.c(i6).booleanValue();
            boolean booleanValue3 = ul0.J.c(i6).booleanValue();
            int i7 = y22Var.j;
            q22 a2 = (i7 & 16) == 16 ? y22Var.o : (i7 & 32) == 32 ? vn0Var.a(y22Var.p) : null;
            if (a2 != null) {
                ed1Var = g43Var.k(a2);
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new eb3(mmVar, null, i2, w6Var, r, k, booleanValue, booleanValue2, booleanValue3, ed1Var, xt2.f));
            arrayList = arrayList2;
            i4 = i5;
            nl1Var = this;
        }
        return us.G0(arrayList);
    }
}
