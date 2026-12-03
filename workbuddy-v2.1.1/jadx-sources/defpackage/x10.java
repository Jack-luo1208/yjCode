package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class x10 implements ey0 {
    public final ey0 a;
    public final qx1 b;
    public final w10 c = new w10(this);
    public final HashMap d;

    public x10(aj3 aj3Var, qx1 qx1Var, HashMap hashMap) {
        this.a = aj3Var;
        this.b = qx1Var;
        this.d = hashMap;
    }

    @Override // defpackage.ey0
    public final hs a(ed0 ed0Var, int i, hz0 hz0Var, dy0 dy0Var) {
        InputStream r;
        dy0Var.getClass();
        ed0Var.L();
        gy0 gy0Var = ed0Var.i;
        if ((gy0Var == null || gy0Var == gy0.c) && (r = ed0Var.r()) != null) {
            Lazy lazy = hy0.d;
            try {
                gy0Var = zk2.p(r);
                ed0Var.i = gy0Var;
            } catch (IOException e) {
                zk2.B(e);
                throw null;
            }
        }
        ey0 ey0Var = (ey0) this.d.get(gy0Var);
        return ey0Var != null ? ey0Var.a(ed0Var, i, hz0Var, dy0Var) : this.c.a(ed0Var, i, hz0Var, dy0Var);
    }

    public final k10 b(ed0 ed0Var, dy0 dy0Var) {
        j10 c = this.b.c(ed0Var, dy0Var.a);
        try {
            c.getClass();
            hz0 hz0Var = hz0.d;
            ed0Var.L();
            int i = ed0Var.j;
            ed0Var.L();
            int i2 = ed0Var.k;
            int i3 = k10.p;
            k10 k10Var = new k10(c, hz0Var, i, i2);
            Boolean bool = Boolean.FALSE;
            if (kf.j.contains("is_rounded")) {
                k10Var.h.put("is_rounded", bool);
            }
            c.close();
            return k10Var;
        } catch (Throwable th) {
            j10.n(c);
            throw th;
        }
    }
}
