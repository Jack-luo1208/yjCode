package defpackage;

import java.io.ByteArrayInputStream;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c1 implements jr0 {
    public final /* synthetic */ int h;
    public final Object i;
    public final Object j;
    public final Object k;

    public c1(f1 f1Var, sh1 sh1Var, is1 is1Var) {
        this.h = 0;
        this.k = f1Var;
        this.i = sh1Var;
        this.j = is1Var;
    }

    public /* synthetic */ c1(Object obj, Object obj2, Object obj3, int i) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        int i = this.h;
        Object obj = this.k;
        Object obj2 = this.j;
        Object obj3 = this.i;
        switch (i) {
            case 0:
                return new e1((f1) obj, (sh1) obj3, (is1) obj2);
            case 1:
                return ((q61) obj3).a((ByteArrayInputStream) obj2, ((w40) ((q50) obj).b.a).p);
            case 2:
                t71 t71Var = (t71) obj2;
                w71 w71Var = (w71) obj;
                cr c = ((ed1) obj3).h0().c();
                if (!(c instanceof rn1)) {
                    ka1.e("Supertype not a class: ", c);
                    return null;
                }
                Class j = ma3.j((rn1) c);
                if (j == null) {
                    throw new iy("Unsupported superclass of " + t71Var + ": " + c);
                }
                Class cls = w71Var.i;
                if (a21.h(cls.getSuperclass(), j)) {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    genericSuperclass.getClass();
                    return genericSuperclass;
                }
                Class<?>[] interfaces = cls.getInterfaces();
                interfaces.getClass();
                int r0 = mc.r0(j, interfaces);
                if (r0 >= 0) {
                    Type type = cls.getGenericInterfaces()[r0];
                    type.getClass();
                    return type;
                }
                throw new iy("No superclass of " + t71Var + " in Java reflection for " + c);
            default:
                ke1 ke1Var = (ke1) obj3;
                sh1 sh1Var = ((v31) ke1Var.b.i).a;
                d1 d1Var = new d1(ke1Var, (lg2) obj2, (qf2) obj);
                sh1Var.getClass();
                return new ph1(sh1Var, d1Var);
        }
    }
}
