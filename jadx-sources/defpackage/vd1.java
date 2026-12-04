package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;

/* loaded from: classes.dex */
public final class vd1 implements jr0 {
    public final /* synthetic */ int h = 1;
    public final l i;
    public final yd1 j;

    public vd1(l lVar, yd1 yd1Var) {
        this.i = lVar;
        this.j = yd1Var;
    }

    public vd1(yd1 yd1Var, l lVar) {
        this.j = yd1Var;
        this.i = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [bq, h31, os0] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [yd1] */
    /* JADX WARN: Type inference failed for: r8v6, types: [yd1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    @Override // defpackage.jr0
    public final Object invoke() {
        eg2 eg2Var;
        rn1 rn1Var;
        Class cls;
        ArrayList arrayList;
        s73 s73Var;
        List list;
        ?? r9;
        Object obj;
        ArrayList arrayList2;
        ?? r8;
        Pair pair;
        List d;
        int i = this.h;
        l lVar = this.i;
        switch (i) {
            case 0:
                v6 v6Var = js1.j;
                yd1 yd1Var = this.j;
                eg2 eg2Var2 = yd1Var.o;
                l lVar2 = yd1Var.b;
                rn1 rn1Var2 = yd1Var.n;
                Constructor<?>[] declaredConstructors = eg2Var2.a.getDeclaredConstructors();
                declaredConstructors.getClass();
                boolean z = false;
                List<ig2> U = bq2.U(new d53(new bl0(mc.a0(declaredConstructors), false, zf2.h), ag2.h));
                ArrayList arrayList3 = new ArrayList(U.size());
                for (ig2 ig2Var : U) {
                    sd1 T = ij.T(lVar2, ig2Var);
                    v31 v31Var = (v31) lVar2.i;
                    v31Var.j.getClass();
                    h31 Z0 = h31.Z0(rn1Var2, T, z, ks1.o(ig2Var));
                    l lVar3 = new l(v31Var, new pe1(lVar2, Z0, ig2Var, rn1Var2.g0().size()), (Lazy) lVar2.k);
                    Constructor constructor = ig2Var.a;
                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                    genericParameterTypes.getClass();
                    if (genericParameterTypes.length == 0) {
                        d = zc0.h;
                    } else {
                        Class declaringClass = constructor.getDeclaringClass();
                        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
                            genericParameterTypes = (Type[]) mc.j0(genericParameterTypes, 1, genericParameterTypes.length);
                        }
                        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                        if (parameterAnnotations.length < genericParameterTypes.length) {
                            ya.l("Illegal generic signature: ", constructor);
                            return null;
                        }
                        if (parameterAnnotations.length > genericParameterTypes.length) {
                            parameterAnnotations = (Annotation[][]) mc.j0(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
                        }
                        d = ig2Var.d(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
                    }
                    xi u = ke1.u(lVar3, Z0, d);
                    List g0 = rn1Var2.g0();
                    g0.getClass();
                    ArrayList typeParameters = ig2Var.getTypeParameters();
                    ArrayList arrayList4 = new ArrayList(ws.T(typeParameters));
                    Iterator it = typeParameters.iterator();
                    while (it.hasNext()) {
                        yd1 yd1Var2 = yd1Var;
                        h73 d2 = ((j73) lVar3.j).d((tg2) it.next());
                        d2.getClass();
                        arrayList4.add(d2);
                        yd1Var = yd1Var2;
                    }
                    Z0.X0((List) u.j, tx2.Y(ig2Var.e()), us.u0(g0, arrayList4));
                    Z0.Q0(false);
                    Z0.R0(u.i);
                    Z0.S0(rn1Var2.J());
                    ((v31) lVar3.i).g.getClass();
                    arrayList3.add(Z0);
                    yd1Var = yd1Var;
                    z = false;
                }
                yd1 yd1Var3 = yd1Var;
                boolean g = eg2Var2.g();
                Class cls2 = eg2Var2.a;
                s73 s73Var2 = s73.i;
                if (g) {
                    ((v31) lVar2.i).j.getClass();
                    h31 Z02 = h31.Z0(rn1Var2, v6Var, true, ks1.o(eg2Var2));
                    ArrayList f = eg2Var2.f();
                    ArrayList arrayList5 = new ArrayList(f.size());
                    boolean z2 = false;
                    Object obj2 = null;
                    h41 X = tx2.X(s73Var2, false, null, 6);
                    Iterator it2 = f.iterator();
                    int i2 = 0;
                    while (it2.hasNext()) {
                        rg2 rg2Var = (rg2) it2.next();
                        ed1 U2 = ((rz) lVar2.l).U(rg2Var.f(), X);
                        s73 s73Var3 = s73Var2;
                        gp1 c = rg2Var.c();
                        ((v31) lVar2.i).j.getClass();
                        ArrayList arrayList6 = arrayList5;
                        Class cls3 = cls2;
                        h31 h31Var = Z02;
                        arrayList6.add(new eb3(h31Var, null, i2, v6Var, c, U2, false, false, false, null, ks1.o(rg2Var)));
                        arrayList3 = arrayList3;
                        arrayList5 = arrayList6;
                        Z02 = h31Var;
                        i2++;
                        eg2Var2 = eg2Var2;
                        cls2 = cls3;
                        rn1Var2 = rn1Var2;
                        X = X;
                        s73Var2 = s73Var3;
                        z2 = false;
                        obj2 = null;
                    }
                    eg2Var = eg2Var2;
                    rn1Var = rn1Var2;
                    cls = cls2;
                    s73Var = s73Var2;
                    ArrayList arrayList7 = arrayList5;
                    h31 h31Var2 = Z02;
                    arrayList = arrayList3;
                    h31Var2.R0(z2);
                    u40 visibility = rn1Var.getVisibility();
                    visibility.getClass();
                    if (visibility.equals(m31.b)) {
                        visibility = m31.c;
                        visibility.getClass();
                    }
                    h31Var2.W0(arrayList7, visibility);
                    h31Var2.Q0(z2);
                    h31Var2.S0(rn1Var.J());
                    String l = m83.l(h31Var2, 2);
                    if (!arrayList.isEmpty()) {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            if (m83.l((bq) it3.next(), 2).equals(l)) {
                            }
                        }
                    }
                    arrayList.add(h31Var2);
                    ((v31) lVar.i).g.getClass();
                } else {
                    eg2Var = eg2Var2;
                    rn1Var = rn1Var2;
                    cls = cls2;
                    arrayList = arrayList3;
                    s73Var = s73Var2;
                }
                ((jj1) ((v31) lVar.i).x).getClass();
                rn1Var.getClass();
                lVar.getClass();
                ls1 ls1Var = ((v31) lVar.i).r;
                if (arrayList.isEmpty()) {
                    boolean isAnnotation = cls.isAnnotation();
                    cls.isInterface();
                    if (isAnnotation) {
                        v31 v31Var2 = (v31) lVar2.i;
                        rz rzVar = (rz) lVar2.l;
                        v31Var2.j.getClass();
                        rn1 rn1Var3 = rn1Var;
                        ?? Z03 = h31.Z0(rn1Var3, v6Var, true, ks1.o(eg2Var));
                        if (isAnnotation) {
                            List d3 = eg2Var.d();
                            r9 = new ArrayList(d3.size());
                            h41 X2 = tx2.X(s73Var, true, null, 6);
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            for (Object obj3 : d3) {
                                if (a21.h(((og2) obj3).c(), i51.b)) {
                                    arrayList8.add(obj3);
                                } else {
                                    arrayList9.add(obj3);
                                }
                            }
                            arrayList8.size();
                            og2 og2Var = (og2) us.k0(arrayList8);
                            if (og2Var != null) {
                                sg2 f2 = og2Var.f();
                                if (f2 instanceof yf2) {
                                    yf2 yf2Var = (yf2) f2;
                                    pair = new Pair(rzVar.T(yf2Var, X2, true), rzVar.U(yf2Var.b, X2));
                                } else {
                                    pair = new Pair(rzVar.U(f2, X2), null);
                                }
                                arrayList2 = arrayList9;
                                ?? r82 = yd1Var3;
                                r82.v(r9, Z03, 0, og2Var, (ed1) pair.h, (ed1) pair.i);
                                r8 = r82;
                            } else {
                                arrayList2 = arrayList9;
                                r8 = yd1Var3;
                            }
                            int i3 = og2Var != null ? 1 : 0;
                            Iterator it4 = arrayList2.iterator();
                            int i4 = 0;
                            while (it4.hasNext()) {
                                og2 og2Var2 = (og2) it4.next();
                                r8.v(r9, Z03, i4 + i3, og2Var2, rzVar.U(og2Var2.f(), X2), null);
                                i4++;
                            }
                        } else {
                            r9 = Collections.EMPTY_LIST;
                        }
                        Z03.R0(false);
                        u40 visibility2 = rn1Var3.getVisibility();
                        visibility2.getClass();
                        if (visibility2.equals(m31.b)) {
                            visibility2 = m31.c;
                            visibility2.getClass();
                        }
                        Z03.W0(r9, visibility2);
                        Z03.Q0(true);
                        Z03.S0(rn1Var3.J());
                        ((v31) lVar2.i).g.getClass();
                        obj = Z03;
                    } else {
                        obj = null;
                    }
                    list = vs.Q(obj);
                } else {
                    list = arrayList;
                }
                return us.G0(ls1Var.B(lVar, list));
            default:
                tz2 tz2Var = ((v31) lVar.i).x;
                rn1 rn1Var4 = this.j.n;
                ((jj1) tz2Var).getClass();
                rn1Var4.getClass();
                lVar.getClass();
                return us.K0(new ArrayList());
        }
    }
}
