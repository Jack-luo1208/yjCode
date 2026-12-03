package defpackage;

import java.io.ByteArrayInputStream;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ch2 extends bh2 {
    public static i81 j(qm qmVar) {
        e81 owner = qmVar.getOwner();
        return owner instanceof i81 ? (i81) owner : wc0.i;
    }

    @Override // defpackage.bh2
    public final k81 a(qs0 qs0Var) {
        i81 j = j(qs0Var);
        String name = qs0Var.getName();
        String signature = qs0Var.getSignature();
        Object boundReceiver = qs0Var.getBoundReceiver();
        name.getClass();
        signature.getClass();
        return new m81(j, name, signature, null, boundReceiver);
    }

    @Override // defpackage.bh2
    public final p71 b(Class cls) {
        return hm.a(cls);
    }

    @Override // defpackage.bh2
    public final e81 c(Class cls) {
        m9 m9Var = hm.a;
        cls.getClass();
        return (e81) hm.b.x(cls);
    }

    @Override // defpackage.bh2
    public final s81 d(cp1 cp1Var) {
        return new u81(j(cp1Var), cp1Var.getName(), cp1Var.getSignature(), cp1Var.getBoundReceiver());
    }

    @Override // defpackage.bh2
    public final k91 e(th1 th1Var) {
        return new n91(j(th1Var), th1Var.getName(), th1Var.getSignature(), th1Var.getBoundReceiver());
    }

    @Override // defpackage.bh2
    public final o91 f(v02 v02Var) {
        return new r91(j(v02Var), v02Var.getName(), v02Var.getSignature(), v02Var.getBoundReceiver());
    }

    @Override // defpackage.bh2
    public final String g(gs0 gs0Var) {
        m81 b;
        Metadata metadata = (Metadata) gs0Var.getClass().getAnnotation(Metadata.class);
        m81 m81Var = null;
        if (metadata != null) {
            String[] d1 = metadata.d1();
            if (d1.length == 0) {
                d1 = null;
            }
            if (d1 != null) {
                String[] d2 = metadata.d2();
                pg0 pg0Var = c71.a;
                d2.getClass();
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(nh.a(d1));
                pg0 pg0Var2 = c71.a;
                h61 g = c71.g(byteArrayInputStream, d2);
                pg0 pg0Var3 = c71.a;
                q61 q61Var = y12.G;
                q61Var.getClass();
                ls lsVar = new ls(byteArrayInputStream);
                j0 j0Var = (j0) q61Var.b(lsVar, pg0Var3);
                try {
                    lsVar.a(0);
                    if (!j0Var.b()) {
                        j21 j21Var = new j21(new qf().getMessage());
                        j21Var.h = j0Var;
                        throw j21Var;
                    }
                    y12 y12Var = (y12) j0Var;
                    kn1 kn1Var = new kn1(metadata.mv(), (metadata.xi() & 8) != 0);
                    Class<?> cls = gs0Var.getClass();
                    w22 w22Var = y12Var.x;
                    w22Var.getClass();
                    m81Var = new m81(wc0.i, (gs2) ma3.f(cls, y12Var, g, new vn0(w22Var), kn1Var, yg2.h));
                } catch (j21 e) {
                    e.h = j0Var;
                    throw e;
                }
            }
        }
        if (m81Var == null || (b = ma3.b(m81Var)) == null) {
            return super.g(gs0Var);
        }
        m40 m40Var = dh2.a;
        ms0 r = b.r();
        StringBuilder sb = new StringBuilder();
        dh2.a(r, sb);
        List f0 = r.f0();
        f0.getClass();
        us.n0(f0, sb, ", ", "(", ")", cb1.z, 48);
        sb.append(" -> ");
        ed1 returnType = r.getReturnType();
        returnType.getClass();
        sb.append(dh2.a.W(returnType));
        return sb.toString();
    }

    @Override // defpackage.bh2
    public final String h(md1 md1Var) {
        return g(md1Var);
    }

    @Override // defpackage.bh2
    public final da1 i(p71 p71Var, List list, boolean z) {
        if (!(p71Var instanceof wp)) {
            return ir0.s(p71Var, list, z, Collections.EMPTY_LIST);
        }
        Class a = ((wp) p71Var).a();
        m9 m9Var = hm.a;
        a.getClass();
        list.getClass();
        if (list.isEmpty()) {
            return z ? (da1) hm.d.x(a) : (da1) hm.c.x(a);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) hm.e.x(a);
        Pair pair = new Pair(list, Boolean.valueOf(z));
        Object obj = concurrentHashMap.get(pair);
        if (obj == null) {
            fa1 s = ir0.s(hm.a(a), list, z, zc0.h);
            Object putIfAbsent = concurrentHashMap.putIfAbsent(pair, s);
            obj = putIfAbsent == null ? s : putIfAbsent;
        }
        return (da1) obj;
    }
}
