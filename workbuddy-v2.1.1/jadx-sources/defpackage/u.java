package defpackage;

import android.app.Application;
import android.graphics.Typeface;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u implements Runnable {
    public final /* synthetic */ int h;
    public Object i;
    public final Object j;

    public u(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.h = 10;
        this.j = swipeDismissBehavior;
        this.i = view;
    }

    public /* synthetic */ u(Object obj, int i, Object obj2) {
        this.h = i;
        this.j = obj;
        this.i = obj2;
    }

    public /* synthetic */ u(Object obj, Object obj2, int i, boolean z) {
        this.h = i;
        this.i = obj;
        this.j = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fm1 fm1Var;
        int i = 0;
        switch (this.h) {
            case 0:
                ((uz) this.i).a((v) this.j);
                return;
            case 1:
                w2 w2Var = (w2) this.i;
                b3 b3Var = (b3) this.j;
                hm1 hm1Var = b3Var.j;
                if (hm1Var != null && (fm1Var = hm1Var.e) != null) {
                    fm1Var.x(hm1Var);
                }
                View view = (View) b3Var.o;
                if (view != null && view.getWindowToken() != null) {
                    if (!w2Var.b()) {
                        if (w2Var.e != null) {
                            w2Var.d(0, 0, false, false);
                        }
                    }
                    b3Var.A = w2Var;
                }
                b3Var.C = null;
                return;
            case 2:
                ((h3) this.i).a = this.j;
                return;
            case 3:
                ((Application) this.i).unregisterActivityLifecycleCallbacks((h3) this.j);
                return;
            case 4:
                Object obj = this.j;
                Object obj2 = this.i;
                try {
                    Method method = i3.d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        i3.e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable th) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
                    return;
                }
            case BinaryTag.DOUBLE /* 5 */:
                mh mhVar = ((eh) this.j).f0;
                if (mhVar.e == null) {
                    mhVar.e = new jh();
                }
                mhVar.e.p0((ih) this.i);
                return;
            case BinaryTag.LIST /* 6 */:
                uz1 uz1Var = (uz1) this.i;
                Typeface typeface = (Typeface) this.j;
                zk2 zk2Var = (zk2) uz1Var.i;
                if (zk2Var != null) {
                    zk2Var.A(typeface);
                    return;
                }
                return;
            case BinaryTag.MAP /* 7 */:
                break;
            case 8:
                ((wm0) this.i).accept(this.j);
                return;
            case 9:
                ((sn) this.j).E((kf0) this.i, Unit.INSTANCE);
                return;
            case 10:
                xc3 xc3Var = ((SwipeDismissBehavior) this.j).a;
                if (xc3Var == null || !xc3Var.g()) {
                    return;
                }
                ((View) this.i).postOnAnimation(this);
                return;
            case 11:
                uz1 uz1Var2 = (uz1) this.i;
                j13 j13Var = (j13) uz1Var2.i;
                try {
                    if (j13Var.g(((Callable) this.j).call())) {
                        return;
                    } else {
                        throw new IllegalStateException("Cannot set the result of a completed task.");
                    }
                } catch (CancellationException unused) {
                    if (j13Var.f()) {
                        return;
                    }
                    w82.r("Cannot cancel a completed task.");
                    return;
                } catch (Exception e2) {
                    uz1Var2.o(e2);
                    return;
                }
            default:
                d33 d33Var = ((c33) this.j).c;
                Pair pair = (Pair) this.i;
                lf lfVar = (lf) pair.first;
                tf tfVar = (tf) pair.second;
                tfVar.c.b(tfVar, "ThrottlingProducer", null);
                d33Var.a.b(new c33(d33Var, lfVar), tfVar);
                return;
        }
        while (true) {
            try {
                ((Runnable) this.i).run();
            } catch (Throwable th2) {
                bq1.B(xc0.h, th2);
            }
            Runnable y = ((qf1) this.j).y();
            if (y == null) {
                return;
            }
            try {
                this.i = y;
                i++;
                if (i >= 16) {
                    qf1 qf1Var = (qf1) this.j;
                    if (ij.a0(qf1Var.i, qf1Var)) {
                        qf1 qf1Var2 = (qf1) this.j;
                        ij.Z(qf1Var2.i, qf1Var2, this);
                        return;
                    }
                }
            } catch (Throwable th3) {
                qf1 qf1Var3 = (qf1) this.j;
                synchronized (qf1Var3.m) {
                    qf1.n.decrementAndGet(qf1Var3);
                    throw th3;
                }
            }
        }
    }
}
