package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class n50 implements Function1 {
    public final /* synthetic */ int h;
    public final p50 i;

    public /* synthetic */ n50(p50 p50Var, int i) {
        this.h = i;
        this.i = p50Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u40 u40Var;
        ib a;
        int i = this.h;
        Collection<g22> collection = zc0.h;
        int i2 = 1;
        p50 p50Var = this.i;
        switch (i) {
            case 0:
                gp1 gp1Var = (gp1) obj;
                gp1Var.getClass();
                LinkedHashMap linkedHashMap = p50Var.a;
                q61 q61Var = y12.G;
                q61Var.getClass();
                q50 q50Var = p50Var.i;
                byte[] bArr = (byte[]) linkedHashMap.get(gp1Var);
                if (bArr != null) {
                    c1 c1Var = new c1(q61Var, new ByteArrayInputStream(bArr), q50Var, i2);
                    collection = bq2.U(new dv(new ta0(c1Var, new q(15, c1Var), 2)));
                }
                ArrayList arrayList = new ArrayList(collection.size());
                for (y12 y12Var : collection) {
                    nl1 nl1Var = (nl1) q50Var.b.i;
                    y12Var.getClass();
                    t50 e = nl1Var.e(y12Var);
                    if (!q50Var.r(e)) {
                        e = null;
                    }
                    if (e != null) {
                        arrayList.add(e);
                    }
                }
                q50Var.j(gp1Var, arrayList);
                return wa2.h(arrayList);
            case 1:
                gp1 gp1Var2 = (gp1) obj;
                gp1Var2.getClass();
                LinkedHashMap linkedHashMap2 = p50Var.b;
                q61 q61Var2 = g22.K;
                q61Var2.getClass();
                q50 q50Var2 = p50Var.i;
                byte[] bArr2 = (byte[]) linkedHashMap2.get(gp1Var2);
                if (bArr2 != null) {
                    c1 c1Var2 = new c1(q61Var2, new ByteArrayInputStream(bArr2), q50Var2, i2);
                    collection = bq2.U(new dv(new ta0(c1Var2, new q(15, c1Var2), 2)));
                }
                ArrayList arrayList2 = new ArrayList(collection.size());
                for (g22 g22Var : collection) {
                    nl1 nl1Var2 = (nl1) q50Var2.b.i;
                    g22Var.getClass();
                    arrayList2.add(nl1Var2.f(g22Var, false));
                }
                q50Var2.k(gp1Var2, arrayList2);
                return wa2.h(arrayList2);
            default:
                gp1 gp1Var3 = (gp1) obj;
                gp1Var3.getClass();
                ib ibVar = p50Var.i.b;
                byte[] bArr3 = (byte[]) p50Var.c.get(gp1Var3);
                if (bArr3 == null) {
                    return null;
                }
                s22 s22Var = (s22) s22.x.a(new ByteArrayInputStream(bArr3), ((w40) ibVar.a).p);
                if (s22Var == null) {
                    return null;
                }
                nl1 nl1Var3 = (nl1) ibVar.i;
                ib ibVar2 = nl1Var3.a;
                hp1 hp1Var = (hp1) ibVar2.b;
                vn0 vn0Var = (vn0) ibVar2.d;
                List<f12> list = s22Var.r;
                list.getClass();
                ArrayList arrayList3 = new ArrayList(ws.T(list));
                for (f12 f12Var : list) {
                    m9 m9Var = nl1Var3.b;
                    f12Var.getClass();
                    arrayList3.add(m9Var.t(f12Var, hp1Var));
                }
                w6 y6Var = arrayList3.isEmpty() ? js1.j : new y6(0, arrayList3);
                e32 e32Var = (e32) ul0.d.c(s22Var.k);
                switch (e32Var == null ? -1 : j32.b[e32Var.ordinal()]) {
                    case 1:
                        u40Var = v40.d;
                        u40Var.getClass();
                        break;
                    case 2:
                        u40Var = v40.a;
                        u40Var.getClass();
                        break;
                    case 3:
                        u40Var = v40.b;
                        u40Var.getClass();
                        break;
                    case 4:
                        u40Var = v40.c;
                        u40Var.getClass();
                        break;
                    case BinaryTag.DOUBLE /* 5 */:
                        u40Var = v40.e;
                        u40Var.getClass();
                        break;
                    case BinaryTag.LIST /* 6 */:
                        u40Var = v40.f;
                        u40Var.getClass();
                        break;
                    default:
                        u40Var = v40.a;
                        u40Var.getClass();
                        break;
                }
                u50 u50Var = new u50(((w40) ibVar2.a).a, (k00) ibVar2.c, y6Var, fr0.r(hp1Var, s22Var.l), u40Var, s22Var, (hp1) ibVar2.b, vn0Var, (zb3) ibVar2.e, (i50) ibVar2.g);
                List list2 = s22Var.m;
                list2.getClass();
                a = ibVar2.a(u50Var, list2, (hp1) ibVar2.b, (vn0) ibVar2.d, (zb3) ibVar2.e, (tg) ibVar2.f);
                g43 g43Var = (g43) a.h;
                u50Var.L0(us.G0(((Map) g43Var.o).values()), g43Var.d(f73.i0(s22Var, vn0Var), false), g43Var.d(f73.x(s22Var, vn0Var), false));
                return u50Var;
        }
    }
}
