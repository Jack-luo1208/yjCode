package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class t70 {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public t70(final u70 u70Var) {
        final int i = 1;
        r70 r70Var = new r70(u70Var, 1);
        xe1 xe1Var = xe1.h;
        this.a = n20.N(xe1Var, r70Var);
        final int i2 = 0;
        this.b = n20.N(xe1Var, new jr0(this) { // from class: s70
            public final /* synthetic */ t70 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                int i3 = i2;
                u70 u70Var2 = u70Var;
                t70 t70Var = this.i;
                switch (i3) {
                    case 0:
                        e80 e80Var = (e80) t70Var.a.getValue();
                        fy1 fy1Var = u70Var2.b;
                        jp0 b = fy1Var.b(0);
                        ky1 ky1Var = (ky1) fy1Var.g.getValue();
                        ExecutorService executorService = (ExecutorService) u70Var2.c.i;
                        return new sk(e80Var, b, ky1Var, executorService, executorService, u70Var2.d);
                    case 1:
                        e80 e80Var2 = (e80) t70Var.c.getValue();
                        fy1 fy1Var2 = u70Var2.b;
                        jp0 b2 = fy1Var2.b(0);
                        ky1 ky1Var2 = (ky1) fy1Var2.g.getValue();
                        ExecutorService executorService2 = (ExecutorService) u70Var2.c.i;
                        return new sk(e80Var2, b2, ky1Var2, executorService2, executorService2, u70Var2.d);
                    default:
                        fy1 fy1Var3 = u70Var2.b;
                        Map map = (Map) t70Var.e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            e80 e80Var3 = (e80) entry.getValue();
                            jp0 b3 = fy1Var3.b(0);
                            ky1 ky1Var3 = (ky1) fy1Var3.g.getValue();
                            ExecutorService executorService3 = (ExecutorService) u70Var2.c.i;
                            linkedHashMap.put(key, new sk(e80Var3, b3, ky1Var3, executorService3, executorService3, u70Var2.d));
                        }
                        return new gz0(linkedHashMap);
                }
            }
        });
        final int i3 = 2;
        this.c = n20.N(xe1Var, new r70(u70Var, 2));
        this.d = n20.N(xe1Var, new jr0(this) { // from class: s70
            public final /* synthetic */ t70 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                int i32 = i;
                u70 u70Var2 = u70Var;
                t70 t70Var = this.i;
                switch (i32) {
                    case 0:
                        e80 e80Var = (e80) t70Var.a.getValue();
                        fy1 fy1Var = u70Var2.b;
                        jp0 b = fy1Var.b(0);
                        ky1 ky1Var = (ky1) fy1Var.g.getValue();
                        ExecutorService executorService = (ExecutorService) u70Var2.c.i;
                        return new sk(e80Var, b, ky1Var, executorService, executorService, u70Var2.d);
                    case 1:
                        e80 e80Var2 = (e80) t70Var.c.getValue();
                        fy1 fy1Var2 = u70Var2.b;
                        jp0 b2 = fy1Var2.b(0);
                        ky1 ky1Var2 = (ky1) fy1Var2.g.getValue();
                        ExecutorService executorService2 = (ExecutorService) u70Var2.c.i;
                        return new sk(e80Var2, b2, ky1Var2, executorService2, executorService2, u70Var2.d);
                    default:
                        fy1 fy1Var3 = u70Var2.b;
                        Map map = (Map) t70Var.e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            e80 e80Var3 = (e80) entry.getValue();
                            jp0 b3 = fy1Var3.b(0);
                            ky1 ky1Var3 = (ky1) fy1Var3.g.getValue();
                            ExecutorService executorService3 = (ExecutorService) u70Var2.c.i;
                            linkedHashMap.put(key, new sk(e80Var3, b3, ky1Var3, executorService3, executorService3, u70Var2.d));
                        }
                        return new gz0(linkedHashMap);
                }
            }
        });
        this.e = n20.N(xe1Var, new s5(u70Var, this));
        this.f = n20.N(xe1Var, new jr0(this) { // from class: s70
            public final /* synthetic */ t70 i;

            {
                this.i = this;
            }

            @Override // defpackage.jr0
            public final Object invoke() {
                int i32 = i3;
                u70 u70Var2 = u70Var;
                t70 t70Var = this.i;
                switch (i32) {
                    case 0:
                        e80 e80Var = (e80) t70Var.a.getValue();
                        fy1 fy1Var = u70Var2.b;
                        jp0 b = fy1Var.b(0);
                        ky1 ky1Var = (ky1) fy1Var.g.getValue();
                        ExecutorService executorService = (ExecutorService) u70Var2.c.i;
                        return new sk(e80Var, b, ky1Var, executorService, executorService, u70Var2.d);
                    case 1:
                        e80 e80Var2 = (e80) t70Var.c.getValue();
                        fy1 fy1Var2 = u70Var2.b;
                        jp0 b2 = fy1Var2.b(0);
                        ky1 ky1Var2 = (ky1) fy1Var2.g.getValue();
                        ExecutorService executorService2 = (ExecutorService) u70Var2.c.i;
                        return new sk(e80Var2, b2, ky1Var2, executorService2, executorService2, u70Var2.d);
                    default:
                        fy1 fy1Var3 = u70Var2.b;
                        Map map = (Map) t70Var.e.getValue();
                        LinkedHashMap linkedHashMap = new LinkedHashMap(uj1.j0(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            e80 e80Var3 = (e80) entry.getValue();
                            jp0 b3 = fy1Var3.b(0);
                            ky1 ky1Var3 = (ky1) fy1Var3.g.getValue();
                            ExecutorService executorService3 = (ExecutorService) u70Var2.c.i;
                            linkedHashMap.put(key, new sk(e80Var3, b3, ky1Var3, executorService3, executorService3, u70Var2.d));
                        }
                        return new gz0(linkedHashMap);
                }
            }
        });
    }

    public final gz0 a() {
        Object value = this.f.getValue();
        value.getClass();
        return (gz0) value;
    }

    public final sk b() {
        return (sk) this.b.getValue();
    }

    public final sk c() {
        return (sk) this.d.getValue();
    }
}
