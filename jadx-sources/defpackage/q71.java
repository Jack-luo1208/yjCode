package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;

/* loaded from: classes.dex */
public final class q71 implements jr0 {
    public final /* synthetic */ int h;
    public final w71 i;

    public /* synthetic */ q71(w71 w71Var, int i) {
        this.h = i;
        this.i = w71Var;
    }

    public q71(w71 w71Var, t71 t71Var) {
        this.h = 7;
        this.i = w71Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        rn1 A;
        int i = this.h;
        g81 g81Var = g81.h;
        g81 g81Var2 = g81.i;
        w71 w71Var = this.i;
        switch (i) {
            case 0:
                return new t71(w71Var);
            case 1:
                return w71Var.s(w71Var.f().J().c0(), g81Var);
            case 2:
                sl1 h0 = w71Var.f().h0();
                h0.getClass();
                return w71Var.s(h0, g81Var);
            case 3:
                return w71Var.s(w71Var.f().J().c0(), g81Var2);
            case 4:
                sl1 h02 = w71Var.f().h0();
                h02.getClass();
                return w71Var.s(h02, g81Var2);
            case BinaryTag.DOUBLE /* 5 */:
                HashSet hashSet = w71.k;
                lq A2 = w71Var.A();
                Class cls = w71Var.i;
                zg2 zg2Var = ((t71) w71Var.j.getValue()).a;
                v91 v91Var = f81.b[0];
                Object invoke = zg2Var.invoke();
                invoke.getClass();
                qk2 qk2Var = (qk2) invoke;
                w40 w40Var = qk2Var.a;
                vn1 vn1Var = w40Var.b;
                if (A2.c && cls.isAnnotationPresent(Metadata.class)) {
                    kq kqVar = w40Var.t;
                    Set set = kq.c;
                    A = kqVar.a(A2, null);
                } else {
                    A = tx2.A(vn1Var, A2);
                }
                if (A != null) {
                    return A;
                }
                if (cls.isSynthetic()) {
                    return w71.z(A2, qk2Var);
                }
                wg2 p = ir0.p(cls);
                wc1 wc1Var = p != null ? (wc1) p.b.c : null;
                switch (wc1Var == null ? -1 : u71.a[wc1Var.ordinal()]) {
                    case -1:
                    case BinaryTag.LIST /* 6 */:
                        w82.p("Unresolved class: ", cls, " (kind = ", wc1Var);
                        return null;
                    case 0:
                    default:
                        ka1.a();
                        return null;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        return w71.z(A2, qk2Var);
                    case BinaryTag.DOUBLE /* 5 */:
                        w82.p("Unknown class: ", cls, " (kind = ", wc1Var);
                        return null;
                }
            case BinaryTag.LIST /* 6 */:
                Annotation[] annotations = w71Var.i.getAnnotations();
                annotations.getClass();
                ArrayList arrayList = new ArrayList();
                for (Annotation annotation : annotations) {
                    if (!w71.k.contains(pa3.F(pa3.A(annotation)).getName())) {
                        arrayList.add(annotation);
                    }
                }
                return ma3.l(arrayList);
            case BinaryTag.MAP /* 7 */:
                Class cls2 = w71Var.i;
                if (cls2.isAnonymousClass()) {
                    return null;
                }
                lq A3 = w71Var.A();
                if (!A3.c) {
                    String b = A3.f().b();
                    b.getClass();
                    return b;
                }
                String simpleName = cls2.getSimpleName();
                Method enclosingMethod = cls2.getEnclosingMethod();
                if (enclosingMethod != null) {
                    return yx2.a1(simpleName, enclosingMethod.getName() + '$');
                }
                Constructor<?> enclosingConstructor = cls2.getEnclosingConstructor();
                if (enclosingConstructor == null) {
                    return yx2.Z0(simpleName);
                }
                return yx2.a1(simpleName, enclosingConstructor.getName() + '$');
            case 8:
                if (w71Var.i.isAnonymousClass()) {
                    return null;
                }
                lq A4 = w71Var.A();
                if (A4.c) {
                    return null;
                }
                return A4.a().a.a;
            default:
                Collection p2 = w71Var.p();
                ArrayList arrayList2 = new ArrayList(ws.T(p2));
                Iterator it = p2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new m81(w71Var, (wv) it.next()));
                }
                return arrayList2;
        }
    }
}
