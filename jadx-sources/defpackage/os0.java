package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class os0 extends n00 implements ms0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public Collection E;
    public volatile d1 F;
    public final ms0 G;
    public final int H;
    public ms0 I;
    public Map J;
    public List l;
    public List m;
    public ed1 n;
    public List o;
    public pd1 p;
    public pd1 q;
    public pn1 r;
    public u40 s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var) {
        super(k00Var, w6Var, gp1Var, xt2Var);
        if (k00Var == null) {
            k0(0);
            throw null;
        }
        if (w6Var == null) {
            k0(1);
            throw null;
        }
        if (gp1Var == null) {
            k0(2);
            throw null;
        }
        if (i == 0) {
            k0(3);
            throw null;
        }
        if (xt2Var == null) {
            k0(4);
            throw null;
        }
        this.s = v40.i;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = false;
        this.B = false;
        this.C = true;
        this.D = false;
        this.E = null;
        this.F = null;
        this.I = null;
        this.J = null;
        this.G = ms0Var == null ? this : ms0Var;
        this.H = i;
    }

    public static ArrayList M0(ms0 ms0Var, List list, r73 r73Var, boolean z, boolean z2, boolean[] zArr) {
        if (list == null) {
            k0(30);
            throw null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            eb3 eb3Var = (eb3) it.next();
            ed1 type = eb3Var.getType();
            ib3 ib3Var = ib3.k;
            ed1 h = r73Var.h(type, ib3Var);
            ed1 ed1Var = eb3Var.q;
            ed1 h2 = ed1Var == null ? null : r73Var.h(ed1Var, ib3Var);
            if (h == null) {
                return null;
            }
            if ((h != eb3Var.getType() || ed1Var != h2) && zArr != null) {
                zArr[0] = true;
            }
            y0 y0Var = eb3Var instanceof db3 ? new y0(13, (List) ((db3) eb3Var).s.getValue()) : null;
            eb3 eb3Var2 = z ? null : eb3Var;
            int i = eb3Var.m;
            w6 annotations = eb3Var.getAnnotations();
            gp1 name = eb3Var.getName();
            boolean J0 = eb3Var.J0();
            boolean z3 = eb3Var.o;
            boolean z4 = eb3Var.p;
            xt2 d = z2 ? eb3Var.d() : xt2.f;
            annotations.getClass();
            name.getClass();
            d.getClass();
            arrayList.add(y0Var == null ? new eb3(ms0Var, eb3Var2, i, annotations, name, h, J0, z3, z4, h2, d) : new db3(ms0Var, eb3Var2, i, annotations, name, h, J0, z3, z4, h2, d, y0Var));
        }
        return arrayList;
    }

    public static /* synthetic */ void k0(int i) {
        String str;
        int i2;
        switch (i) {
            case 9:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i) {
            case 9:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                i2 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i2 = 3;
                break;
        }
        Object[] objArr = new Object[i2];
        switch (i) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case BinaryTag.DOUBLE /* 5 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "typeParameters";
                break;
            case BinaryTag.MAP /* 7 */:
            case 28:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case 23:
                objArr[1] = "newCopyBuilder";
                break;
            case 26:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i) {
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case 28:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i) {
            case 9:
            case 13:
            case 14:
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case 23:
            case 26:
            case 27:
                throw new IllegalStateException(format);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    @Override // defpackage.om
    public final int B() {
        int i = this.H;
        if (i != 0) {
            return i;
        }
        k0(21);
        throw null;
    }

    public boolean F() {
        return this.D;
    }

    public final ms0 I0(k00 k00Var, pn1 pn1Var, u40 u40Var) {
        ms0 build = Z().n(k00Var).g(pn1Var).a(u40Var).q(2).d().build();
        if (build != null) {
            return build;
        }
        k0(26);
        throw null;
    }

    @Override // defpackage.om
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public gs2 G(k00 k00Var, pn1 pn1Var, u40 u40Var) {
        return (gs2) I0(k00Var, pn1Var, u40Var);
    }

    @Override // defpackage.mm
    public final List K() {
        List list = this.o;
        if (list != null) {
            return list;
        }
        k0(13);
        throw null;
    }

    public abstract os0 K0(int i, w6 w6Var, k00 k00Var, ms0 ms0Var, gp1 gp1Var, xt2 xt2Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    public os0 L0(ns0 ns0Var) {
        w6 annotations;
        ArrayList arrayList;
        pd1 pd1Var;
        ?? r8;
        ArrayList arrayList2;
        pd1 pd1Var2;
        ed1 h;
        ib3 ib3Var = ib3.k;
        boolean[] zArr = new boolean[1];
        boolean z = false;
        if (ns0Var.z != null) {
            annotations = getAnnotations();
            w6 w6Var = ns0Var.z;
            annotations.getClass();
            w6Var.getClass();
            if (annotations.isEmpty()) {
                annotations = w6Var;
            } else if (!w6Var.isEmpty()) {
                annotations = new y6(new w6[]{annotations, w6Var});
            }
        } else {
            annotations = getAnnotations();
        }
        w6 w6Var2 = annotations;
        k00 k00Var = ns0Var.i;
        ms0 ms0Var = ns0Var.l;
        int i = ns0Var.m;
        gp1 gp1Var = ns0Var.s;
        xt2 d = ns0Var.v ? ((n00) (ms0Var != null ? ms0Var : a())).d() : xt2.f;
        if (d == null) {
            k0(27);
            throw null;
        }
        os0 K0 = K0(i, w6Var2, k00Var, ms0Var, gp1Var, d);
        List list = ns0Var.y;
        if (list == null) {
            list = getTypeParameters();
        }
        zArr[0] = zArr[0] | (!list.isEmpty());
        ArrayList arrayList3 = new ArrayList(list.size());
        r73 G = fr0.G(list, ns0Var.h, K0, arrayList3, zArr);
        if (G != null) {
            ArrayList arrayList4 = new ArrayList();
            if (!ns0Var.o.isEmpty()) {
                int i2 = 0;
                for (pd1 pd1Var3 : ns0Var.o) {
                    ed1 h2 = G.h(pd1Var3.getType(), ib3Var);
                    if (h2 == null) {
                        break;
                    }
                    boolean z2 = z;
                    int i3 = i2 + 1;
                    arrayList4.add(n20.m(K0, h2, ((jw) pd1Var3.I0()).G0(), pd1Var3.getAnnotations(), i2));
                    zArr[z2 ? 1 : 0] = zArr[z2 ? 1 : 0] | (h2 != pd1Var3.getType() ? true : z2 ? 1 : 0);
                    z = z2 ? 1 : 0;
                    i2 = i3;
                }
            }
            boolean z3 = z;
            pd1 pd1Var4 = ns0Var.p;
            if (pd1Var4 != null) {
                ed1 h3 = G.h(pd1Var4.getType(), ib3Var);
                if (h3 != null) {
                    ns0Var.p.I0();
                    pd1 pd1Var5 = new pd1(K0, new ng0(K0, h3), ns0Var.p.getAnnotations());
                    zArr[z3 ? 1 : 0] = (h3 != ns0Var.p.getType() ? true : z3 ? 1 : 0) | zArr[z3 ? 1 : 0];
                    arrayList = arrayList3;
                    pd1Var = pd1Var5;
                }
            } else {
                arrayList = arrayList3;
                pd1Var = null;
            }
            pd1 pd1Var6 = ns0Var.q;
            if (pd1Var6 != null) {
                pd1 c = pd1Var6.c(G);
                if (c != null) {
                    zArr[z3 ? 1 : 0] = zArr[z3 ? 1 : 0] | (c != ns0Var.q ? true : z3 ? 1 : 0);
                    r8 = z3 ? 1 : 0;
                    arrayList2 = arrayList4;
                    pd1Var2 = c;
                }
            } else {
                r8 = z3 ? 1 : 0;
                arrayList2 = arrayList4;
                pd1Var2 = null;
            }
            ArrayList M0 = M0(K0, ns0Var.n, G, ns0Var.w, ns0Var.v, zArr);
            if (M0 != null && (h = G.h(ns0Var.r, ib3.l)) != null) {
                boolean z4 = zArr[r8] | (h != ns0Var.r ? true : r8);
                zArr[r8] = z4;
                if (!z4 && ns0Var.D) {
                    return this;
                }
                K0.N0(pd1Var, pd1Var2, arrayList2, arrayList, M0, h, ns0Var.j, ns0Var.k);
                K0.t = this.t;
                K0.u = this.u;
                K0.v = this.v;
                K0.w = this.w;
                K0.x = this.x;
                K0.B = this.B;
                K0.y = this.y;
                K0.Q0(this.C);
                K0.z = ns0Var.x;
                K0.A = ns0Var.A;
                Boolean bool = ns0Var.C;
                K0.R0(bool != null ? bool.booleanValue() : this.D);
                if (!ns0Var.B.isEmpty() || this.J != null) {
                    LinkedHashMap linkedHashMap = ns0Var.B;
                    Map map = this.J;
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            if (!linkedHashMap.containsKey(entry.getKey())) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    if (linkedHashMap.size() == 1) {
                        K0.J = Collections.singletonMap(linkedHashMap.keySet().iterator().next(), linkedHashMap.values().iterator().next());
                    } else {
                        K0.J = linkedHashMap;
                    }
                }
                if (ns0Var.u || this.I != null) {
                    ms0 ms0Var2 = this.I;
                    if (ms0Var2 == null) {
                        ms0Var2 = this;
                    }
                    K0.I = ms0Var2.c(G);
                }
                if (ns0Var.t && !a().j().isEmpty()) {
                    if (ns0Var.h.e()) {
                        d1 d1Var = this.F;
                        if (d1Var != null) {
                            K0.F = d1Var;
                            return K0;
                        }
                        K0.V(j());
                        return K0;
                    }
                    K0.F = new d1(this, 5, G);
                }
                return K0;
            }
        }
        return null;
    }

    public void N0(pd1 pd1Var, pd1 pd1Var2, List list, List list2, List list3, ed1 ed1Var, pn1 pn1Var, u40 u40Var) {
        if (list == null) {
            k0(5);
            throw null;
        }
        if (list2 == null) {
            k0(6);
            throw null;
        }
        if (list3 == null) {
            k0(7);
            throw null;
        }
        if (u40Var == null) {
            k0(8);
            throw null;
        }
        this.l = us.G0(list2);
        this.m = us.G0(list3);
        this.n = ed1Var;
        this.r = pn1Var;
        this.s = u40Var;
        this.p = pd1Var;
        this.q = pd1Var2;
        this.o = list;
        for (int i = 0; i < list2.size(); i++) {
            h73 h73Var = (h73) list2.get(i);
            if (h73Var.getIndex() != i) {
                StringBuilder sb = new StringBuilder();
                sb.append(h73Var);
                int index = h73Var.getIndex();
                sb.append(" index is ");
                sb.append(index);
                sb.append(" but position is ");
                sb.append(i);
                throw new IllegalStateException(sb.toString());
            }
        }
        for (int i2 = 0; i2 < list3.size(); i2++) {
            eb3 eb3Var = (eb3) list3.get(i2);
            if (eb3Var.m != i2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(eb3Var);
                int i3 = eb3Var.m;
                sb2.append("index is ");
                sb2.append(i3);
                sb2.append(" but position is ");
                sb2.append(i2);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }

    @Override // defpackage.il1
    public final boolean O() {
        return this.y;
    }

    public final ns0 O0(r73 r73Var) {
        if (r73Var != null) {
            return new ns0(this, r73Var.a, i(), t(), getVisibility(), B(), f0(), K(), this.p, getReturnType());
        }
        k0(24);
        throw null;
    }

    public final void P0(j50 j50Var, Object obj) {
        if (this.J == null) {
            this.J = new LinkedHashMap();
        }
        this.J.put(j50Var, obj);
    }

    public void Q0(boolean z) {
        this.C = z;
    }

    public void R0(boolean z) {
        this.D = z;
    }

    public final void S0(ks2 ks2Var) {
        if (ks2Var != null) {
            this.n = ks2Var;
        } else {
            k0(11);
            throw null;
        }
    }

    @Override // defpackage.ms0
    public final boolean T() {
        return this.z;
    }

    public void V(Collection collection) {
        if (collection == null) {
            k0(17);
            throw null;
        }
        this.E = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((ms0) it.next()).Y()) {
                this.A = true;
                return;
            }
        }
    }

    @Override // defpackage.ms0
    public boolean W() {
        return this.x;
    }

    @Override // defpackage.ms0
    public final boolean Y() {
        return this.A;
    }

    public ls0 Z() {
        return O0(r73.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [ms0] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public ms0 a() {
        ms0 ms0Var = this.G;
        ?? r1 = this;
        if (ms0Var != this) {
            r1 = ms0Var.a();
        }
        if (r1 != 0) {
            return r1;
        }
        k0(20);
        throw null;
    }

    @Override // defpackage.il1
    public final boolean b0() {
        return false;
    }

    @Override // defpackage.ly2
    public ms0 c(r73 r73Var) {
        if (r73Var == null) {
            k0(22);
            throw null;
        }
        if (r73Var.a.e()) {
            return this;
        }
        ns0 O0 = O0(r73Var);
        O0.l = a();
        O0.v = true;
        O0.D = true;
        return O0.E.L0(O0);
    }

    @Override // defpackage.mm
    public final List f0() {
        List list = this.m;
        if (list != null) {
            return list;
        }
        k0(19);
        throw null;
    }

    public ed1 getReturnType() {
        return this.n;
    }

    @Override // defpackage.mm
    public final List getTypeParameters() {
        List list = this.l;
        if (list != null) {
            return list;
        }
        ya.l("typeParameters == null for ", this);
        return null;
    }

    @Override // defpackage.o00, defpackage.il1
    public final u40 getVisibility() {
        u40 u40Var = this.s;
        if (u40Var != null) {
            return u40Var;
        }
        k0(16);
        throw null;
    }

    @Override // defpackage.il1
    public boolean isExternal() {
        return this.v;
    }

    @Override // defpackage.ms0
    public final boolean isInfix() {
        if (this.u) {
            return true;
        }
        Iterator it = a().j().iterator();
        while (it.hasNext()) {
            if (((ms0) it.next()).isInfix()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ms0
    public boolean isInline() {
        return this.w;
    }

    @Override // defpackage.ms0
    public final boolean isOperator() {
        if (this.t) {
            return true;
        }
        Iterator it = a().j().iterator();
        while (it.hasNext()) {
            if (((ms0) it.next()).isOperator()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ms0
    public boolean isSuspend() {
        return this.B;
    }

    public Collection j() {
        d1 d1Var = this.F;
        if (d1Var != null) {
            this.E = (Collection) d1Var.invoke();
            this.F = null;
        }
        Collection collection = this.E;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        k0(14);
        throw null;
    }

    @Override // defpackage.ms0
    public final ms0 o() {
        return this.I;
    }

    @Override // defpackage.mm
    public Object p(j50 j50Var) {
        Map map = this.J;
        if (map == null) {
            return null;
        }
        return map.get(j50Var);
    }

    public Object q(tw2 tw2Var, Object obj) {
        return tw2Var.L(this, obj);
    }

    @Override // defpackage.mm
    public final pd1 r() {
        return this.q;
    }

    @Override // defpackage.il1
    public final pn1 t() {
        pn1 pn1Var = this.r;
        if (pn1Var != null) {
            return pn1Var;
        }
        k0(15);
        throw null;
    }

    @Override // defpackage.mm
    public final pd1 z() {
        return this.p;
    }
}
