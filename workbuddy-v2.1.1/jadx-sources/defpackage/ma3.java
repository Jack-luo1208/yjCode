package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ma3 {
    public static final xo0 a = new xo0("kotlin.jvm.JvmStatic");

    public static final o71 a(k71 k71Var) {
        o71 o71Var = k71Var instanceof o71 ? (o71) k71Var : null;
        if (o71Var != null) {
            return o71Var;
        }
        m81 b = b(k71Var);
        return b != null ? b : c(k71Var);
    }

    public static final m81 b(Object obj) {
        m81 m81Var = obj instanceof m81 ? (m81) obj : null;
        if (m81Var != null) {
            return m81Var;
        }
        qs0 qs0Var = obj instanceof qs0 ? (qs0) obj : null;
        k71 compute = qs0Var != null ? qs0Var.compute() : null;
        if (compute instanceof m81) {
            return (m81) compute;
        }
        return null;
    }

    public static final ca1 c(Object obj) {
        ca1 ca1Var = obj instanceof ca1 ? (ca1) obj : null;
        if (ca1Var != null) {
            return ca1Var;
        }
        w02 w02Var = obj instanceof w02 ? (w02) obj : null;
        k71 compute = w02Var != null ? w02Var.compute() : null;
        if (compute instanceof ca1) {
            return (ca1) compute;
        }
        return null;
    }

    public static final List d(mm mmVar) {
        Annotation i;
        mmVar.getClass();
        w6<l6> annotations = mmVar.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (l6 l6Var : annotations) {
            xt2 d = l6Var.d();
            if (d instanceof sf2) {
                i = ((sf2) d).h;
            } else if (d instanceof rk2) {
                jg2 jg2Var = ((rk2) d).h;
                uf2 uf2Var = jg2Var instanceof uf2 ? (uf2) jg2Var : null;
                i = uf2Var != null ? uf2Var.a : null;
            } else {
                i = i(l6Var);
            }
            if (i != null) {
                arrayList.add(i);
            }
        }
        return l(arrayList);
    }

    public static final Object e(Type type) {
        type.getClass();
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isPrimitive()) {
                if (cls.equals(Boolean.TYPE)) {
                    return Boolean.FALSE;
                }
                if (cls.equals(Character.TYPE)) {
                    return (char) 0;
                }
                if (cls.equals(Byte.TYPE)) {
                    return (byte) 0;
                }
                if (cls.equals(Short.TYPE)) {
                    return (short) 0;
                }
                if (cls.equals(Integer.TYPE)) {
                    return 0;
                }
                if (cls.equals(Float.TYPE)) {
                    return Float.valueOf(0.0f);
                }
                if (cls.equals(Long.TYPE)) {
                    return 0L;
                }
                if (cls.equals(Double.TYPE)) {
                    return Double.valueOf(0.0d);
                }
                if (cls.equals(Void.TYPE)) {
                    w82.r("Parameter with void type is illegal");
                    return null;
                }
                w82.s("Unknown primitive: ", type);
            }
        }
        return null;
    }

    public static final mm f(Class cls, gt0 gt0Var, hp1 hp1Var, vn0 vn0Var, tg tgVar, Function2 function2) {
        List list;
        cls.getClass();
        gt0Var.getClass();
        hp1Var.getClass();
        tgVar.getClass();
        qk2 a2 = sn1.a(cls);
        if (gt0Var instanceof y12) {
            list = ((y12) gt0Var).p;
        } else {
            if (!(gt0Var instanceof g22)) {
                ya.w("Unsupported message: ", gt0Var);
                return null;
            }
            list = ((g22) gt0Var).p;
        }
        List list2 = list;
        w40 w40Var = a2.a;
        vn1 vn1Var = w40Var.b;
        zb3 zb3Var = zb3.b;
        list2.getClass();
        return (mm) function2.invoke(new nl1(new ib(w40Var, hp1Var, vn1Var, vn0Var, zb3Var, tgVar, null, null, list2)), gt0Var);
    }

    public static final pd1 g(om omVar) {
        omVar.getClass();
        if (omVar.r() == null) {
            return null;
        }
        k00 i = omVar.i();
        i.getClass();
        return ((rn1) i).k0();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class h(ClassLoader classLoader, lq lqVar, int i) {
        lqVar.getClass();
        String str = g41.a;
        lq g = g41.g(lqVar.a().a);
        if (g == null) {
            g = lqVar;
        }
        if (!g.equals(lqVar)) {
            classLoader = tf2.d(Unit.class);
        }
        String str2 = g.a.a.a;
        String str3 = g.b.a.a;
        if (a21.h(str2, "kotlin")) {
            switch (str3.hashCode()) {
                case -901856463:
                    if (str3.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str3.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str3.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str3.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str3.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str3.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str3.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str3.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str3.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("[");
            }
            sb.append("L");
        }
        if (str2.length() > 0) {
            sb.append(str2.concat("."));
        }
        sb.append(gy2.A0(str3, '.', '$'));
        if (i > 0) {
            sb.append(";");
        }
        try {
            return Class.forName(sb.toString(), false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final Annotation i(l6 l6Var) {
        rn1 d = t40.d(l6Var);
        Class j = d != null ? j(d) : null;
        if (j == null) {
            j = null;
        }
        if (j == null) {
            return null;
        }
        Set<Map.Entry> entrySet = l6Var.f().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : entrySet) {
            gp1 gp1Var = (gp1) entry.getKey();
            bv bvVar = (bv) entry.getValue();
            ClassLoader classLoader = j.getClassLoader();
            classLoader.getClass();
            Object k = k(bvVar, classLoader);
            Pair pair = k != null ? new Pair(gp1Var.b(), k) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map s0 = tj1.s0(arrayList);
        Set keySet = s0.keySet();
        ArrayList arrayList2 = new ArrayList(ws.T(keySet));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList2.add(j.getDeclaredMethod((String) it.next(), null));
        }
        return (Annotation) ir0.q(j, s0, arrayList2);
    }

    public static final Class j(rn1 rn1Var) {
        rn1Var.getClass();
        xt2 d = rn1Var.d();
        d.getClass();
        if (d instanceof bd1) {
            return ((bd1) d).h.a;
        }
        if (d instanceof rk2) {
            jg2 jg2Var = ((rk2) d).h;
            jg2Var.getClass();
            return ((eg2) jg2Var).a;
        }
        lq f = t40.f(rn1Var);
        if (f == null) {
            return null;
        }
        return h(tf2.d(rn1Var.getClass()), f, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object k(bv bvVar, ClassLoader classLoader) {
        ed1 ed1Var;
        Class h;
        if (bvVar instanceof u6) {
            return i((l6) ((u6) bvVar).a);
        }
        int i = 0;
        if (bvVar instanceof lc) {
            lc lcVar = (lc) bvVar;
            a83 a83Var = lcVar instanceof a83 ? (a83) lcVar : null;
            if (a83Var != null && (ed1Var = a83Var.c) != null) {
                Object obj = lcVar.a;
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(ws.T(iterable));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(k((bv) it.next(), classLoader));
                }
                gp1 gp1Var = vc1.e;
                cr c = ed1Var.h0().c();
                gz1 r = c == null ? null : vc1.r(c);
                switch (r == null ? -1 : la3.a[r.ordinal()]) {
                    case -1:
                        if (!vc1.y(ed1Var)) {
                            ka1.i("Not an array type: ", ed1Var);
                            return null;
                        }
                        ed1 b = ((m73) us.x0(ed1Var.d0())).b();
                        b.getClass();
                        cr c2 = b.h0().c();
                        rn1 rn1Var = c2 instanceof rn1 ? (rn1) c2 : null;
                        if (rn1Var == null) {
                            ya.w("Not a class type: ", b);
                            return null;
                        }
                        if (vc1.G(b)) {
                            int size = ((List) obj).size();
                            String[] strArr = new String[size];
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                obj2.getClass();
                                strArr[i] = obj2;
                                i++;
                            }
                            return strArr;
                        }
                        if (vc1.b(rn1Var, zw2.Q)) {
                            int size2 = ((List) obj).size();
                            Class[] clsArr = new Class[size2];
                            while (i < size2) {
                                Object obj3 = arrayList.get(i);
                                obj3.getClass();
                                clsArr[i] = obj3;
                                i++;
                            }
                            return clsArr;
                        }
                        lq f = t40.f(rn1Var);
                        if (f != null && (h = h(classLoader, f, 0)) != null) {
                            Object newInstance = Array.newInstance((Class<?>) h, ((List) obj).size());
                            newInstance.getClass();
                            Object[] objArr = (Object[]) newInstance;
                            int size3 = arrayList.size();
                            while (i < size3) {
                                objArr[i] = arrayList.get(i);
                                i++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        ka1.a();
                        return null;
                    case 1:
                        int size4 = ((List) obj).size();
                        boolean[] zArr = new boolean[size4];
                        while (i < size4) {
                            Object obj4 = arrayList.get(i);
                            obj4.getClass();
                            zArr[i] = ((Boolean) obj4).booleanValue();
                            i++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) obj).size();
                        char[] cArr = new char[size5];
                        while (i < size5) {
                            Object obj5 = arrayList.get(i);
                            obj5.getClass();
                            cArr[i] = ((Character) obj5).charValue();
                            i++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) obj).size();
                        byte[] bArr = new byte[size6];
                        while (i < size6) {
                            Object obj6 = arrayList.get(i);
                            obj6.getClass();
                            bArr[i] = ((Byte) obj6).byteValue();
                            i++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) obj).size();
                        short[] sArr = new short[size7];
                        while (i < size7) {
                            Object obj7 = arrayList.get(i);
                            obj7.getClass();
                            sArr[i] = ((Short) obj7).shortValue();
                            i++;
                        }
                        return sArr;
                    case BinaryTag.DOUBLE /* 5 */:
                        int size8 = ((List) obj).size();
                        int[] iArr = new int[size8];
                        while (i < size8) {
                            Object obj8 = arrayList.get(i);
                            obj8.getClass();
                            iArr[i] = ((Integer) obj8).intValue();
                            i++;
                        }
                        return iArr;
                    case BinaryTag.LIST /* 6 */:
                        int size9 = ((List) obj).size();
                        float[] fArr = new float[size9];
                        while (i < size9) {
                            Object obj9 = arrayList.get(i);
                            obj9.getClass();
                            fArr[i] = ((Float) obj9).floatValue();
                            i++;
                        }
                        return fArr;
                    case BinaryTag.MAP /* 7 */:
                        int size10 = ((List) obj).size();
                        long[] jArr = new long[size10];
                        while (i < size10) {
                            Object obj10 = arrayList.get(i);
                            obj10.getClass();
                            jArr[i] = ((Long) obj10).longValue();
                            i++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) obj).size();
                        double[] dArr = new double[size11];
                        while (i < size11) {
                            Object obj11 = arrayList.get(i);
                            obj11.getClass();
                            dArr[i] = ((Double) obj11).doubleValue();
                            i++;
                        }
                        return dArr;
                }
            }
        } else if (bvVar instanceof sd0) {
            Pair pair = (Pair) ((sd0) bvVar).a;
            lq lqVar = (lq) pair.h;
            gp1 gp1Var2 = (gp1) pair.i;
            Class h2 = h(classLoader, lqVar, 0);
            if (h2 != null) {
                return Enum.valueOf(h2, gp1Var2.b());
            }
        } else {
            if (!(bvVar instanceof a81)) {
                if ((bvVar instanceof ie0) || (bvVar instanceof ct1)) {
                    return null;
                }
                return bvVar.b();
            }
            z71 z71Var = (z71) ((a81) bvVar).a;
            if (z71Var instanceof y71) {
                oq oqVar = ((y71) z71Var).a;
                return h(classLoader, oqVar.a, oqVar.b);
            }
            if (!(z71Var instanceof x71)) {
                ka1.a();
                return null;
            }
            cr c3 = ((x71) z71Var).a.h0().c();
            rn1 rn1Var2 = c3 instanceof rn1 ? (rn1) c3 : null;
            if (rn1Var2 != null) {
                return j(rn1Var2);
            }
        }
        return null;
    }

    public static final List l(ArrayList arrayList) {
        List w;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (pa3.F(pa3.A((Annotation) it.next())).getSimpleName().equals("Container")) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Annotation annotation = (Annotation) it2.next();
                        Class F = pa3.F(pa3.A(annotation));
                        if (!F.getSimpleName().equals("Container") || F.getAnnotation(sh2.class) == null) {
                            w = zk2.w(annotation);
                        } else {
                            Object invoke = F.getDeclaredMethod("value", null).invoke(annotation, null);
                            invoke.getClass();
                            w = Arrays.asList((Annotation[]) invoke);
                            w.getClass();
                        }
                        at.W(arrayList2, w);
                    }
                    return arrayList2;
                }
            }
        }
        return arrayList;
    }
}
