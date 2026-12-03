package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.Lazy;

/* loaded from: classes.dex */
public final class kl1 implements jr0 {
    public final /* synthetic */ int h;
    public final Object i;
    public final Object j;
    public final int k;

    public kl1(fa1 fa1Var, int i, Lazy lazy) {
        this.h = 2;
        this.i = fa1Var;
        this.k = i;
        this.j = lazy;
    }

    public /* synthetic */ kl1(nl1 nl1Var, j0 j0Var, int i, int i2) {
        this.h = i2;
        this.i = nl1Var;
        this.j = j0Var;
        this.k = i;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        List G0;
        int i = this.h;
        zc0 zc0Var = zc0.h;
        Object obj = this.j;
        int i2 = this.k;
        Object obj2 = this.i;
        switch (i) {
            case 0:
                nl1 nl1Var = (nl1) obj2;
                j0 j0Var = (j0) obj;
                ib ibVar = nl1Var.a;
                h32 a = nl1Var.a((k00) ibVar.c);
                G0 = a != null ? us.G0(((w40) ibVar.a).e.b(a, j0Var, i2)) : null;
                return G0 == null ? zc0Var : G0;
            case 1:
                nl1 nl1Var2 = (nl1) obj2;
                j0 j0Var2 = (j0) obj;
                ib ibVar2 = nl1Var2.a;
                h32 a2 = nl1Var2.a((k00) ibVar2.c);
                G0 = a2 != null ? ((w40) ibVar2.a).e.f(a2, j0Var2, i2) : null;
                return G0 == null ? zc0Var : G0;
            default:
                fa1 fa1Var = (fa1) obj2;
                Lazy lazy = (Lazy) obj;
                zg2 zg2Var = fa1Var.i;
                Type type = zg2Var != null ? (Type) zg2Var.invoke() : null;
                if (type instanceof Class) {
                    Class cls = (Class) type;
                    Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                    componentType.getClass();
                    return componentType;
                }
                if (type instanceof GenericArrayType) {
                    if (i2 != 0) {
                        ka1.e("Array type has been queried for a non-0th argument: ", fa1Var);
                        return null;
                    }
                    Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                    genericComponentType.getClass();
                    return genericComponentType;
                }
                if (!(type instanceof ParameterizedType)) {
                    ka1.e("Non-generic type has been queried for arguments: ", fa1Var);
                    return null;
                }
                Type type2 = (Type) ((List) lazy.getValue()).get(i2);
                if (!(type2 instanceof WildcardType)) {
                    return type2;
                }
                WildcardType wildcardType = (WildcardType) type2;
                Type[] lowerBounds = wildcardType.getLowerBounds();
                lowerBounds.getClass();
                Type type3 = (Type) mc.p0(lowerBounds);
                if (type3 == null) {
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    upperBounds.getClass();
                    type3 = (Type) mc.o0(upperBounds);
                }
                Type type4 = type3;
                type4.getClass();
                return type4;
        }
    }
}
