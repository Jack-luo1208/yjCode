package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s02 {
    public k00 a;
    public pn1 b;
    public u40 c;
    public int e;
    public final pd1 h;
    public final gp1 i;
    public final ed1 j;
    public final /* synthetic */ t02 k;
    public r02 d = null;
    public p73 f = p73.a;
    public boolean g = true;

    public s02(t02 t02Var) {
        this.k = t02Var;
        this.a = t02Var.i();
        this.b = t02Var.t();
        this.c = t02Var.getVisibility();
        this.e = t02Var.B();
        this.h = t02Var.A;
        this.i = t02Var.getName();
        this.j = t02Var.getType();
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 1 || i == 2 || i == 3 || i == 5 || i == 7 || i == 9 || i == 11 || i == 19 || i == 13 || i == 14 || i == 16 || i == 17) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.MAP /* 7 */:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i == 1) {
            objArr[1] = "setOwner";
        } else if (i == 2) {
            objArr[1] = "setOriginal";
        } else if (i == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i == 5) {
            objArr[1] = "setReturnType";
        } else if (i == 7) {
            objArr[1] = "setModality";
        } else if (i == 9) {
            objArr[1] = "setVisibility";
        } else if (i == 11) {
            objArr[1] = "setKind";
        } else if (i == 19) {
            objArr[1] = "setName";
        } else if (i == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i == 16) {
            objArr[1] = "setSubstitution";
        } else if (i != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case BinaryTag.DOUBLE /* 5 */:
            case BinaryTag.MAP /* 7 */:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case BinaryTag.LIST /* 6 */:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String format = String.format(str, objArr);
        if (i != 1 && i != 2 && i != 3 && i != 5 && i != 7 && i != 9 && i != 11 && i != 19 && i != 13 && i != 14 && i != 16 && i != 17) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.lang.Throwable] */
    public final t02 b() {
        pd1 pd1Var;
        pd1 pd1Var2;
        u02 u02Var;
        x02 x02Var;
        r73 r73Var;
        jr0 jr0Var;
        pd1 pd1Var3;
        pd1 pd1Var4;
        Iterator it;
        ed1 h;
        k00 k00Var = this.a;
        pn1 pn1Var = this.b;
        u40 u40Var = this.c;
        r02 r02Var = this.d;
        int i = this.e;
        gp1 gp1Var = this.i;
        t02 t02Var = this.k;
        t02 K0 = t02Var.K0(k00Var, pn1Var, u40Var, r02Var, i, gp1Var);
        List typeParameters = t02Var.getTypeParameters();
        ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
        r73 F = fr0.F(typeParameters, this.f, K0, arrayList);
        ed1 ed1Var = this.j;
        ib3 ib3Var = ib3.l;
        ed1 h2 = F.h(ed1Var, ib3Var);
        pd1 pd1Var5 = null;
        if (h2 != null) {
            ib3 ib3Var2 = ib3.k;
            ed1 h3 = F.h(ed1Var, ib3Var2);
            if (h3 != null) {
                K0.O0(h3);
            }
            pd1 pd1Var6 = this.h;
            if (pd1Var6 != null) {
                pd1 c = pd1Var6.c(F);
                if (c != null) {
                    pd1Var = c;
                }
            } else {
                pd1Var = null;
            }
            pd1 pd1Var7 = t02Var.B;
            if (pd1Var7 == null || (h = F.h(pd1Var7.getType(), ib3Var2)) == null) {
                pd1Var2 = null;
            } else {
                pd1Var7.I0();
                pd1Var2 = new pd1(K0, new ng0(K0, h), pd1Var7.getAnnotations());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = t02Var.z.iterator();
            while (it2.hasNext()) {
                pd1 pd1Var8 = (pd1) it2.next();
                ed1 h4 = F.h(pd1Var8.getType(), ib3Var2);
                if (h4 == null) {
                    it = it2;
                    pd1Var3 = pd1Var5;
                    pd1Var4 = pd1Var3;
                } else {
                    pd1Var4 = pd1Var5;
                    it = it2;
                    gp1 G0 = ((jw) pd1Var8.I0()).G0();
                    pd1Var8.I0();
                    pd1Var3 = new pd1(K0, new jw(K0, h4, G0), pd1Var8.getAnnotations());
                }
                if (pd1Var3 != null) {
                    arrayList2.add(pd1Var3);
                }
                it2 = it;
                pd1Var5 = pd1Var4;
            }
            ?? r19 = pd1Var5;
            K0.P0(h2, arrayList, pd1Var, pd1Var2, arrayList2);
            u02 u02Var2 = t02Var.D;
            is1 is1Var = xt2.f;
            if (u02Var2 == null) {
                u02Var = r19;
            } else {
                w6 annotations = u02Var2.getAnnotations();
                pn1 pn1Var2 = this.b;
                u40 visibility = t02Var.D.getVisibility();
                if (this.e == 2 && v40.e(v40.f(visibility.a.l()))) {
                    visibility = v40.h;
                }
                u40 u40Var2 = visibility;
                u02 u02Var3 = t02Var.D;
                boolean z = u02Var3.l;
                boolean z2 = u02Var3.m;
                boolean z3 = u02Var3.p;
                int i2 = this.e;
                r02 r02Var2 = this.d;
                u02Var = new u02(K0, annotations, pn1Var2, u40Var2, z, z2, z3, i2, r02Var2 == null ? r19 : r02Var2.b(), is1Var);
            }
            if (u02Var != null) {
                u02 u02Var4 = t02Var.D;
                ed1 ed1Var2 = u02Var4.t;
                u02Var.s = t02.L0(F, u02Var4);
                u02Var.L0(ed1Var2 != null ? F.h(ed1Var2, ib3Var) : r19);
            }
            x02 x02Var2 = t02Var.E;
            if (x02Var2 == null) {
                x02Var = r19;
            } else {
                w6 annotations2 = x02Var2.getAnnotations();
                pn1 pn1Var3 = this.b;
                u40 visibility2 = t02Var.E.getVisibility();
                if (this.e == 2 && v40.e(v40.f(visibility2.a.l()))) {
                    visibility2 = v40.h;
                }
                u40 u40Var3 = visibility2;
                x02 x02Var3 = t02Var.E;
                boolean z4 = x02Var3.l;
                boolean z5 = x02Var3.m;
                boolean z6 = x02Var3.p;
                int i3 = this.e;
                r02 r02Var3 = this.d;
                x02Var = new x02(K0, annotations2, pn1Var3, u40Var3, z4, z5, z6, i3, r02Var3 == null ? r19 : r02Var3.e(), is1Var);
            }
            if (x02Var != null) {
                r73Var = F;
                List M0 = os0.M0(x02Var, t02Var.E.f0(), r73Var, false, false, null);
                if (M0 == null) {
                    M0 = Collections.singletonList(x02.K0(x02Var, t40.e(this.a).n(), ((eb3) t02Var.E.f0().get(0)).getAnnotations()));
                }
                if (M0.size() != 1) {
                    throw new IllegalStateException();
                }
                x02Var.s = t02.L0(r73Var, t02Var.E);
                eb3 eb3Var = (eb3) M0.get(0);
                if (eb3Var == null) {
                    x02.k0(6);
                    throw r19;
                }
                x02Var.t = eb3Var;
            } else {
                r73Var = F;
            }
            qh0 qh0Var = t02Var.F;
            qh0 qh0Var2 = qh0Var == null ? r19 : new qh0(qh0Var.getAnnotations(), K0);
            qh0 qh0Var3 = t02Var.G;
            K0.M0(u02Var, x02Var, qh0Var2, qh0Var3 == null ? r19 : new qh0(qh0Var3.getAnnotations(), K0));
            if (this.g) {
                int i4 = ft2.j;
                ft2 f = jo0.f();
                Iterator it3 = t02Var.j().iterator();
                while (it3.hasNext()) {
                    f.add(((r02) it3.next()).c(r73Var));
                }
                K0.r = f;
            }
            if (t02Var.v() && (jr0Var = t02Var.o) != null) {
                K0.N0(t02Var.n, jr0Var);
            }
            return K0;
        }
        return null;
    }
}
