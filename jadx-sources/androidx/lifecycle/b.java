package androidx.lifecycle;

import android.os.Looper;
import defpackage.a5;
import defpackage.dp0;
import defpackage.if1;
import defpackage.jv1;
import defpackage.ml2;
import defpackage.nl2;
import defpackage.pl2;
import defpackage.rt1;
import defpackage.sb;
import defpackage.tw2;
import defpackage.vg1;
import defpackage.w82;
import defpackage.wg1;
import defpackage.ya;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class b {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final pl2 b = new pl2();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final a5 j;

    public b() {
        Object obj = k;
        this.f = obj;
        this.j = new a5(16, this);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        sb.M0().f.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        w82.r(jv1.g("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(wg1 wg1Var) {
        if (wg1Var.i) {
            if (!wg1Var.f()) {
                wg1Var.a(false);
                return;
            }
            int i = wg1Var.j;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            wg1Var.j = i2;
            wg1Var.h.s(this.e);
        }
    }

    public final void c(wg1 wg1Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (wg1Var != null) {
                b(wg1Var);
                wg1Var = null;
            } else {
                pl2 pl2Var = this.b;
                pl2Var.getClass();
                nl2 nl2Var = new nl2(pl2Var);
                pl2Var.j.put(nl2Var, Boolean.FALSE);
                while (nl2Var.hasNext()) {
                    b((wg1) ((Map.Entry) nl2Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(dp0 dp0Var, rt1 rt1Var) {
        Object obj;
        a("observe");
        if (dp0Var.W.d == if1.h) {
            return;
        }
        LiveData$LifecycleBoundObserver liveData$LifecycleBoundObserver = new LiveData$LifecycleBoundObserver(this, dp0Var, rt1Var);
        pl2 pl2Var = this.b;
        ml2 c = pl2Var.c(rt1Var);
        if (c != null) {
            obj = c.i;
        } else {
            ml2 ml2Var = new ml2(rt1Var, liveData$LifecycleBoundObserver);
            pl2Var.k++;
            ml2 ml2Var2 = pl2Var.i;
            if (ml2Var2 == null) {
                pl2Var.h = ml2Var;
                pl2Var.i = ml2Var;
            } else {
                ml2Var2.j = ml2Var;
                ml2Var.k = ml2Var2;
                pl2Var.i = ml2Var;
            }
            obj = null;
        }
        wg1 wg1Var = (wg1) obj;
        if (wg1Var != null && !wg1Var.e(dp0Var)) {
            ya.i("Cannot add the same observer with different lifecycles");
        } else {
            if (wg1Var != null) {
                return;
            }
            dp0Var.W.a(liveData$LifecycleBoundObserver);
        }
    }

    public final void e(tw2 tw2Var) {
        Object obj;
        a("observeForever");
        vg1 vg1Var = new vg1(this, tw2Var);
        pl2 pl2Var = this.b;
        ml2 c = pl2Var.c(tw2Var);
        if (c != null) {
            obj = c.i;
        } else {
            ml2 ml2Var = new ml2(tw2Var, vg1Var);
            pl2Var.k++;
            ml2 ml2Var2 = pl2Var.i;
            if (ml2Var2 == null) {
                pl2Var.h = ml2Var;
                pl2Var.i = ml2Var;
            } else {
                ml2Var2.j = ml2Var;
                ml2Var.k = ml2Var2;
                pl2Var.i = ml2Var;
            }
            obj = null;
        }
        wg1 wg1Var = (wg1) obj;
        if (wg1Var instanceof LiveData$LifecycleBoundObserver) {
            ya.i("Cannot add the same observer with different lifecycles");
        } else {
            if (wg1Var != null) {
                return;
            }
            vg1Var.a(true);
        }
    }

    public final void f(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }
}
