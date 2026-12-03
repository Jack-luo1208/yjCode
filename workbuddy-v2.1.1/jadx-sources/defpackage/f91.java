package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class f91 implements jr0 {
    public final /* synthetic */ int h;
    public final h91 i;

    public /* synthetic */ f91(h91 h91Var, int i) {
        this.h = i;
        this.i = h91Var;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        g91 g91Var;
        List A0;
        int i = this.h;
        h91 h91Var = this.i;
        switch (i) {
            case 0:
                return ma3.d(h91Var.a());
            default:
                nw1 a = h91Var.a();
                int i2 = h91Var.i;
                o71 o71Var = h91Var.h;
                if ((a instanceof pd1) && a21.h(ma3.g(o71Var.r()), a) && o71Var.r().B() == 2) {
                    k00 i3 = o71Var.r().i();
                    i3.getClass();
                    Class j = ma3.j((rn1) i3);
                    if (j != null) {
                        return j;
                    }
                    ka1.e("Cannot determine receiver Java type of inherited declaration: ", a);
                    return null;
                }
                um o = o71Var.o();
                if (o instanceof ua3) {
                    if (o71Var.u()) {
                        ua3 ua3Var = (ua3) o;
                        z01 d = ua3Var.d(i2 + 1);
                        int i4 = ua3Var.d(0).i + 1;
                        A0 = us.A0(ua3Var.b.a(), new z01(d.h - i4, d.i - i4, 1));
                    } else {
                        ua3 ua3Var2 = (ua3) o;
                        A0 = us.A0(ua3Var2.b.a(), ua3Var2.d(i2));
                    }
                    Type[] typeArr = (Type[]) A0.toArray(new Type[0]);
                    Type[] typeArr2 = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
                    int length = typeArr2.length;
                    if (length == 0) {
                        throw new iy("Expected at least 1 type for compound type");
                    }
                    if (length == 1) {
                        return (Type) mc.x0(typeArr2);
                    }
                    g91Var = new g91(typeArr2);
                } else {
                    if (!(o instanceof ta3)) {
                        return (Type) o.a().get(i2);
                    }
                    Class[] clsArr = (Class[]) ((Collection) ((ta3) o).d.get(i2)).toArray(new Class[0]);
                    Type[] typeArr3 = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
                    int length2 = typeArr3.length;
                    if (length2 == 0) {
                        throw new iy("Expected at least 1 type for compound type");
                    }
                    if (length2 == 1) {
                        return (Type) mc.x0(typeArr3);
                    }
                    g91Var = new g91(typeArr3);
                }
                return g91Var;
        }
    }
}
