package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class l71 implements jr0 {
    public final /* synthetic */ int h;
    public final o71 i;

    public /* synthetic */ l71(o71 o71Var, int i) {
        this.h = i;
        this.i = o71Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i;
        int i2;
        Type[] lowerBounds;
        int i3 = this.h;
        e91 e91Var = e91.j;
        Type type = null;
        boolean z = true;
        o71 o71Var = this.i;
        switch (i3) {
            case 0:
                return ma3.d(o71Var.r());
            case 1:
                om r = o71Var.r();
                ArrayList arrayList = new ArrayList();
                if (o71Var.u()) {
                    i = 0;
                } else {
                    pd1 g = ma3.g(r);
                    if (g != null) {
                        arrayList.add(new h91(o71Var, 0, e91.h, new m71(g, 0)));
                        i = 1;
                    } else {
                        i = 0;
                    }
                    pd1 z2 = r.z();
                    if (z2 != null) {
                        arrayList.add(new h91(o71Var, i, e91.i, new m71(z2, 1)));
                        i++;
                    }
                }
                int size = r.f0().size();
                int i4 = 0;
                while (i4 < size) {
                    arrayList.add(new h91(o71Var, i, e91Var, new n71(i4, 0, r)));
                    i4++;
                    i++;
                }
                if (o71Var.t() && (r instanceof g31) && arrayList.size() > 1) {
                    zs.U(arrayList, new hl1(8));
                }
                arrayList.trimToSize();
                return arrayList;
            case 2:
                ed1 returnType = o71Var.r().getReturnType();
                returnType.getClass();
                return new fa1(returnType, new l71(o71Var, 6));
            case 3:
                List<h73> typeParameters = o71Var.r().getTypeParameters();
                typeParameters.getClass();
                ArrayList arrayList2 = new ArrayList(ws.T(typeParameters));
                for (h73 h73Var : typeParameters) {
                    h73Var.getClass();
                    arrayList2.add(new ga1(o71Var, h73Var));
                }
                return arrayList2;
            case 4:
                List<h91> parameters = o71Var.getParameters();
                int size2 = (o71Var.isSuspend() ? 1 : 0) + parameters.size();
                if (((Boolean) o71Var.m.getValue()).booleanValue()) {
                    i2 = 0;
                    for (h91 h91Var : parameters) {
                        i2 += h91Var.j == e91Var ? o71Var.s(h91Var) : 0;
                    }
                } else if (parameters.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it = parameters.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (((h91) it.next()).j == e91Var && (i2 = i2 + 1) < 0) {
                            throw new ArithmeticException("Count overflow has happened.");
                        }
                    }
                }
                int i5 = (i2 + 31) / 32;
                Object[] objArr = new Object[size2 + i5 + 1];
                for (h91 h91Var2 : parameters) {
                    boolean m = h91Var2.m();
                    int i6 = h91Var2.i;
                    if (m) {
                        fa1 f = h91Var2.f();
                        xo0 xo0Var = ma3.a;
                        ed1 ed1Var = f.h;
                        if (ed1Var != null) {
                            int i7 = d01.a;
                            cr c = ed1Var.h0().c();
                            if (c != null ? d01.b(c) : false) {
                            }
                        }
                        fa1 f2 = h91Var2.f();
                        zg2 zg2Var = f2.i;
                        Type type2 = zg2Var != null ? (Type) zg2Var.invoke() : null;
                        if (type2 == null) {
                            type2 = zg2Var != null ? (Type) zg2Var.invoke() : null;
                            if (type2 == null) {
                                type2 = m83.k(f2, false);
                            }
                        }
                        objArr[i6] = ma3.e(type2);
                    }
                    if (h91Var2.n()) {
                        objArr[i6] = o71.n(h91Var2.f());
                    }
                }
                for (int i8 = 0; i8 < i5; i8++) {
                    objArr[size2 + i8] = 0;
                }
                return objArr;
            case BinaryTag.DOUBLE /* 5 */:
                List parameters2 = o71Var.getParameters();
                if (!parameters2.isEmpty()) {
                    Iterator it2 = parameters2.iterator();
                    while (it2.hasNext()) {
                        fa1 f3 = ((h91) it2.next()).f();
                        xo0 xo0Var2 = ma3.a;
                        ed1 ed1Var2 = f3.h;
                        if (ed1Var2 != null && d01.f(ed1Var2)) {
                            return Boolean.valueOf(z);
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            default:
                if (o71Var.isSuspend()) {
                    Object r0 = us.r0(o71Var.o().a());
                    ParameterizedType parameterizedType = r0 instanceof ParameterizedType ? (ParameterizedType) r0 : null;
                    if (a21.h(parameterizedType != null ? parameterizedType.getRawType() : null, pw.class)) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        actualTypeArguments.getClass();
                        Object x0 = mc.x0(actualTypeArguments);
                        WildcardType wildcardType = x0 instanceof WildcardType ? (WildcardType) x0 : null;
                        if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                            type = (Type) mc.o0(lowerBounds);
                        }
                    }
                }
                return type == null ? o71Var.o().getReturnType() : type;
        }
    }
}
