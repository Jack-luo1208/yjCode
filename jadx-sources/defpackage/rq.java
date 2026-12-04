package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class rq implements p71, wp {
    public static final Map i;
    public final Class h;

    static {
        List P = vs.P(jr0.class, Function1.class, Function2.class, xr0.class, yr0.class, zr0.class, as0.class, bs0.class, cs0.class, ds0.class, kr0.class, lr0.class, mr0.class, nr0.class, or0.class, pr0.class, qr0.class, rr0.class, sr0.class, tr0.class, ur0.class, vr0.class, wr0.class);
        ArrayList arrayList = new ArrayList(ws.T(P));
        int i2 = 0;
        for (Object obj : P) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                vs.S();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        i = tj1.s0(arrayList);
    }

    public rq(Class cls) {
        cls.getClass();
        this.h = cls;
    }

    @Override // defpackage.wp
    public final Class a() {
        return this.h;
    }

    @Override // defpackage.p71
    public final String c() {
        String j;
        Class cls = this.h;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String j2 = n20.j(cls.getName());
            return j2 == null ? cls.getCanonicalName() : j2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (j = n20.j(componentType.getName())) != null) {
            str = j.concat("Array");
        }
        return str == null ? "kotlin.Array" : str;
    }

    @Override // defpackage.p71
    public final Collection d() {
        throw new iy();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof rq) && pa3.G(this).equals(pa3.G((p71) obj));
    }

    @Override // defpackage.j71
    public final List getAnnotations() {
        throw null;
    }

    @Override // defpackage.p71
    public final int hashCode() {
        return pa3.G(this).hashCode();
    }

    @Override // defpackage.p71
    public final boolean j(Object obj) {
        Class cls = this.h;
        cls.getClass();
        Map map = i;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return f73.K(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = pa3.G(ah2.a.b(cls));
        }
        return cls.isInstance(obj);
    }

    @Override // defpackage.p71
    public final boolean k() {
        throw new iy();
    }

    @Override // defpackage.p71
    public final String l() {
        String h0;
        Class cls = this.h;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String h02 = n20.h0(cls.getName());
                return h02 == null ? cls.getSimpleName() : h02;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (h0 = n20.h0(componentType.getName())) != null) {
                str = h0.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return yx2.a1(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return yx2.Z0(simpleName);
        }
        return yx2.a1(simpleName, enclosingConstructor.getName() + '$');
    }

    public final String toString() {
        return this.h.toString() + " (Kotlin reflection is not available)";
    }
}
