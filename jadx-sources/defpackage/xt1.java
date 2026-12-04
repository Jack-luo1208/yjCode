package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class xt1 extends n20 {
    public final vt1 k;
    public final ExecutorService l;
    public final bm m;

    public xt1(vt1 vt1Var) {
        ExecutorService a = vt1Var.h.a();
        this.k = vt1Var;
        this.l = a;
        this.m = new bm(false, true, -1, -1, false, false, false, -1, -1, false, false, false, null);
    }

    public static final void p0(xt1 xt1Var, km kmVar, Exception exc, jp0 jp0Var) {
        if (((vd2) kmVar).s) {
            jp0Var.T0();
        } else {
            jp0Var.U0(exc);
        }
    }

    @Override // defpackage.n20
    public final Map F(ph0 ph0Var, int i) {
        wt1 wt1Var = (wt1) ph0Var;
        wt1Var.getClass();
        return tj1.n0(new Pair("queue_time", String.valueOf(wt1Var.g - wt1Var.f)), new Pair("fetch_time", String.valueOf(wt1Var.h - wt1Var.g)), new Pair("total_time", String.valueOf(wt1Var.h - wt1Var.f)), new Pair("image_size", String.valueOf(i)));
    }

    @Override // defpackage.n20
    public final void U(ph0 ph0Var) {
        wt1 wt1Var = (wt1) ph0Var;
        wt1Var.getClass();
        wt1Var.h = SystemClock.elapsedRealtime();
    }

    @Override // defpackage.n20
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public void C(wt1 wt1Var, jp0 jp0Var) {
        wt1Var.getClass();
        wt1Var.f = SystemClock.elapsedRealtime();
        tf tfVar = wt1Var.b;
        Uri uri = tfVar.a.b;
        uri.getClass();
        try {
            i30 i30Var = new i30(3);
            i30Var.q(uri.toString());
            i30Var.k("GET", null);
            bm bmVar = this.m;
            if (bmVar != null) {
                String bmVar2 = bmVar.toString();
                if (bmVar2.length() == 0) {
                    ((wu0) i30Var.b).h("Cache-Control");
                } else {
                    i30Var.j("Cache-Control", bmVar2);
                }
            }
            ql qlVar = tfVar.a.j;
            if (qlVar != null) {
                qz2 qz2Var = ql.c;
                i30Var.a("Range", String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{jj1.k(qlVar.a), jj1.k(qlVar.b)}, 2)));
            }
            r0(wt1Var, jp0Var, i30Var.b());
        } catch (Exception e) {
            jp0Var.U0(e);
        }
    }

    public final void r0(wt1 wt1Var, jp0 jp0Var, c9 c9Var) {
        wt1Var.getClass();
        vt1 vt1Var = this.k;
        vt1Var.getClass();
        vd2 vd2Var = new vd2(vt1Var, c9Var, false);
        wt1Var.b.a(new tw0(vd2Var, 2, this));
        vd2Var.e(new rz(wt1Var, this, jp0Var, 25));
    }

    @Override // defpackage.n20
    public final ph0 v(lf lfVar, tf tfVar) {
        lfVar.getClass();
        tfVar.getClass();
        return new wt1(lfVar, tfVar);
    }
}
