package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class tf2 {
    public static final List a;
    public static final Map b;
    public static final Map c;
    public static final Map d;

    static {
        bh2 bh2Var = ah2.a;
        int i = 0;
        List<p71> P = vs.P(bh2Var.b(Boolean.TYPE), bh2Var.b(Byte.TYPE), bh2Var.b(Character.TYPE), bh2Var.b(Double.TYPE), bh2Var.b(Float.TYPE), bh2Var.b(Integer.TYPE), bh2Var.b(Long.TYPE), bh2Var.b(Short.TYPE));
        a = P;
        ArrayList arrayList = new ArrayList(ws.T(P));
        for (p71 p71Var : P) {
            arrayList.add(new Pair(pa3.G(p71Var), pa3.H(p71Var)));
        }
        b = tj1.s0(arrayList);
        List<p71> list = a;
        ArrayList arrayList2 = new ArrayList(ws.T(list));
        for (p71 p71Var2 : list) {
            arrayList2.add(new Pair(pa3.H(p71Var2), pa3.G(p71Var2)));
        }
        c = tj1.s0(arrayList2);
        List P2 = vs.P(jr0.class, Function1.class, Function2.class, xr0.class, yr0.class, zr0.class, as0.class, bs0.class, cs0.class, ds0.class, kr0.class, lr0.class, mr0.class, nr0.class, or0.class, pr0.class, qr0.class, rr0.class, sr0.class, tr0.class, ur0.class, vr0.class, wr0.class);
        ArrayList arrayList3 = new ArrayList(ws.T(P2));
        for (Object obj : P2) {
            int i2 = i + 1;
            if (i < 0) {
                vs.S();
                throw null;
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        d = tj1.s0(arrayList3);
    }

    public static final lq a(Class cls) {
        cls.getClass();
        if (cls.isPrimitive()) {
            ya.i(jv1.f("Can't compute ClassId for primitive type: ", cls));
            return null;
        }
        if (cls.isArray()) {
            ya.i(jv1.f("Can't compute ClassId for array type: ", cls));
            return null;
        }
        if (cls.getEnclosingMethod() != null || cls.getEnclosingConstructor() != null || cls.getSimpleName().length() == 0) {
            xo0 xo0Var = new xo0(cls.getName());
            return new lq(xo0Var.b(), fr0.L(xo0Var.a.f()), true);
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass != null) {
            return a(declaringClass).d(gp1.e(cls.getSimpleName()));
        }
        xo0 xo0Var2 = new xo0(cls.getName());
        return new lq(xo0Var2.b(), xo0Var2.a.f());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final String b(Class cls) {
        cls.getClass();
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String replace = cls.getName().replace('.', '/');
                replace.getClass();
                return replace;
            }
            StringBuilder sb = new StringBuilder("L");
            String replace2 = cls.getName().replace('.', '/');
            replace2.getClass();
            sb.append(replace2);
            sb.append(';');
            return sb.toString();
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        ya.i(jv1.f("Unsupported primitive type: ", cls));
        return null;
    }

    public static final List c(Type type) {
        type.getClass();
        if (!(type instanceof ParameterizedType)) {
            return zc0.h;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return bq2.U(new qk0(bq2.S(type, cb1.u), cb1.v, fq2.h));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        actualTypeArguments.getClass();
        return mc.C0(actualTypeArguments);
    }

    public static final ClassLoader d(Class cls) {
        cls.getClass();
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        systemClassLoader.getClass();
        return systemClassLoader;
    }
}
