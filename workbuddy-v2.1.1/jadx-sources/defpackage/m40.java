package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m40 implements o40 {
    public static final m40 c;
    public static final m40 d;
    public static final m40 e;
    public final p40 a;
    public final qz2 b = new qz2(new y0(7, this));

    static {
        p40 p40Var = new p40();
        dd0 dd0Var = dd0.h;
        p40Var.e(dd0Var);
        p40Var.a = true;
        new m40(p40Var);
        p40 p40Var2 = new p40();
        p40Var2.h();
        p40Var2.a = true;
        new m40(p40Var2);
        p40 p40Var3 = new p40();
        p40Var3.h();
        p40Var3.e(dd0Var);
        p40Var3.a = true;
        new m40(p40Var3);
        p40 p40Var4 = new p40();
        p40Var4.h();
        p40Var4.e(dd0Var);
        p40Var4.m();
        p40Var4.a = true;
        new m40(p40Var4);
        p40 p40Var5 = new p40();
        p40Var5.e(dd0Var);
        er erVar = er.c;
        p40Var5.f(erVar);
        ow1 ow1Var = ow1.i;
        p40Var5.d(ow1Var);
        p40Var5.a = true;
        new m40(p40Var5);
        p40 p40Var6 = new p40();
        p40Var6.h();
        p40Var6.e(dd0Var);
        p40Var6.f(erVar);
        p40Var6.k();
        p40Var6.d(ow1.j);
        p40Var6.a();
        p40Var6.c();
        p40Var6.m();
        p40Var6.g();
        p40Var6.a = true;
        new m40(p40Var6);
        p40 p40Var7 = new p40();
        p40Var7.e(n40.i);
        p40Var7.a = true;
        c = new m40(p40Var7);
        p40 p40Var8 = new p40();
        p40Var8.e(n40.j);
        p40Var8.a = true;
        new m40(p40Var8);
        p40 p40Var9 = new p40();
        p40Var9.f(erVar);
        p40Var9.d(ow1Var);
        p40Var9.a = true;
        d = new m40(p40Var9);
        p40 p40Var10 = new p40();
        p40Var10.b();
        p40Var10.f(er.b);
        p40Var10.e(n40.j);
        p40Var10.a = true;
        e = new m40(p40Var10);
        p40 p40Var11 = new p40();
        p40Var11.l();
        p40Var11.e(n40.j);
        p40Var11.a = true;
        new m40(p40Var11);
    }

    public m40(p40 p40Var) {
        this.a = p40Var;
    }

    public static void V(StringBuilder sb) {
        int length = sb.length();
        if (length == 0 || sb.charAt(length - 1) != ' ') {
            sb.append(' ');
        }
    }

    public static boolean h0(ed1 ed1Var) {
        if (!wa2.C(ed1Var)) {
            return false;
        }
        List d0 = ed1Var.d0();
        if (d0 != null && d0.isEmpty()) {
            return true;
        }
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            if (((m73) it.next()).c()) {
                return false;
            }
        }
        return true;
    }

    public static final void n(m40 m40Var, r02 r02Var, StringBuilder sb) {
        boolean r = m40Var.r();
        p40 p40Var = m40Var.a;
        if (!r) {
            li liVar = p40Var.g;
            v91[] v91VarArr = p40.Y;
            v91 v91Var = v91VarArr[5];
            liVar.getClass();
            v91Var.getClass();
            if (!((Boolean) liVar.a).booleanValue()) {
                List K = r02Var.K();
                K.getClass();
                m40Var.C(sb, K);
                if (m40Var.q().contains(n40.ANNOTATIONS)) {
                    m40Var.y(sb, r02Var, null);
                    qh0 I = r02Var.I();
                    if (I != null) {
                        m40Var.y(sb, I, r6.FIELD);
                    }
                    qh0 A = r02Var.A();
                    if (A != null) {
                        m40Var.y(sb, A, r6.PROPERTY_DELEGATE_FIELD);
                    }
                    li liVar2 = p40Var.H;
                    v91 v91Var2 = v91VarArr[32];
                    liVar2.getClass();
                    v91Var2.getClass();
                    if (((m02) liVar2.a) == m02.i) {
                        u02 b = r02Var.b();
                        if (b != null) {
                            m40Var.y(sb, b, r6.PROPERTY_GETTER);
                        }
                        x02 e2 = r02Var.e();
                        if (e2 != null) {
                            m40Var.y(sb, e2, r6.PROPERTY_SETTER);
                            List f0 = e2.f0();
                            f0.getClass();
                            eb3 eb3Var = (eb3) us.x0(f0);
                            eb3Var.getClass();
                            m40Var.y(sb, eb3Var, r6.SETTER_PARAMETER);
                        }
                    }
                }
                u40 visibility = r02Var.getVisibility();
                visibility.getClass();
                m40Var.f0(visibility, sb);
                m40Var.N(sb, m40Var.q().contains(n40.CONST) && r02Var.v(), "const");
                m40Var.K(r02Var, sb);
                m40Var.M(r02Var, sb);
                m40Var.S(r02Var, sb);
                m40Var.N(sb, m40Var.q().contains(n40.LATEINIT) && r02Var.M(), "lateinit");
                m40Var.J(r02Var, sb);
            }
            m40Var.c0(r02Var, sb, false);
            List typeParameters = r02Var.getTypeParameters();
            typeParameters.getClass();
            m40Var.b0(sb, typeParameters, true);
            pd1 z = r02Var.z();
            if (z != null) {
                m40Var.y(sb, z, r6.RECEIVER);
                ed1 type = z.getType();
                type.getClass();
                sb.append(m40Var.G(type));
                sb.append(".");
            }
        }
        m40Var.P(r02Var, sb, true);
        sb.append(": ");
        ed1 type2 = r02Var.getType();
        type2.getClass();
        sb.append(m40Var.W(type2));
        m40Var.U(r02Var, sb);
        m40Var.H(r02Var, sb);
        List typeParameters2 = r02Var.getTypeParameters();
        typeParameters2.getClass();
        m40Var.g0(sb, typeParameters2);
    }

    public static pn1 v(il1 il1Var) {
        boolean z = il1Var instanceof rn1;
        pn1 pn1Var = pn1.l;
        nq nqVar = nq.i;
        pn1 pn1Var2 = pn1.i;
        if (z) {
            return ((rn1) il1Var).m() == nqVar ? pn1Var : pn1Var2;
        }
        k00 i = il1Var.i();
        rn1 rn1Var = i instanceof rn1 ? (rn1) i : null;
        if (rn1Var == null || !(il1Var instanceof om)) {
            return pn1Var2;
        }
        om omVar = (om) il1Var;
        Collection j = omVar.j();
        j.getClass();
        boolean isEmpty = j.isEmpty();
        pn1 pn1Var3 = pn1.k;
        return (isEmpty || rn1Var.t() == pn1Var2) ? (rn1Var.m() != nqVar || a21.h(omVar.getVisibility(), v40.a)) ? pn1Var2 : omVar.t() == pn1Var ? pn1Var : pn1Var3 : pn1Var3;
    }

    public final void A(dr drVar, StringBuilder sb) {
        List g0 = drVar.g0();
        g0.getClass();
        List parameters = drVar.s().getParameters();
        parameters.getClass();
        if (u() && drVar.P() && parameters.size() > g0.size()) {
            sb.append(" /*captured type parameters: ");
            a0(sb, parameters.subList(g0.size(), parameters.size()));
            sb.append("*/");
        }
    }

    public final String B(bv bvVar) {
        li liVar = this.a.v;
        v91 v91Var = p40.Y[20];
        liVar.getClass();
        v91Var.getClass();
        Function1 function1 = (Function1) liVar.a;
        if (function1 != null) {
            return (String) function1.invoke(bvVar);
        }
        if (bvVar instanceof lc) {
            Iterable iterable = (Iterable) ((lc) bvVar).a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String B = B((bv) it.next());
                if (B != null) {
                    arrayList.add(B);
                }
            }
            return us.o0(arrayList, ", ", "{", "}", null, 56);
        }
        if (bvVar instanceof u6) {
            return yx2.S0(x((l6) ((u6) bvVar).a, null), "@");
        }
        if (!(bvVar instanceof a81)) {
            return bvVar.toString();
        }
        z71 z71Var = (z71) ((a81) bvVar).a;
        if (z71Var instanceof x71) {
            return ((x71) z71Var).a + "::class";
        }
        if (!(z71Var instanceof y71)) {
            ka1.a();
            return null;
        }
        oq oqVar = ((y71) z71Var).a;
        String str = oqVar.a.a().a.a;
        for (int i = 0; i < oqVar.b; i++) {
            str = "kotlin.Array<" + str + '>';
        }
        return str + "::class";
    }

    public final void C(StringBuilder sb, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb.append("context(");
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            pd1 pd1Var = (pd1) it.next();
            y(sb, pd1Var, r6.RECEIVER);
            ed1 type = pd1Var.getType();
            type.getClass();
            sb.append(G(type));
            if (i == list.size() - 1) {
                sb.append(") ");
            } else {
                sb.append(", ");
            }
            i = i2;
        }
    }

    public final void D(StringBuilder sb, ks2 ks2Var) {
        y(sb, ks2Var, null);
        if (pa3.S(ks2Var)) {
            boolean z = ks2Var instanceof ee0;
            p40 p40Var = this.a;
            if (z && ((ee0) ks2Var).k.i) {
                li liVar = p40Var.V;
                v91 v91Var = p40.Y[47];
                liVar.getClass();
                v91Var.getClass();
                if (((Boolean) liVar.a).booleanValue()) {
                    he0 he0Var = he0.a;
                    if (z) {
                        boolean z2 = ((ee0) ks2Var).k.i;
                    }
                    k63 h0 = ks2Var.h0();
                    h0.getClass();
                    sb.append(E(((fe0) h0).b[0]));
                }
            }
            if (z) {
                li liVar2 = p40Var.X;
                v91 v91Var2 = p40.Y[49];
                liVar2.getClass();
                v91Var2.getClass();
                if (!((Boolean) liVar2.a).booleanValue()) {
                    sb.append(((ee0) ks2Var).o);
                    sb.append(X(ks2Var.d0()));
                }
            }
            sb.append(ks2Var.h0().toString());
            sb.append(X(ks2Var.d0()));
        } else {
            k63 h02 = ks2Var.h0();
            cr c2 = ks2Var.h0().c();
            rz m = tx2.m(ks2Var, c2 instanceof dr ? (dr) c2 : null, 0);
            if (m == null) {
                sb.append(Y(h02));
                sb.append(X(ks2Var.d0()));
            } else {
                T(sb, m);
            }
        }
        if (ks2Var.k0()) {
            sb.append("?");
        }
        if (ks2Var instanceof m30) {
            sb.append(" & Any");
        }
    }

    public final String E(String str) {
        int ordinal = s().ordinal();
        if (ordinal == 0) {
            return str;
        }
        if (ordinal == 1) {
            return jv1.g("<font color=red><b>", str, "</b></font>");
        }
        ka1.a();
        return null;
    }

    public final String F(String str, String str2, vc1 vc1Var) {
        str.getClass();
        str2.getClass();
        if (aq1.B0(str, str2)) {
            return gy2.D0(str2, "(", false) ? jv1.g("(", str, ")!") : str.concat("!");
        }
        String d1 = yx2.d1(p().b(vc1Var.j(zw2.C), this), "Collection");
        String i0 = aq1.i0(str, d1.concat("Mutable"), str2, d1, d1.concat("(Mutable)"));
        if (i0 != null) {
            return i0;
        }
        String i02 = aq1.i0(str, d1.concat("MutableMap.MutableEntry"), str2, d1.concat("Map.Entry"), d1.concat("(Mutable)Map.(Mutable)Entry"));
        if (i02 != null) {
            return i02;
        }
        String d12 = yx2.d1(p().b(vc1Var.k("Array"), this), "Array");
        String i03 = aq1.i0(str, d12.concat(o("Array<")), str2, d12.concat(o("Array<out ")), d12.concat(o("Array<(out) ")));
        if (i03 != null) {
            return i03;
        }
        return "(" + str + ".." + str2 + ')';
    }

    public final String G(ed1 ed1Var) {
        String W = W(ed1Var);
        if ((!h0(ed1Var) || u73.e(ed1Var)) && !(ed1Var instanceof m30)) {
            return W;
        }
        return "(" + W + ')';
    }

    public final void H(fb3 fb3Var, StringBuilder sb) {
        bv a0;
        String B;
        li liVar = this.a.u;
        v91 v91Var = p40.Y[19];
        liVar.getClass();
        v91Var.getClass();
        if (!((Boolean) liVar.a).booleanValue() || (a0 = fb3Var.a0()) == null || (B = B(a0)) == null) {
            return;
        }
        sb.append(" = ");
        sb.append(o(B));
    }

    public final String I(String str) {
        int ordinal = s().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                ka1.a();
                return null;
            }
            li liVar = this.a.W;
            v91 v91Var = p40.Y[48];
            liVar.getClass();
            v91Var.getClass();
            if (!((Boolean) liVar.a).booleanValue()) {
                return jv1.g("<b>", str, "</b>");
            }
        }
        return str;
    }

    public final void J(om omVar, StringBuilder sb) {
        String str;
        if (q().contains(n40.MEMBER_KIND) && u() && omVar.B() != 1) {
            sb.append("/*");
            int B = omVar.B();
            if (B == 1) {
                str = "DECLARATION";
            } else if (B == 2) {
                str = "FAKE_OVERRIDE";
            } else if (B == 3) {
                str = "DELEGATION";
            } else {
                if (B != 4) {
                    throw null;
                }
                str = "SYNTHESIZED";
            }
            sb.append(wu1.O(str));
            sb.append("*/ ");
        }
    }

    public final void K(il1 il1Var, StringBuilder sb) {
        N(sb, il1Var.isExternal(), "external");
        boolean z = false;
        N(sb, q().contains(n40.EXPECT) && il1Var.O(), "expect");
        if (q().contains(n40.ACTUAL) && il1Var.b0()) {
            z = true;
        }
        N(sb, z, "actual");
    }

    public final void L(pn1 pn1Var, StringBuilder sb, pn1 pn1Var2) {
        li liVar = this.a.p;
        v91 v91Var = p40.Y[14];
        liVar.getClass();
        v91Var.getClass();
        if (((Boolean) liVar.a).booleanValue() || pn1Var != pn1Var2) {
            N(sb, q().contains(n40.MODALITY), wu1.O(pn1Var.name()));
        }
    }

    public final void M(om omVar, StringBuilder sb) {
        if (r40.r(omVar) && omVar.t() == pn1.i) {
            return;
        }
        li liVar = this.a.B;
        v91 v91Var = p40.Y[26];
        liVar.getClass();
        v91Var.getClass();
        if (((iv1) liVar.a) == iv1.h && omVar.t() == pn1.k && !omVar.j().isEmpty()) {
            return;
        }
        pn1 t = omVar.t();
        t.getClass();
        L(t, sb, v(omVar));
    }

    public final void N(StringBuilder sb, boolean z, String str) {
        if (z) {
            sb.append(I(str));
            sb.append(" ");
        }
    }

    public final String O(gp1 gp1Var, boolean z) {
        String o = o(aq1.g0(gp1Var));
        li liVar = this.a.W;
        v91 v91Var = p40.Y[48];
        liVar.getClass();
        v91Var.getClass();
        return (((Boolean) liVar.a).booleanValue() && s() == rh2.i && z) ? jv1.g("<b>", o, "</b>") : o;
    }

    public final void P(k00 k00Var, StringBuilder sb, boolean z) {
        gp1 name = k00Var.getName();
        name.getClass();
        sb.append(O(name, z));
    }

    public final void Q(StringBuilder sb, ed1 ed1Var) {
        ea3 m0 = ed1Var.m0();
        e eVar = m0 instanceof e ? (e) m0 : null;
        if (eVar == null) {
            R(sb, ed1Var);
            return;
        }
        ks2 ks2Var = eVar.j;
        ks2 ks2Var2 = eVar.i;
        p40 p40Var = this.a;
        li liVar = p40Var.R;
        v91[] v91VarArr = p40.Y;
        v91 v91Var = v91VarArr[42];
        liVar.getClass();
        v91Var.getClass();
        boolean booleanValue = ((Boolean) liVar.a).booleanValue();
        ph2 ph2Var = rh2.i;
        if (booleanValue) {
            R(sb, ks2Var2);
            li liVar2 = p40Var.S;
            v91 v91Var2 = v91VarArr[43];
            liVar2.getClass();
            v91Var2.getClass();
            if (((Boolean) liVar2.a).booleanValue()) {
                if (s() == ph2Var) {
                    sb.append("<font color=\"808080\"><i>");
                }
                sb.append(" /* ");
                sb.append("from: ");
                R(sb, ks2Var);
                sb.append(" */");
                if (s() == ph2Var) {
                    sb.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        R(sb, ks2Var);
        li liVar3 = p40Var.Q;
        v91 v91Var3 = v91VarArr[41];
        liVar3.getClass();
        v91Var3.getClass();
        if (((Boolean) liVar3.a).booleanValue()) {
            if (s() == ph2Var) {
                sb.append("<font color=\"808080\"><i>");
            }
            sb.append(" /* ");
            sb.append("= ");
            R(sb, ks2Var2);
            sb.append(" */");
            if (s() == ph2Var) {
                sb.append("</i></font>");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R(java.lang.StringBuilder r23, defpackage.ed1 r24) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m40.R(java.lang.StringBuilder, ed1):void");
    }

    public final void S(om omVar, StringBuilder sb) {
        if (q().contains(n40.OVERRIDE) && !omVar.j().isEmpty()) {
            li liVar = this.a.B;
            v91 v91Var = p40.Y[26];
            liVar.getClass();
            v91Var.getClass();
            if (((iv1) liVar.a) != iv1.i) {
                N(sb, true, "override");
                if (u()) {
                    sb.append("/*");
                    sb.append(omVar.j().size());
                    sb.append("*/ ");
                }
            }
        }
    }

    public final void T(StringBuilder sb, rz rzVar) {
        rz rzVar2 = (rz) rzVar.k;
        dr drVar = (dr) rzVar.i;
        if (rzVar2 != null) {
            T(sb, rzVar2);
            sb.append('.');
            gp1 name = drVar.getName();
            name.getClass();
            sb.append(O(name, false));
        } else {
            k63 s = drVar.s();
            s.getClass();
            sb.append(Y(s));
        }
        sb.append(X((List) rzVar.j));
    }

    public final void U(om omVar, StringBuilder sb) {
        pd1 z;
        li liVar = this.a.F;
        v91 v91Var = p40.Y[30];
        liVar.getClass();
        v91Var.getClass();
        if (((Boolean) liVar.a).booleanValue() && (z = omVar.z()) != null) {
            sb.append(" on ");
            ed1 type = z.getType();
            type.getClass();
            sb.append(W(type));
        }
    }

    public final String W(ed1 ed1Var) {
        ed1Var.getClass();
        StringBuilder sb = new StringBuilder();
        li liVar = this.a.y;
        v91 v91Var = p40.Y[23];
        liVar.getClass();
        v91Var.getClass();
        Q(sb, (ed1) ((Function1) liVar.a).invoke(ed1Var));
        return sb.toString();
    }

    public final String X(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(o("<"));
        us.n0(list, sb, ", ", null, null, new l40(this, 0), 60);
        sb.append(o(">"));
        return sb.toString();
    }

    public final String Y(k63 k63Var) {
        k63Var.getClass();
        cr c2 = k63Var.c();
        if ((c2 instanceof h73) || (c2 instanceof rn1) || (c2 instanceof u50)) {
            c2.getClass();
            return he0.f(c2) ? c2.s().toString() : p().b(c2, this);
        }
        if (c2 == null) {
            return k63Var instanceof w11 ? ((w11) k63Var).f(k6.w) : k63Var.toString();
        }
        wc3.b("Unexpected classifier: ", c2.getClass());
        return null;
    }

    public final void Z(h73 h73Var, StringBuilder sb, boolean z) {
        if (z) {
            sb.append(o("<"));
        }
        if (u()) {
            sb.append("/*");
            sb.append(h73Var.getIndex());
            sb.append("*/ ");
        }
        N(sb, h73Var.E(), "reified");
        String str = h73Var.R().h;
        boolean z2 = true;
        N(sb, str.length() > 0, str);
        y(sb, h73Var, null);
        P(h73Var, sb, z);
        int size = h73Var.getUpperBounds().size();
        if ((size > 1 && !z) || size == 1) {
            ed1 ed1Var = (ed1) h73Var.getUpperBounds().iterator().next();
            if (ed1Var == null) {
                vc1.a(141);
                throw null;
            }
            if (!vc1.x(ed1Var) || !ed1Var.k0()) {
                sb.append(" : ");
                sb.append(W(ed1Var));
            }
        } else if (z) {
            for (ed1 ed1Var2 : h73Var.getUpperBounds()) {
                if (ed1Var2 == null) {
                    vc1.a(141);
                    throw null;
                }
                if (!vc1.x(ed1Var2) || !ed1Var2.k0()) {
                    if (z2) {
                        sb.append(" : ");
                    } else {
                        sb.append(" & ");
                    }
                    sb.append(W(ed1Var2));
                    z2 = false;
                }
            }
        }
        if (z) {
            sb.append(o(">"));
        }
    }

    @Override // defpackage.o40
    public final void a() {
        this.a.a();
    }

    public final void a0(StringBuilder sb, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Z((h73) it.next(), sb, false);
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
    }

    @Override // defpackage.o40
    public final void b() {
        this.a.b();
    }

    public final void b0(StringBuilder sb, List list, boolean z) {
        li liVar = this.a.w;
        v91 v91Var = p40.Y[21];
        liVar.getClass();
        v91Var.getClass();
        if (((Boolean) liVar.a).booleanValue() || list.isEmpty()) {
            return;
        }
        sb.append(o("<"));
        a0(sb, list);
        sb.append(o(">"));
        if (z) {
            sb.append(" ");
        }
    }

    @Override // defpackage.o40
    public final void c() {
        this.a.c();
    }

    public final void c0(fb3 fb3Var, StringBuilder sb, boolean z) {
        if (z || !(fb3Var instanceof eb3)) {
            sb.append(I(fb3Var.w() ? "var" : "val"));
            sb.append(" ");
        }
    }

    @Override // defpackage.o40
    public final void d(ow1 ow1Var) {
        this.a.d(ow1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0(defpackage.eb3 r9, boolean r10, java.lang.StringBuilder r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m40.d0(eb3, boolean, java.lang.StringBuilder, boolean):void");
    }

    @Override // defpackage.o40
    public final void e(Set set) {
        set.getClass();
        this.a.e(set);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0027, code lost:
    
        if (r10 == false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e0(java.lang.StringBuilder r8, java.util.List r9, boolean r10) {
        /*
            r7 = this;
            p40 r0 = r7.a
            li r0 = r0.E
            v91[] r1 = defpackage.p40.Y
            r2 = 29
            r1 = r1[r2]
            r0.getClass()
            r1.getClass()
            java.lang.Object r0 = r0.a
            ow1 r0 = (defpackage.ow1) r0
            int r0 = r0.ordinal()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L29
            if (r0 == r2) goto L27
            r10 = 2
            if (r0 != r10) goto L23
        L21:
            r10 = r1
            goto L2a
        L23:
            defpackage.ka1.a()
            return
        L27:
            if (r10 != 0) goto L21
        L29:
            r10 = r2
        L2a:
            int r0 = r9.size()
            k40 r3 = r7.t()
            r3.getClass()
            r8.getClass()
            java.lang.String r3 = "("
            r8.append(r3)
            java.util.Iterator r9 = r9.iterator()
            r3 = r1
        L42:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L6f
            int r4 = r3 + 1
            java.lang.Object r5 = r9.next()
            eb3 r5 = (defpackage.eb3) r5
            k40 r6 = r7.t()
            r6.getClass()
            r5.getClass()
            r7.d0(r5, r10, r8, r1)
            k40 r5 = r7.t()
            r5.getClass()
            int r5 = r0 + (-1)
            if (r3 == r5) goto L6d
            java.lang.String r3 = ", "
            r8.append(r3)
        L6d:
            r3 = r4
            goto L42
        L6f:
            k40 r7 = r7.t()
            r7.getClass()
            java.lang.String r7 = ")"
            r8.append(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m40.e0(java.lang.StringBuilder, java.util.List, boolean):void");
    }

    @Override // defpackage.o40
    public final void f(er erVar) {
        this.a.f(erVar);
    }

    public final boolean f0(u40 u40Var, StringBuilder sb) {
        if (!q().contains(n40.VISIBILITY)) {
            return false;
        }
        p40 p40Var = this.a;
        li liVar = p40Var.n;
        v91[] v91VarArr = p40.Y;
        v91 v91Var = v91VarArr[12];
        liVar.getClass();
        v91Var.getClass();
        if (((Boolean) liVar.a).booleanValue()) {
            u40Var = v40.f(u40Var.a.l());
        }
        li liVar2 = p40Var.o;
        v91 v91Var2 = v91VarArr[13];
        liVar2.getClass();
        v91Var2.getClass();
        if (!((Boolean) liVar2.a).booleanValue() && a21.h(u40Var, v40.j)) {
            return false;
        }
        sb.append(I(u40Var.a.d()));
        sb.append(" ");
        return true;
    }

    @Override // defpackage.o40
    public final void g() {
        this.a.g();
    }

    public final void g0(StringBuilder sb, List list) {
        li liVar = this.a.w;
        v91 v91Var = p40.Y[21];
        liVar.getClass();
        v91Var.getClass();
        if (((Boolean) liVar.a).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h73 h73Var = (h73) it.next();
            List upperBounds = h73Var.getUpperBounds();
            upperBounds.getClass();
            for (ed1 ed1Var : us.e0(1, upperBounds)) {
                StringBuilder sb2 = new StringBuilder();
                gp1 name = h73Var.getName();
                name.getClass();
                sb2.append(O(name, false));
                sb2.append(" : ");
                ed1Var.getClass();
                sb2.append(W(ed1Var));
                arrayList.add(sb2.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb.append(" ");
        sb.append(I("where"));
        sb.append(" ");
        us.n0(arrayList, sb, ", ", null, null, null, 124);
    }

    @Override // defpackage.o40
    public final void h() {
        this.a.h();
    }

    @Override // defpackage.o40
    public final Set i() {
        return this.a.i();
    }

    @Override // defpackage.o40
    public final void j(LinkedHashSet linkedHashSet) {
        this.a.j(linkedHashSet);
    }

    @Override // defpackage.o40
    public final void k() {
        this.a.k();
    }

    @Override // defpackage.o40
    public final void l() {
        this.a.l();
    }

    @Override // defpackage.o40
    public final void m() {
        this.a.m();
    }

    public final String o(String str) {
        return s().a(str);
    }

    public final er p() {
        li liVar = this.a.b;
        p40.Y[0].getClass();
        return (er) liVar.a;
    }

    public final Set q() {
        li liVar = this.a.e;
        v91 v91Var = p40.Y[3];
        liVar.getClass();
        v91Var.getClass();
        return (Set) liVar.a;
    }

    public final boolean r() {
        li liVar = this.a.f;
        v91 v91Var = p40.Y[4];
        liVar.getClass();
        v91Var.getClass();
        return ((Boolean) liVar.a).booleanValue();
    }

    public final rh2 s() {
        li liVar = this.a.D;
        v91 v91Var = p40.Y[28];
        liVar.getClass();
        v91Var.getClass();
        return (rh2) liVar.a;
    }

    public final k40 t() {
        li liVar = this.a.C;
        v91 v91Var = p40.Y[27];
        liVar.getClass();
        v91Var.getClass();
        return (k40) liVar.a;
    }

    public final boolean u() {
        li liVar = this.a.j;
        v91 v91Var = p40.Y[8];
        liVar.getClass();
        v91Var.getClass();
        return ((Boolean) liVar.a).booleanValue();
    }

    public final String w(k00 k00Var) {
        k00 i;
        String str;
        k00Var.getClass();
        StringBuilder sb = new StringBuilder();
        k00Var.q(new tw2(23, this), sb);
        p40 p40Var = this.a;
        li liVar = p40Var.c;
        v91[] v91VarArr = p40.Y;
        v91VarArr[1].getClass();
        if (((Boolean) liVar.a).booleanValue() && !(k00Var instanceof zv1) && !(k00Var instanceof re1) && (i = k00Var.i()) != null && !(i instanceof vn1)) {
            sb.append(" ");
            int ordinal = s().ordinal();
            if (ordinal == 0) {
                str = "defined in";
            } else {
                if (ordinal != 1) {
                    ka1.a();
                    return null;
                }
                str = "<i>defined in</i>";
            }
            sb.append(str);
            sb.append(" ");
            yo0 g = r40.g(i);
            g.getClass();
            sb.append(g.c() ? "root package" : o(aq1.h0(yo0.e(g))));
            li liVar2 = p40Var.d;
            v91VarArr[2].getClass();
            if (((Boolean) liVar2.a).booleanValue() && (i instanceof zv1) && (k00Var instanceof m00)) {
                ((m00) k00Var).d().getClass();
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [zc0] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    public final String x(l6 l6Var, r6 r6Var) {
        bq o0;
        List f0;
        l6Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append('@');
        if (r6Var != null) {
            sb.append(r6Var.h + ':');
        }
        ed1 type = l6Var.getType();
        sb.append(W(type));
        p40 p40Var = this.a;
        if (p40Var.n().h) {
            Map f = l6Var.f();
            li liVar = p40Var.I;
            v91 v91Var = p40.Y[33];
            liVar.getClass();
            v91Var.getClass();
            ?? r4 = 0;
            r4 = 0;
            r4 = 0;
            rn1 d2 = ((Boolean) liVar.a).booleanValue() ? t40.d(l6Var) : null;
            if (d2 != null && (o0 = d2.o0()) != null && (f0 = o0.f0()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : f0) {
                    if (((eb3) obj).J0()) {
                        arrayList.add(obj);
                    }
                }
                r4 = new ArrayList(ws.T(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    r4.add(((eb3) it.next()).getName());
                }
            }
            if (r4 == 0) {
                r4 = zc0.h;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : r4) {
                if (!f.containsKey((gp1) obj2)) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(ws.T(arrayList2));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((gp1) it2.next()).b() + " = ...");
            }
            Set<Map.Entry> entrySet = f.entrySet();
            ArrayList arrayList4 = new ArrayList(ws.T(entrySet));
            for (Map.Entry entry : entrySet) {
                gp1 gp1Var = (gp1) entry.getKey();
                bv bvVar = (bv) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(gp1Var.b());
                sb2.append(" = ");
                sb2.append(!r4.contains(gp1Var) ? B(bvVar) : "...");
                arrayList4.add(sb2.toString());
            }
            List B0 = us.B0(us.u0(arrayList3, arrayList4));
            if (p40Var.n().i || !B0.isEmpty()) {
                us.n0(B0, sb, ", ", "(", ")", null, WorkletsWebSocket.RSV_BITS);
            }
        }
        if (u() && (pa3.S(type) || (type.h0().c() instanceof ws1))) {
            sb.append(" /* annotation class not found */");
        }
        return sb.toString();
    }

    public final void y(StringBuilder sb, d6 d6Var, r6 r6Var) {
        Set set;
        if (q().contains(n40.ANNOTATIONS)) {
            boolean z = d6Var instanceof ed1;
            p40 p40Var = this.a;
            if (z) {
                set = p40Var.i();
            } else {
                li liVar = p40Var.K;
                v91 v91Var = p40.Y[35];
                liVar.getClass();
                v91Var.getClass();
                set = (Set) liVar.a;
            }
            li liVar2 = p40Var.M;
            v91 v91Var2 = p40.Y[37];
            liVar2.getClass();
            v91Var2.getClass();
            Function1 function1 = (Function1) liVar2.a;
            for (l6 l6Var : d6Var.getAnnotations()) {
                if (!us.d0(set, l6Var.e()) && !a21.h(l6Var.e(), zw2.r) && (function1 == null || ((Boolean) function1.invoke(l6Var)).booleanValue())) {
                    sb.append(x(l6Var, r6Var));
                    li liVar3 = p40Var.J;
                    v91 v91Var3 = p40.Y[34];
                    liVar3.getClass();
                    v91Var3.getClass();
                    if (((Boolean) liVar3.a).booleanValue()) {
                        sb.append('\n');
                    } else {
                        sb.append(" ");
                    }
                }
            }
        }
    }
}
