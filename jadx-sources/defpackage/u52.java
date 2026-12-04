package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u52 extends wl0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u52(ks2 ks2Var, ks2 ks2Var2) {
        super(ks2Var, ks2Var2);
        ks2Var.getClass();
        ks2Var2.getClass();
        gd1.a.b(ks2Var, ks2Var2);
    }

    public static final ArrayList s0(m40 m40Var, ed1 ed1Var) {
        List<m73> d0 = ed1Var.d0();
        ArrayList arrayList = new ArrayList(ws.T(d0));
        for (m73 m73Var : d0) {
            m73Var.getClass();
            StringBuilder sb = new StringBuilder();
            us.n0(zk2.w(m73Var), sb, ", ", null, null, new l40(m40Var, 0), 60);
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static final String t0(String str, String str2) {
        if (!yx2.E0(str, '<')) {
            return str;
        }
        return yx2.c1(str, '<') + '<' + str2 + '>' + yx2.b1(str, '>');
    }

    @Override // defpackage.wl0, defpackage.ed1
    public final sl1 c0() {
        cr c = h0().c();
        rn1 rn1Var = c instanceof rn1 ? (rn1) c : null;
        if (rn1Var == null) {
            wc3.b("Incorrect classifier: ", h0().c());
            return null;
        }
        sl1 L = rn1Var.L(new p52());
        L.getClass();
        return L;
    }

    @Override // defpackage.ed1
    public final ed1 l0(kd1 kd1Var) {
        kd1Var.getClass();
        ks2 ks2Var = this.i;
        ks2Var.getClass();
        ks2 ks2Var2 = this.j;
        ks2Var2.getClass();
        return new u52(ks2Var, ks2Var2);
    }

    @Override // defpackage.ea3
    public final ea3 n0(boolean z) {
        return new u52(this.i.n0(z), this.j.n0(z));
    }

    @Override // defpackage.ea3
    /* renamed from: o0 */
    public final ea3 l0(kd1 kd1Var) {
        kd1Var.getClass();
        ks2 ks2Var = this.i;
        ks2Var.getClass();
        ks2 ks2Var2 = this.j;
        ks2Var2.getClass();
        return new u52(ks2Var, ks2Var2);
    }

    @Override // defpackage.ea3
    public final ea3 p0(f63 f63Var) {
        f63Var.getClass();
        return new u52(this.i.p0(f63Var), this.j.p0(f63Var));
    }

    @Override // defpackage.wl0
    public final ks2 q0() {
        return this.i;
    }

    @Override // defpackage.wl0
    public final String r0(m40 m40Var, m40 m40Var2) {
        ks2 ks2Var = this.i;
        String W = m40Var.W(ks2Var);
        ks2 ks2Var2 = this.j;
        String W2 = m40Var.W(ks2Var2);
        if (m40Var2.a.o()) {
            return "raw (" + W + ".." + W2 + ')';
        }
        if (ks2Var2.d0().isEmpty()) {
            return m40Var.F(W, W2, ij.o(this));
        }
        ArrayList s0 = s0(m40Var, ks2Var);
        ArrayList s02 = s0(m40Var, ks2Var2);
        String o0 = us.o0(s0, ", ", null, null, cb1.t, 30);
        ArrayList M0 = us.M0(s0, s02);
        if (!M0.isEmpty()) {
            Iterator it = M0.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                String str = (String) pair.h;
                String str2 = (String) pair.i;
                if (!a21.h(str, yx2.S0(str2, "out ")) && !str2.equals("*")) {
                    break;
                }
            }
        }
        W2 = t0(W2, o0);
        String t0 = t0(W, o0);
        return t0.equals(W2) ? t0 : m40Var.F(t0, W2, ij.o(this));
    }
}
