package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Trace;
import android.view.ViewGroup;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.soloader.SoLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class i92 {
    public static final String s = i92.class.getSimpleName();
    public volatile LifecycleState b;
    public volatile Thread c;
    public final JavaScriptExecutorFactory d;
    public final JSBundleLoader e;
    public final String f;
    public final jh2 g;
    public final boolean h;
    public final boolean i;
    public v10 k;
    public Activity l;
    public final JSExceptionHandler q;
    public final UIManagerProvider r;
    public final Set a = Collections.synchronizedSet(new HashSet());
    public final Object j = new Object();
    public final List m = Collections.synchronizedList(new ArrayList());
    public volatile boolean n = false;
    public volatile Boolean o = Boolean.FALSE;
    public final Object p = new Object();

    public i92(Application application, JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader, String str, List list, boolean z, l60 l60Var, boolean z2, LifecycleState lifecycleState, JSExceptionHandler jSExceptionHandler, UIManagerProvider uIManagerProvider, op opVar) {
        wg0.a(s, "ReactInstanceManager.ctor()");
        try {
            SoLoader.e(application, 0);
            f73.H(application);
            this.l = null;
            this.k = null;
            this.d = javaScriptExecutorFactory;
            this.e = jSBundleLoader;
            this.f = str;
            ArrayList arrayList = new ArrayList();
            this.h = z;
            this.i = z2;
            Trace.beginSection(f00.p0("ReactInstanceManager.initDevSupportManager"));
            jh2 jh2Var = !z ? new jh2() : new yw1(application);
            this.g = jh2Var;
            Trace.endSection();
            this.b = lifecycleState;
            new bm1(application);
            this.q = jSExceptionHandler;
            synchronized (arrayList) {
                try {
                    d72.a.getClass();
                    if (z) {
                        arrayList.add(new d00());
                    }
                    arrayList.addAll(list);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.r = uIManagerProvider;
            opVar = opVar == null ? jj1.i : opVar;
            if (v62.f == null) {
                v62.f = new v62(opVar);
            }
            if (z) {
                jh2Var.p();
            }
            throw new UnsupportedOperationException("ReactInstanceManager.createReactContext is unsupported.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final void a(va2 va2Var) {
        UiThreadUtil.assertOnUiThread();
        synchronized (this.a) {
            if (this.a.add(va2Var)) {
                UiThreadUtil.assertOnUiThread();
                va2Var.getState().compareAndSet(1, 0);
                ViewGroup rootViewGroup = va2Var.getRootViewGroup();
                rootViewGroup.removeAllViews();
                rootViewGroup.setId(-1);
            } else {
                wg0.g("ReactNative", "ReactRoot was attached multiple times");
            }
            b();
        }
    }

    public final ReactContext b() {
        synchronized (this.j) {
        }
        return null;
    }

    public final void c() {
        String str = s;
        wg0.a(str, "ReactInstanceManager.recreateReactContextInBackgroundInner()");
        nb0 nb0Var = d72.a;
        nb0Var.getClass();
        UiThreadUtil.assertOnUiThread();
        if (this.h && this.f != null) {
            JSBundleLoader jSBundleLoader = this.e;
            jh2 jh2Var = this.g;
            if (jSBundleLoader == null) {
                jh2Var.getClass();
                return;
            }
            uz1 uz1Var = new uz1(2, this);
            jh2Var.getClass();
            UiThreadUtil.runOnUiThread(new b41((Object) uz1Var, false, 1));
            return;
        }
        wg0.a(str, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()");
        nb0Var.getClass();
        JavaScriptExecutorFactory javaScriptExecutorFactory = this.d;
        JSBundleLoader jSBundleLoader2 = this.e;
        wg0.a("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        uz1 uz1Var2 = new uz1(javaScriptExecutorFactory, jSBundleLoader2);
        if (this.c == null) {
            wg0.a("ReactNative", "ReactInstanceManager.runCreateReactContextOnNewThread()");
            UiThreadUtil.assertOnUiThread();
            ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_START);
            synchronized (this.a) {
                synchronized (this.j) {
                }
            }
            this.c = new Thread(null, new z7(this, 14, uz1Var2), "create_react_context");
            ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_START);
            this.c.start();
        }
    }
}
