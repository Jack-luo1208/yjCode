package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class t02 extends gb3 implements r02 {
    public pd1 A;
    public pd1 B;
    public ArrayList C;
    public u02 D;
    public x02 E;
    public qh0 F;
    public qh0 G;
    public final boolean m;
    public ph1 n;
    public jr0 o;
    public final pn1 p;
    public u40 q;
    public Collection r;
    public final r02 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t02(k00 k00Var, r02 r02Var, w6 w6Var, pn1 pn1Var, u40 u40Var, boolean z, gp1 gp1Var, int i, xt2 xt2Var, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        super(k00Var, w6Var, gp1Var, null, xt2Var);
        if (k00Var == null) {
            k0(0);
            throw null;
        }
        if (w6Var == null) {
            k0(1);
            throw null;
        }
        if (pn1Var == null) {
            k0(2);
            throw null;
        }
        if (u40Var == null) {
            k0(3);
            throw null;
        }
        if (gp1Var == null) {
            k0(4);
            throw null;
        }
        if (i == 0) {
            k0(5);
            throw null;
        }
        if (xt2Var == null) {
            k0(6);
            throw null;
        }
        this.m = z;
        this.r = null;
        this.z = Collections.EMPTY_LIST;
        this.p = pn1Var;
        this.q = u40Var;
        this.s = r02Var == null ? this : r02Var;
        this.t = i;
        this.u = z2;
        this.v = z3;
        this.w = z4;
        this.x = z5;
        this.y = z6;
    }

    public static t02 J0(k00 k00Var, pn1 pn1Var, u40 u40Var, boolean z, gp1 gp1Var, int i, xt2 xt2Var) {
        v6 v6Var = js1.j;
        if (k00Var == null) {
            k0(7);
            throw null;
        }
        if (u40Var == null) {
            k0(10);
            throw null;
        }
        if (gp1Var == null) {
            k0(11);
            throw null;
        }
        if (i == 0) {
            k0(12);
            throw null;
        }
        if (xt2Var != null) {
            return new t02(k00Var, null, v6Var, pn1Var, u40Var, z, gp1Var, i, xt2Var, false, false, false, false, false);
        }
        k0(13);
        throw null;
    }

    public static ms0 L0(r73 r73Var, l02 l02Var) {
        if (l02Var == null) {
            k0(31);
            throw null;
        }
        ms0 ms0Var = l02Var.s;
        if (ms0Var != null) {
            return ms0Var.c(r73Var);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void k0(int r11) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t02.k0(int):void");
    }

    @Override // defpackage.r02
    public final qh0 A() {
        return this.G;
    }

    @Override // defpackage.om
    public final int B() {
        int i = this.t;
        if (i != 0) {
            return i;
        }
        k0(39);
        throw null;
    }

    @Override // defpackage.r02
    public final qh0 I() {
        return this.F;
    }

    @Override // defpackage.om
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public final t02 G(k00 k00Var, pn1 pn1Var, u40 u40Var) {
        s02 s02Var = new s02(this);
        if (k00Var == null) {
            s02.a(0);
            throw null;
        }
        s02Var.a = k00Var;
        s02Var.d = null;
        s02Var.b = pn1Var;
        if (u40Var == null) {
            s02.a(8);
            throw null;
        }
        s02Var.c = u40Var;
        s02Var.e = 2;
        s02Var.g = false;
        t02 b = s02Var.b();
        if (b != null) {
            return b;
        }
        k0(42);
        throw null;
    }

    @Override // defpackage.mm
    public final List K() {
        List list = this.z;
        if (list != null) {
            return list;
        }
        k0(22);
        throw null;
    }

    public t02 K0(k00 k00Var, pn1 pn1Var, u40 u40Var, r02 r02Var, int i, gp1 gp1Var) {
        if (k00Var == null) {
            k0(32);
            throw null;
        }
        if (pn1Var == null) {
            k0(33);
            throw null;
        }
        if (u40Var == null) {
            k0(34);
            throw null;
        }
        if (i == 0) {
            k0(35);
            throw null;
        }
        if (gp1Var == null) {
            k0(36);
            throw null;
        }
        return new t02(k00Var, r02Var, getAnnotations(), pn1Var, u40Var, this.m, gp1Var, i, xt2.f, this.u, v(), this.w, isExternal(), this.y);
    }

    @Override // defpackage.fb3
    public final boolean M() {
        return this.u;
    }

    public final void M0(u02 u02Var, x02 x02Var, qh0 qh0Var, qh0 qh0Var2) {
        this.D = u02Var;
        this.E = x02Var;
        this.F = qh0Var;
        this.G = qh0Var2;
    }

    public final void N0(ph1 ph1Var, jr0 jr0Var) {
        if (jr0Var == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "compileTimeInitializerFactory", "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl", "setCompileTimeInitializer"));
        }
        this.o = jr0Var;
        if (ph1Var == null) {
            ph1Var = (ph1) jr0Var.invoke();
        }
        this.n = ph1Var;
    }

    @Override // defpackage.il1
    public final boolean O() {
        return this.w;
    }

    public void O0(ed1 ed1Var) {
    }

    public final void P0(ed1 ed1Var, List list, pd1 pd1Var, pd1 pd1Var2, List list2) {
        if (ed1Var == null) {
            k0(17);
            throw null;
        }
        if (list == null) {
            k0(18);
            throw null;
        }
        if (list2 == null) {
            k0(19);
            throw null;
        }
        this.l = ed1Var;
        this.C = new ArrayList(list);
        this.B = pd1Var2;
        this.A = pd1Var;
        this.z = list2;
    }

    @Override // defpackage.r02
    public final boolean S() {
        return this.y;
    }

    @Override // defpackage.om
    public final void V(Collection collection) {
        if (collection != null) {
            this.r = collection;
        } else {
            k0(40);
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [r02] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // defpackage.n00, defpackage.l00, defpackage.k00
    public final r02 a() {
        r02 r02Var = this.s;
        ?? r1 = this;
        if (r02Var != this) {
            r1 = r02Var.a();
        }
        if (r1 != 0) {
            return r1;
        }
        k0(38);
        throw null;
    }

    @Override // defpackage.fb3
    public final bv a0() {
        ph1 ph1Var = this.n;
        if (ph1Var != null) {
            return (bv) ph1Var.invoke();
        }
        return null;
    }

    @Override // defpackage.r02
    public final u02 b() {
        return this.D;
    }

    @Override // defpackage.il1
    public final boolean b0() {
        return false;
    }

    @Override // defpackage.ly2
    public final r02 c(r73 r73Var) {
        if (r73Var == null) {
            k0(27);
            throw null;
        }
        p73 p73Var = r73Var.a;
        if (p73Var.e()) {
            return this;
        }
        s02 s02Var = new s02(this);
        s02Var.f = p73Var;
        s02Var.d = a();
        return s02Var.b();
    }

    @Override // defpackage.r02
    public final x02 e() {
        return this.E;
    }

    @Override // defpackage.gb3, defpackage.mm
    public final ed1 getReturnType() {
        ed1 type = getType();
        if (type != null) {
            return type;
        }
        k0(23);
        throw null;
    }

    @Override // defpackage.gb3, defpackage.mm
    public final List getTypeParameters() {
        ArrayList arrayList = this.C;
        if (arrayList != null) {
            return arrayList;
        }
        ya.l("typeParameters == null for ", this);
        return null;
    }

    @Override // defpackage.o00, defpackage.il1
    public final u40 getVisibility() {
        u40 u40Var = this.q;
        if (u40Var != null) {
            return u40Var;
        }
        k0(25);
        throw null;
    }

    public boolean isExternal() {
        return this.x;
    }

    @Override // defpackage.mm
    public final Collection j() {
        Collection collection = this.r;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        k0(41);
        throw null;
    }

    @Override // defpackage.r02
    public final ArrayList l() {
        ArrayList arrayList = new ArrayList(2);
        u02 u02Var = this.D;
        if (u02Var != null) {
            arrayList.add(u02Var);
        }
        x02 x02Var = this.E;
        if (x02Var != null) {
            arrayList.add(x02Var);
        }
        return arrayList;
    }

    @Override // defpackage.mm
    public Object p(j50 j50Var) {
        return null;
    }

    @Override // defpackage.k00
    public final Object q(tw2 tw2Var, Object obj) {
        return tw2Var.O(this, obj);
    }

    @Override // defpackage.gb3, defpackage.mm
    public final pd1 r() {
        return this.A;
    }

    @Override // defpackage.il1
    public final pn1 t() {
        pn1 pn1Var = this.p;
        if (pn1Var != null) {
            return pn1Var;
        }
        k0(24);
        throw null;
    }

    @Override // defpackage.fb3
    public boolean v() {
        return this.v;
    }

    @Override // defpackage.fb3
    public final boolean w() {
        return this.m;
    }

    @Override // defpackage.gb3, defpackage.mm
    public final pd1 z() {
        return this.B;
    }
}
