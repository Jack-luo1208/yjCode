package defpackage;

import android.app.Activity;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import com.swmansion.rnscreens.ScreenFragment;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class b41 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ Object j;

    public /* synthetic */ b41(Object obj, boolean z, int i) {
        this.h = i;
        this.j = obj;
        this.i = z;
    }

    public /* synthetic */ b41(boolean z, Object obj, int i) {
        this.h = i;
        this.i = z;
        this.j = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                JavaTimerManager javaTimerManager = (JavaTimerManager) this.j;
                boolean z = this.i;
                synchronized (javaTimerManager.m) {
                    boolean z2 = javaTimerManager.u;
                    try {
                        if (z) {
                            if (!z2) {
                                javaTimerManager.j.b(u62.l, javaTimerManager.r);
                                javaTimerManager.u = true;
                            }
                        } else if (z2) {
                            javaTimerManager.j.d(u62.l, javaTimerManager.r);
                            javaTimerManager.u = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
                return;
            case 1:
                uz1 uz1Var = (uz1) this.j;
                boolean z3 = this.i;
                i92 i92Var = (i92) uz1Var.i;
                jh2 jh2Var = i92Var.g;
                if (z3) {
                    jh2Var.getClass();
                    return;
                }
                jh2Var.getClass();
                wg0.a(i92.s, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()");
                d72.a.getClass();
                JavaScriptExecutorFactory javaScriptExecutorFactory = i92Var.d;
                JSBundleLoader jSBundleLoader = i92Var.e;
                wg0.a("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
                UiThreadUtil.assertOnUiThread();
                uz1 uz1Var2 = new uz1(javaScriptExecutorFactory, jSBundleLoader);
                if (i92Var.c == null) {
                    wg0.a("ReactNative", "ReactInstanceManager.runCreateReactContextOnNewThread()");
                    UiThreadUtil.assertOnUiThread();
                    ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_START);
                    synchronized (i92Var.a) {
                        synchronized (i92Var.j) {
                        }
                    }
                    i92Var.c = new Thread(null, new z7(i92Var, 14, uz1Var2), "create_react_context");
                    ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_START);
                    i92Var.c.start();
                    return;
                }
                return;
            case 2:
                boolean z4 = this.i;
                ScreenFragment screenFragment = (ScreenFragment) this.j;
                if (z4) {
                    screenFragment.X(cn2.h, screenFragment);
                    screenFragment.Y(1.0f, false);
                    return;
                } else {
                    screenFragment.X(cn2.i, screenFragment);
                    screenFragment.Y(0.0f, false);
                    return;
                }
            case 3:
                boolean z5 = this.i;
                f73 f73Var = (f73) ((uz1) this.j).i;
                if (z5) {
                    f73Var.E(1);
                    return;
                } else {
                    f73Var.Y(1);
                    return;
                }
            case 4:
                StatusBarModule.setHidden$lambda$2((Activity) this.j, this.i);
                return;
            default:
                WindowsInsetsManager.updateWindowDecor$lambda$0((WindowsInsetsManager) this.j, this.i);
                return;
        }
    }
}
