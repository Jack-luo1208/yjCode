package defpackage;

import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class cb1 implements Function1 {
    public final /* synthetic */ int h;
    public static final cb1 i = new cb1(0);
    public static final cb1 j = new cb1(1);
    public static final cb1 k = new cb1(2);
    public static final cb1 l = new cb1(3);
    public static final cb1 m = new cb1(4);
    public static final cb1 n = new cb1(5);
    public static final cb1 o = new cb1(6);
    public static final cb1 p = new cb1(7);
    public static final cb1 q = new cb1(8);
    public static final cb1 r = new cb1(9);
    public static final cb1 s = new cb1(10);
    public static final cb1 t = new cb1(11);
    public static final cb1 u = new cb1(12);
    public static final cb1 v = new cb1(13);
    public static final cb1 w = new cb1(14);
    public static final cb1 x = new cb1(15);
    public static final cb1 y = new cb1(16);
    public static final cb1 z = new cb1(17);
    public static final cb1 A = new cb1(18);
    public static final cb1 B = new cb1(19);
    public static final cb1 C = new cb1(20);
    public static final cb1 D = new cb1(21);
    public static final cb1 E = new cb1(22);
    public static final cb1 F = new cb1(23);
    public static final cb1 G = new cb1(24);
    public static final cb1 H = new cb1(25);
    public static final cb1 I = new cb1(26);
    public static final cb1 J = new cb1(27);
    public static final cb1 K = new cb1(28);
    public static final cb1 L = new cb1(29);

    public /* synthetic */ cb1(int i2) {
        this.h = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ks2 J2;
        ea3 P;
        ed1 returnType;
        lq f;
        ed1 returnType2;
        om b;
        String m2;
        gu2 gu2Var = null;
        switch (this.h) {
            case 0:
                Pair pair = (Pair) obj;
                pair.getClass();
                return ((String) pair.h) + " = " + ((xb1) pair.i);
            case 1:
                int i2 = yd1.v;
                ((ng2) obj).getClass();
                return Boolean.valueOf(!Modifier.isStatic(r7.b().getModifiers()));
            case 2:
                gs2 gs2Var = (gs2) obj;
                v91[] v91VarArr = ke1.m;
                gs2Var.getClass();
                return gs2Var;
            case 3:
                ng2 ng2Var = (ng2) obj;
                int i3 = me1.p;
                ng2Var.getClass();
                return Boolean.valueOf(Modifier.isStatic(ng2Var.b().getModifiers()));
            case 4:
                sl1 sl1Var = (sl1) obj;
                int i4 = me1.p;
                sl1Var.getClass();
                return sl1Var.e();
            case BinaryTag.DOUBLE /* 5 */:
                int i5 = me1.p;
                cr c = ((ed1) obj).h0().c();
                if (c instanceof rn1) {
                    return (rn1) c;
                }
                return null;
            case BinaryTag.LIST /* 6 */:
                is1 is1Var = is1.r;
                ((gp1) obj).getClass();
                return Boolean.TRUE;
            case BinaryTag.MAP /* 7 */:
                ms0 ms0Var = (ms0) obj;
                List list = yu1.a;
                ms0Var.getClass();
                List f0 = ms0Var.f0();
                f0.getClass();
                eb3 eb3Var = (eb3) us.r0(f0);
                if (eb3Var == null || t40.a(eb3Var) || eb3Var.q != null) {
                    return "last parameter should not have a default value or be a vararg";
                }
                return null;
            case 8:
                ms0 ms0Var2 = (ms0) obj;
                List list2 = yu1.a;
                ms0Var2.getClass();
                k00 i6 = ms0Var2.i();
                i6.getClass();
                if (i6 instanceof rn1) {
                    gp1 gp1Var = vc1.e;
                    if (vc1.b((rn1) i6, zw2.a)) {
                        return null;
                    }
                }
                Collection j2 = ms0Var2.j();
                j2.getClass();
                if (!j2.isEmpty()) {
                    Iterator it = j2.iterator();
                    while (it.hasNext()) {
                        k00 i7 = ((ms0) it.next()).i();
                        i7.getClass();
                        if (i7 instanceof rn1) {
                            gp1 gp1Var2 = vc1.e;
                            if (vc1.b((rn1) i7, zw2.a)) {
                                return null;
                            }
                        }
                    }
                }
                k00 i8 = ms0Var2.i();
                rn1 rn1Var = i8 instanceof rn1 ? (rn1) i8 : null;
                if (rn1Var != null) {
                    if (!d01.e(rn1Var)) {
                        rn1Var = null;
                    }
                    if (rn1Var != null && (J2 = rn1Var.J()) != null && (P = ij.P(J2)) != null && (returnType = ms0Var2.getReturnType()) != null && a21.h(((l00) ms0Var2).getName(), zu1.d)) {
                        gp1 gp1Var3 = vc1.e;
                        if ((vc1.B(returnType, zw2.h) || vc1.E(returnType)) && ms0Var2.f0().size() == 1) {
                            ed1 type = ((eb3) ms0Var2.f0().get(0)).getType();
                            type.getClass();
                            if (a21.h(ij.P(type), P) && ms0Var2.K().isEmpty() && ms0Var2.z() == null) {
                                return null;
                            }
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("must override ''equals()'' in Any");
                k00 i9 = ms0Var2.i();
                i9.getClass();
                if (d01.e(i9)) {
                    m40 m40Var = m40.d;
                    k00 i10 = ms0Var2.i();
                    i10.getClass();
                    ks2 J3 = ((rn1) i10).J();
                    J3.getClass();
                    sb.append(" or define ''equals(other: " + m40Var.W(ij.P(J3)) + "): Boolean''");
                }
                return sb.toString();
            case 9:
                ms0 ms0Var3 = (ms0) obj;
                List list3 = yu1.a;
                ms0Var3.getClass();
                pd1 r2 = ms0Var3.r();
                if (r2 == null) {
                    r2 = ms0Var3.z();
                }
                if (r2 != null) {
                    ed1 returnType3 = ms0Var3.getReturnType();
                    if (returnType3 != null ? gd1.a.b(returnType3, r2.getType()) : false) {
                        return null;
                    }
                    he2 I0 = r2.I0();
                    I0.getClass();
                    if (I0 instanceof jz0) {
                        rn1 rn1Var2 = ((jz0) I0).h;
                        if (rn1Var2.O() && (f = t40.f(rn1Var2)) != null) {
                            vn1 d = r40.d(rn1Var2);
                            d.getClass();
                            cr B2 = tx2.B(d, f);
                            u50 u50Var = B2 instanceof u50 ? (u50) B2 : null;
                            if (u50Var != null && (returnType2 = ms0Var3.getReturnType()) != null) {
                                r0 = gd1.a.b(returnType2, u50Var.J0());
                            }
                        }
                    }
                    if (r0) {
                        return null;
                    }
                }
                return "receiver must be a supertype of the return type";
            case 10:
                zv1 zv1Var = (zv1) obj;
                zv1Var.getClass();
                return ((aw1) zv1Var).l;
            case 11:
                String str = (String) obj;
                str.getClass();
                return "(raw) ".concat(str);
            case 12:
                ParameterizedType parameterizedType = (ParameterizedType) obj;
                List list4 = tf2.a;
                parameterizedType.getClass();
                Type ownerType = parameterizedType.getOwnerType();
                if (ownerType instanceof ParameterizedType) {
                    return (ParameterizedType) ownerType;
                }
                return null;
            case 13:
                ParameterizedType parameterizedType2 = (ParameterizedType) obj;
                List list5 = tf2.a;
                parameterizedType2.getClass();
                Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
                actualTypeArguments.getClass();
                return mc.a0(actualTypeArguments);
            case 14:
                return Boolean.valueOf(((Class) obj).getSimpleName().length() == 0);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                String simpleName = ((Class) obj).getSimpleName();
                if (!gp1.f(simpleName)) {
                    simpleName = null;
                }
                if (simpleName != null) {
                    return gp1.e(simpleName);
                }
                return null;
            case 16:
                m40 m40Var2 = dh2.a;
                ed1 type2 = ((eb3) obj).getType();
                type2.getClass();
                return dh2.a.W(type2);
            case 17:
                m40 m40Var3 = dh2.a;
                ed1 type3 = ((eb3) obj).getType();
                type3.getClass();
                return dh2.a.W(type3);
            case 18:
                vc1 vc1Var = (vc1) obj;
                ij2 ij2Var = ij2.c;
                vc1Var.getClass();
                return vc1Var.s(gz1.BOOLEAN);
            case 19:
                vc1 vc1Var2 = (vc1) obj;
                jj2 jj2Var = jj2.c;
                vc1Var2.getClass();
                return vc1Var2.s(gz1.INT);
            case 20:
                vc1 vc1Var3 = (vc1) obj;
                kj2 kj2Var = kj2.c;
                vc1Var3.getClass();
                return vc1Var3.w();
            case 21:
                Class cls = (Class) obj;
                cls.getClass();
                return tf2.b(cls);
            case 22:
                String str2 = (String) obj;
                str2.getClass();
                if (str2.length() <= 1) {
                    return str2;
                }
                return "L" + str2 + ';';
            case 23:
                om omVar = (om) obj;
                omVar.getClass();
                pd1 z2 = omVar.z();
                z2.getClass();
                return z2.getType();
            case 24:
                om omVar2 = (om) obj;
                omVar2.getClass();
                ed1 returnType4 = omVar2.getReturnType();
                returnType4.getClass();
                return returnType4;
            case 25:
                ea3 ea3Var = (ea3) obj;
                ea3Var.getClass();
                return Boolean.valueOf(ea3Var instanceof u52);
            case 26:
                cr c2 = ((ea3) obj).h0().c();
                if (c2 == null) {
                    return Boolean.FALSE;
                }
                gp1 name = c2.getName();
                xo0 xo0Var = g41.f;
                if (a21.h(name, xo0Var.a.f()) && a21.h(t40.c(c2), xo0Var)) {
                    r0 = true;
                }
                return Boolean.valueOf(r0);
            case 27:
                om omVar3 = (om) obj;
                omVar3.getClass();
                return Boolean.valueOf(jo0.B(t40.i(omVar3)));
            case 28:
                om omVar4 = (om) obj;
                omVar4.getClass();
                int i11 = il.l;
                gs2 gs2Var2 = (gs2) omVar4;
                if (vc1.z(gs2Var2) && t40.b(gs2Var2, new j(6, gs2Var2)) != null) {
                    r0 = true;
                }
                return Boolean.valueOf(r0);
            default:
                om omVar5 = (om) obj;
                omVar5.getClass();
                if (vc1.z(omVar5)) {
                    int i12 = jl.l;
                    if (ju2.e.contains(omVar5.getName()) && (b = t40.b(omVar5, k6.k)) != null && (m2 = m83.m(b)) != null) {
                        gu2Var = ju2.b.contains(m2) ? gu2.h : ((iu2) tj1.l0(ju2.d, m2)) == iu2.i ? gu2.j : gu2.i;
                    }
                    if (gu2Var != null) {
                        r0 = true;
                    }
                }
                return Boolean.valueOf(r0);
        }
    }
}
