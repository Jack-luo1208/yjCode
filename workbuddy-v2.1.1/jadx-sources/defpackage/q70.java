package defpackage;

import android.net.Uri;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class q70 extends p30 {
    public final tf c;
    public final sy2 d;
    public final h10 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q70(lf lfVar, tf tfVar, sy2 sy2Var, h10 h10Var) {
        super(lfVar);
        lfVar.getClass();
        sy2Var.getClass();
        h10Var.getClass();
        this.c = tfVar;
        this.d = sy2Var;
        this.e = h10Var;
    }

    @Override // defpackage.lf
    public final void f(int i, Object obj) {
        ed0 ed0Var = (ed0) obj;
        lf lfVar = this.b;
        tf tfVar = this.c;
        qz1 qz1Var = tfVar.c;
        qz1Var.f(tfVar, "DiskCacheWriteProducer");
        if ((i & 1) == 1 && ed0Var != null && (i & 10) == 0) {
            ed0Var.L();
            if (ed0Var.i != gy0.c) {
                xy0 xy0Var = tfVar.a;
                this.e.getClass();
                Uri uri = xy0Var.b;
                vy0 vy0Var = xy0Var.a;
                ds2 F0 = h10.F0(xy0Var, uri);
                Object obj2 = this.d.get();
                obj2.getClass();
                t70 t70Var = (t70) obj2;
                sk g = wa2.g(xy0Var, t70Var.c(), t70Var.b(), t70Var.a());
                if (g == null) {
                    qz1Var.i(tfVar, "DiskCacheWriteProducer", new n70(jv1.d(vy0Var.ordinal(), "Got no disk cache for CacheChoice: "), 0), null);
                    lfVar.e(i, ed0Var);
                    return;
                }
                int ordinal = vy0Var.ordinal();
                String str = ordinal != 0 ? ordinal != 1 ? null : "default" : "small";
                if (str != null) {
                    tfVar.h("disk_cache_id", str);
                }
                tw2 tw2Var = g.g;
                F0.getClass();
                ed0Var.getClass();
                ir0.d0();
                if (ed0.K(ed0Var)) {
                    synchronized (tw2Var) {
                        aq1.l(Boolean.valueOf(ed0.K(ed0Var)));
                        ed0.j((ed0) ((HashMap) tw2Var.i).put(F0, ed0.b(ed0Var)));
                        tw2Var.B();
                    }
                    ed0 b = ed0.b(ed0Var);
                    try {
                        g.e.execute(new nk(g, F0, b, 0));
                    } catch (Exception e) {
                        wg0.s(e, "Failed to schedule disk-cache write for %s", F0.a);
                        tw2Var.H(F0, ed0Var);
                        ed0.j(b);
                    }
                } else {
                    w82.r("Check failed.");
                }
                qz1Var.b(tfVar, "DiskCacheWriteProducer", null);
                lfVar.e(i, ed0Var);
                return;
            }
        }
        qz1Var.b(tfVar, "DiskCacheWriteProducer", null);
        lfVar.e(i, ed0Var);
    }
}
