package defpackage;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class wv1 {
    public static final rv1 a;
    public static final rv1 b;
    public static final rv1 c;
    public static final rv1 d;
    public static final rv1 e;
    public static final rv1 f;
    public static final rv1 g;
    public static final rv1 h;
    public static final rv1 i;
    public static final rv1 j;
    public static final rv1 k;
    public static final rv1 l;
    public static final jo0 m;
    public static final jo0 n;
    public static final jo0 o;
    public static final jo0 p;

    static {
        Class cls = Integer.TYPE;
        a = new rv1(new oc0(cls), false, null);
        b = new rv1(new oc0(cls), true, null);
        Class cls2 = Long.TYPE;
        c = new rv1(new oc0(cls2), false, null);
        d = new rv1(new oc0(cls2), true, null);
        Class cls3 = Float.TYPE;
        e = new rv1(new oc0(cls3), false, null);
        f = new rv1(new oc0(cls3), true, null);
        Short.TYPE.getClass();
        Class cls4 = Double.TYPE;
        g = new rv1(new oc0(cls4), false, null);
        h = new rv1(new oc0(cls4), true, null);
        i = new rv1(new oc0(String.class), false, null);
        j = new rv1(new oc0(String.class), true, null);
        Class cls5 = Boolean.TYPE;
        k = new rv1(new oc0(cls5), false, null);
        l = new rv1(new oc0(cls5), true, null);
        m = am.a(new xp(16));
        n = am.a(new xp(17));
        o = am.a(new xp(18));
        p = am.a(new xp(19));
    }

    public static final rv1 a(Class cls, boolean z, mv1 mv1Var) {
        Object putIfAbsent;
        if (mv1Var == null) {
            return z ? (rv1) n.t(cls) : (rv1) m.t(cls);
        }
        uv1 uv1Var = new uv1(z, mv1Var);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) o.t(cls);
        Object obj = concurrentHashMap.get(uv1Var);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(uv1Var, (obj = new rv1(new oc0(cls), z, mv1Var)))) != null) {
            obj = putIfAbsent;
        }
        return (rv1) obj;
    }

    public static final qv1 b(Class cls, boolean z, List list) {
        Object putIfAbsent;
        list.getClass();
        vv1 vv1Var = new vv1(z, list);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) p.t(cls);
        Object obj = concurrentHashMap.get(vv1Var);
        if (obj == null && (putIfAbsent = concurrentHashMap.putIfAbsent(vv1Var, (obj = new qv1(new oc0(cls), z, list)))) != null) {
            obj = putIfAbsent;
        }
        return (qv1) obj;
    }
}
