package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class e72 {
    public final Activity a;
    public va2 b;
    public final Bundle c;
    public final is2 d;
    public final y92 e;
    public final e82 f;
    public vb2 g;

    public e72(Activity activity, e82 e82Var, Bundle bundle) {
        activity.getClass();
        this.a = activity;
        this.c = bundle;
        this.d = new is2();
        this.f = e82Var;
    }

    public e72(Activity activity, y92 y92Var, Bundle bundle) {
        activity.getClass();
        this.a = activity;
        this.c = bundle;
        this.d = new is2();
        this.e = y92Var;
    }

    public va2 a() {
        va2 va2Var = new va2(this.a);
        va2Var.setIsFabric(true);
        return va2Var;
    }

    public final k60 b() {
        if (ir0.d.enableBridgelessArchitecture()) {
            e82 e82Var = this.f;
            if ((e82Var != null ? ((ReactHostImpl) e82Var).f : null) != null) {
                if (e82Var != null) {
                    return ((ReactHostImpl) e82Var).f;
                }
                return null;
            }
        }
        y92 y92Var = this.e;
        if (y92Var != null && y92Var.c()) {
            y92Var.a();
            return y92Var.a().g;
        }
        return null;
    }

    public final void c(String str) {
        Bundle bundle = this.c;
        str.getClass();
        v92 v92Var = ir0.d;
        int i = 1;
        if (!v92Var.enableBridgelessArchitecture()) {
            if (this.b != null) {
                w82.r("Cannot loadApp while app is already running.");
                return;
            }
            va2 a = a();
            this.b = a;
            y92 y92Var = this.e;
            if (y92Var != null) {
                i92 a2 = y92Var.a();
                Trace.beginSection(f00.p0("startReactApplication"));
                try {
                    UiThreadUtil.assertOnUiThread();
                    f73.h(a.h == null, "This root view has already been attached to a catalyst instance manager");
                    a.h = a2;
                    a.i = str;
                    a.j = bundle;
                    wg0.a(i92.s, "ReactInstanceManager.createReactContextInBackground()");
                    UiThreadUtil.assertOnUiThread();
                    if (!a2.n) {
                        a2.n = true;
                        a2.c();
                    }
                    if (v92Var.enableEagerRootViewAttachment()) {
                        if (!a.p) {
                            DisplayMetrics displayMetrics = a.getContext().getResources().getDisplayMetrics();
                            a.q = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
                            a.r = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
                        }
                        a.c();
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            }
            return;
        }
        e82 e82Var = this.f;
        if (this.g == null && e82Var != null) {
            Activity activity = this.a;
            ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
            activity.getClass();
            wb2 wb2Var = new wb2(activity, str, bundle);
            xb2 xb2Var = new xb2(activity, wb2Var);
            xb2Var.setShouldLogContentAppeared(true);
            AtomicReference atomicReference = wb2Var.c;
            while (true) {
                if (!atomicReference.compareAndSet(null, xb2Var)) {
                    if (atomicReference.get() != null) {
                        w82.r("Trying to call ReactSurface.attachView(), but the view is already attached.");
                        break;
                    }
                } else {
                    Context context = xb2Var.getContext();
                    context.getClass();
                    wb2Var.b = context;
                    break;
                }
            }
            reactHostImpl.getClass();
            if (reactHostImpl instanceof ReactHostImpl) {
                AtomicReference atomicReference2 = wb2Var.d;
                while (true) {
                    if (!atomicReference2.compareAndSet(null, reactHostImpl)) {
                        if (atomicReference2.get() != null) {
                            w82.r("This surface is already attached to a host!");
                            break;
                        }
                    } else {
                        break;
                    }
                }
            } else {
                ya.i("ReactSurfaceImpl.attach can only attach to ReactHostImpl.");
            }
            this.g = wb2Var;
        }
        vb2 vb2Var = this.g;
        if (vb2Var != null) {
            wb2 wb2Var2 = (wb2) vb2Var;
            if (wb2Var2.c.get() == null) {
                g13 g13Var = g13.g;
                ms1.o(new IllegalStateException("Trying to call ReactSurface.start(), but view is not created."));
                return;
            }
            ReactHostImpl a3 = wb2Var2.a();
            if (a3 == null) {
                g13 g13Var2 = g13.g;
                ms1.o(new IllegalStateException("Trying to call ReactSurface.start(), but no ReactHost is attached."));
                return;
            }
            String g = st2.g("startSurface(surfaceId = ", wb2Var2.a.getSurfaceId(), ")");
            a3.n.f(g, "Schedule");
            a3.n.f("attachSurface(surfaceId = " + wb2Var2.a.getSurfaceId() + ")", null);
            synchronized (a3.h) {
                a3.h.add(wb2Var2);
            }
            Executor executor = a3.d;
            r82 r82Var = new r82(a3, g, wb2Var2, i);
            g13 g13Var3 = g13.g;
            ms1.l(new qk(i, a3), executor).g(new f82(a3, g, r82Var, i), executor);
        }
    }

    public final void d() {
        k60 b = b();
        if (b == null) {
            return;
        }
        if (!(b instanceof jh2)) {
            b.n();
            return;
        }
        if (!ir0.d.enableBridgelessArchitecture()) {
            UiThreadUtil.runOnUiThread(new ek1(10, this));
            return;
        }
        e82 e82Var = this.f;
        if (e82Var != null) {
            ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
            g13 g13Var = g13.g;
            ms1.l(new pk(reactHostImpl, 1, "ReactDelegate.reload()"), reactHostImpl.d);
        }
    }
}
