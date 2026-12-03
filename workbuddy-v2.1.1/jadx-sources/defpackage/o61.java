package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o61 extends n20 {
    public final r02 k;
    public final g22 l;
    public final v61 m;
    public final hp1 n;
    public final vn0 o;
    public final String p;

    public o61(r02 r02Var, g22 g22Var, v61 v61Var, hp1 hp1Var, vn0 vn0Var) {
        String str;
        String sb;
        g22Var.getClass();
        hp1Var.getClass();
        vn0Var.getClass();
        this.k = r02Var;
        this.l = g22Var;
        this.m = v61Var;
        this.n = hp1Var;
        this.o = vn0Var;
        if (v61Var.i()) {
            sb = hp1Var.getString(v61Var.l.j).concat(hp1Var.getString(v61Var.l.k));
        } else {
            pg0 pg0Var = c71.a;
            e61 b = c71.b(g22Var, hp1Var, vn0Var, true);
            if (b == null) {
                ka1.e("No field signature for property: ", r02Var);
                throw null;
            }
            String str2 = b.p;
            String str3 = b.q;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(h51.a(str2));
            k00 i = r02Var.i();
            i.getClass();
            if (a21.h(r02Var.getVisibility(), v40.d) && (i instanceof g50)) {
                i12 i12Var = ((g50) i).l;
                it0 it0Var = b71.i;
                it0Var.getClass();
                Integer num = (Integer) zk2.m(i12Var, it0Var);
                String replaceAll = ip1.a.h.matcher(num != null ? hp1Var.getString(num.intValue()) : "main").replaceAll("_");
                replaceAll.getClass();
                str = "$".concat(replaceAll);
            } else {
                if (a21.h(r02Var.getVisibility(), v40.a) && (i instanceof zv1)) {
                    i50 i50Var = ((s50) r02Var).L;
                    if (i50Var instanceof i61) {
                        i61 i61Var = (i61) i50Var;
                        if (i61Var.i != null) {
                            StringBuilder sb3 = new StringBuilder("$");
                            String d = i61Var.h.d();
                            d.getClass();
                            sb3.append(gp1.e(yx2.b1(d, '/')).b());
                            str = sb3.toString();
                        }
                    }
                }
                str = "";
            }
            sb2.append(str);
            sb2.append("()");
            sb2.append(str3);
            sb = sb2.toString();
        }
        this.p = sb;
    }

    @Override // defpackage.n20
    public final String e() {
        return this.p;
    }
}
