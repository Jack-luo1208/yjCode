package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class gd2 implements yc1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ id2 i;

    public /* synthetic */ gd2(id2 id2Var, int i) {
        this.h = i;
        this.i = id2Var;
    }

    private final void a(gp1 gp1Var, Object obj) {
    }

    private final void b(gp1 gp1Var, oq oqVar) {
    }

    private final void c(gp1 gp1Var, oq oqVar) {
    }

    private final void d(gp1 gp1Var, oq oqVar) {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void k() {
    }

    private final void m(gp1 gp1Var, lq lqVar, gp1 gp1Var2) {
    }

    private final void o(gp1 gp1Var, lq lqVar, gp1 gp1Var2) {
    }

    private final void p(gp1 gp1Var, lq lqVar, gp1 gp1Var2) {
    }

    @Override // defpackage.yc1
    public final void g() {
        int i = this.h;
    }

    @Override // defpackage.yc1
    public final void h(gp1 gp1Var, oq oqVar) {
        int i = this.h;
    }

    @Override // defpackage.yc1
    public final zc1 i(gp1 gp1Var) {
        int i = 0;
        int i2 = 1;
        switch (this.h) {
            case 0:
                String b = gp1Var.b();
                if ("d1".equals(b)) {
                    return new fd2(this, i);
                }
                if ("d2".equals(b)) {
                    return new fd2(this, i2);
                }
                return null;
            case 1:
                if ("b".equals(gp1Var.b())) {
                    return new fd2(this, 2);
                }
                return null;
            default:
                String b2 = gp1Var.b();
                if ("data".equals(b2) || "filePartClassNames".equals(b2)) {
                    return new hd2(this, i);
                }
                if ("strings".equals(b2)) {
                    return new hd2(this, i2);
                }
                return null;
        }
    }

    @Override // defpackage.yc1
    public final void j(gp1 gp1Var, lq lqVar, gp1 gp1Var2) {
        int i = this.h;
    }

    @Override // defpackage.yc1
    public final void l(gp1 gp1Var, Object obj) {
        int i = this.h;
        id2 id2Var = this.i;
        switch (i) {
            case 0:
                String b = gp1Var.b();
                if (!"k".equals(b)) {
                    if (!"mv".equals(b)) {
                        if (!"xs".equals(b)) {
                            if (!"xi".equals(b)) {
                                "pn".equals(b);
                                break;
                            } else if (obj instanceof Integer) {
                                id2Var.j = ((Integer) obj).intValue();
                                break;
                            }
                        } else if (obj instanceof String) {
                            String str = (String) obj;
                            if (!str.isEmpty()) {
                                id2Var.i = str;
                                break;
                            }
                        }
                    } else if (obj instanceof int[]) {
                        id2Var.h = (int[]) obj;
                        break;
                    }
                } else if (obj instanceof Integer) {
                    wc1.i.getClass();
                    wc1 wc1Var = (wc1) wc1.j.get((Integer) obj);
                    if (wc1Var == null) {
                        wc1Var = wc1.UNKNOWN;
                    }
                    id2Var.n = wc1Var;
                    break;
                }
                break;
            case 1:
                break;
            default:
                String b2 = gp1Var.b();
                if (!"version".equals(b2)) {
                    if ("multifileClassName".equals(b2)) {
                        id2Var.i = obj instanceof String ? (String) obj : null;
                        break;
                    }
                } else if (obj instanceof int[]) {
                    id2Var.h = (int[]) obj;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.yc1
    public final yc1 n(lq lqVar, gp1 gp1Var) {
        switch (this.h) {
        }
        return null;
    }
}
