package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g50 extends o implements k00 {
    public final ph1 A;
    public final f32 B;
    public final w6 C;
    public final i12 l;
    public final tg m;
    public final xt2 n;
    public final lq o;
    public final pn1 p;
    public final u40 q;
    public final nq r;
    public final ib s;
    public final tl1 t;
    public final f50 u;
    public final jm2 v;
    public final l w;
    public final k00 x;
    public final ph1 y;
    public final qh1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public g50(ib ibVar, i12 i12Var, hp1 hp1Var, tg tgVar, xt2 xt2Var) {
        super(((w40) ibVar.a).a, fr0.l(hp1Var, i12Var.l).f());
        nq nqVar;
        tl1 tl1Var;
        ibVar.getClass();
        i12Var.getClass();
        hp1Var.getClass();
        xt2Var.getClass();
        this.l = i12Var;
        this.m = tgVar;
        this.n = xt2Var;
        this.o = fr0.l(hp1Var, i12Var.l);
        this.p = jj1.t((a22) ul0.e.c(i12Var.k));
        this.q = tx2.w((e32) ul0.d.c(i12Var.k));
        h12 h12Var = (h12) ul0.f.c(i12Var.k);
        int i = h12Var == null ? -1 : i32.b[h12Var.ordinal()];
        nq nqVar2 = nq.j;
        nq nqVar3 = nq.h;
        switch (i) {
            case 1:
            default:
                nqVar = nqVar3;
                break;
            case 2:
                nqVar3 = nq.i;
                nqVar = nqVar3;
                break;
            case 3:
                nqVar = nqVar2;
                break;
            case 4:
                nqVar3 = nq.k;
                nqVar = nqVar3;
                break;
            case BinaryTag.DOUBLE /* 5 */:
                nqVar3 = nq.l;
                nqVar = nqVar3;
                break;
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
                nqVar3 = nq.m;
                nqVar = nqVar3;
                break;
        }
        this.r = nqVar;
        List list = i12Var.n;
        list.getClass();
        w22 w22Var = i12Var.M;
        w22Var.getClass();
        vn0 vn0Var = new vn0(w22Var);
        zb3 zb3Var = zb3.b;
        d32 d32Var = i12Var.O;
        d32Var.getClass();
        ib a = ibVar.a(this, list, hp1Var, vn0Var, f00.r(d32Var), tgVar);
        w40 w40Var = (w40) a.a;
        sh1 sh1Var = w40Var.a;
        this.s = a;
        boolean booleanValue = ul0.m.c(i12Var.k).booleanValue();
        int i2 = 0;
        if (nqVar == nqVar2) {
            tl1Var = new sx2(sh1Var, this, booleanValue || a21.h(w40Var.s.d(), Boolean.TRUE));
        } else {
            tl1Var = rl1.b;
        }
        this.t = tl1Var;
        this.u = new f50(this);
        jj1 jj1Var = jm2.d;
        ((fs1) w40Var.q).getClass();
        dl dlVar = new dl(1, this, e50.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0, 2);
        jj1Var.getClass();
        sh1Var.getClass();
        this.v = new jm2(this, sh1Var, dlVar);
        this.w = nqVar == nqVar2 ? new l(this) : null;
        k00 k00Var = (k00) ibVar.c;
        this.x = k00Var;
        this.y = new ph1(sh1Var, new a50(this, i2));
        this.z = new qh1(sh1Var, new a50(this, 1));
        new ph1(sh1Var, new a50(this, 2));
        sh1Var.a(new a50(this, 3));
        this.A = new ph1(sh1Var, new a50(this, 4));
        hp1 hp1Var2 = (hp1) a.b;
        vn0 vn0Var2 = (vn0) a.d;
        g50 g50Var = k00Var instanceof g50 ? (g50) k00Var : null;
        this.B = new f32(i12Var, hp1Var2, vn0Var2, xt2Var, g50Var != null ? g50Var.B : null);
        this.C = !ul0.c.c(i12Var.k).booleanValue() ? js1.j : new rs1(sh1Var, new a50(this, 5));
    }

    @Override // defpackage.il1
    public final boolean O() {
        return ul0.j.c(this.l.k).booleanValue();
    }

    @Override // defpackage.dr
    public final boolean P() {
        return ul0.g.c(this.l.k).booleanValue();
    }

    @Override // defpackage.il1
    public final boolean b0() {
        return false;
    }

    @Override // defpackage.m00
    public final xt2 d() {
        return this.n;
    }

    @Override // defpackage.rn1
    public final Collection g() {
        return (Collection) this.z.invoke();
    }

    @Override // defpackage.rn1, defpackage.dr
    public final List g0() {
        return us.G0(((Map) ((g43) this.s.h).o).values());
    }

    @Override // defpackage.d6
    public final w6 getAnnotations() {
        return this.C;
    }

    @Override // defpackage.rn1, defpackage.il1
    public final u40 getVisibility() {
        return this.q;
    }

    @Override // defpackage.rn1
    public final sl1 h0() {
        return this.t;
    }

    @Override // defpackage.k00
    public final k00 i() {
        return this.x;
    }

    @Override // defpackage.il1
    public final boolean isExternal() {
        return ul0.i.c(this.l.k).booleanValue();
    }

    @Override // defpackage.rn1
    public final boolean isInline() {
        if (!ul0.k.c(this.l.k).booleanValue()) {
            return false;
        }
        tg tgVar = this.m;
        int i = tgVar.b;
        if (i >= 1) {
            if (i > 1) {
                return false;
            }
            int i2 = tgVar.c;
            if (i2 >= 4 && (i2 > 4 || tgVar.d > 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.o, defpackage.rn1
    public final List k() {
        ib ibVar = this.s;
        List n = f73.n(this.l, (vn0) ibVar.d);
        ArrayList arrayList = new ArrayList(ws.T(n));
        Iterator it = n.iterator();
        while (it.hasNext()) {
            arrayList.add(new pd1(k0(), new jw(this, ((g43) ibVar.h).k((q22) it.next()), (gp1) null), js1.j));
        }
        return arrayList;
    }

    @Override // defpackage.rn1
    public final nq m() {
        return this.r;
    }

    @Override // defpackage.rn1
    public final sl1 n0(kd1 kd1Var) {
        jm2 jm2Var = this.v;
        o oVar = jm2Var.a;
        int i = t40.a;
        r40.d(oVar).getClass();
        return (sl1) pa3.N(jm2Var.c, jm2.e[0]);
    }

    @Override // defpackage.rn1
    public final bq o0() {
        return (bq) this.y.invoke();
    }

    @Override // defpackage.rn1
    public final va3 p0() {
        return (va3) this.A.invoke();
    }

    @Override // defpackage.rn1
    public final boolean q0() {
        return ul0.f.c(this.l.k) == h12.COMPANION_OBJECT;
    }

    @Override // defpackage.rn1
    public final boolean r0() {
        return ul0.h.c(this.l.k).booleanValue();
    }

    @Override // defpackage.cr
    public final k63 s() {
        return this.u;
    }

    @Override // defpackage.rn1
    public final boolean s0() {
        return ul0.l.c(this.l.k).booleanValue();
    }

    @Override // defpackage.rn1, defpackage.il1
    public final pn1 t() {
        return this.p;
    }

    @Override // defpackage.rn1
    public final boolean t0() {
        return ul0.k.c(this.l.k).booleanValue() && this.m.a(1, 4, 2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("deserialized ");
        sb.append(O() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }

    public final e50 w0() {
        ((fs1) ((w40) this.s.a).q).getClass();
        jm2 jm2Var = this.v;
        jm2Var.getClass();
        o oVar = jm2Var.a;
        int i = t40.a;
        r40.d(oVar).getClass();
        return (e50) ((sl1) pa3.N(jm2Var.c, jm2.e[0]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002b, code lost:
    
        if (r0 == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ks2 x0(defpackage.gp1 r5) {
        /*
            r4 = this;
            e50 r4 = r4.w0()
            hs1 r0 = defpackage.hs1.n
            java.util.Collection r4 = r4.c(r5, r0)
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
            r0 = 0
            r1 = r5
        L11:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r4.next()
            r3 = r2
            r02 r3 = (defpackage.r02) r3
            pd1 r3 = r3.z()
            if (r3 != 0) goto L11
            if (r0 == 0) goto L28
        L26:
            r1 = r5
            goto L2e
        L28:
            r0 = 1
            r1 = r2
            goto L11
        L2b:
            if (r0 != 0) goto L2e
            goto L26
        L2e:
            r02 r1 = (defpackage.r02) r1
            if (r1 == 0) goto L36
            ed1 r5 = r1.getType()
        L36:
            ks2 r5 = (defpackage.ks2) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g50.x0(gp1):ks2");
    }
}
