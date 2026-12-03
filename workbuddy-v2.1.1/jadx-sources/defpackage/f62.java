package defpackage;

import ai.workbuddy.mobile.MainApplication;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class f62 {
    public final Activity a;
    public final String b;
    public ax1 c;
    public d62 d;
    public e72 e;

    @Deprecated
    public f62(Activity activity, String str) {
        this.a = activity;
        this.b = str;
    }

    public f62(c62 c62Var, String str) {
        this.a = c62Var;
        this.b = str;
    }

    public Bundle composeLaunchOptions() {
        return getLaunchOptions();
    }

    public va2 createRootView() {
        return null;
    }

    public Context getContext() {
        Activity activity = this.a;
        f73.i(activity);
        return activity;
    }

    public ReactContext getCurrentReactContext() {
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        if (ir0.d.enableBridgelessArchitecture()) {
            e82 e82Var = e72Var.f;
            if (e82Var != null) {
                return ((ReactHostImpl) e82Var).c();
            }
            return null;
        }
        y92 y92Var = e72Var.e;
        if (y92Var != null) {
            y92Var.a().b();
            return null;
        }
        w82.r("Cannot get ReactInstanceManager without a ReactNativeHost.");
        return null;
    }

    public Bundle getLaunchOptions() {
        return null;
    }

    public String getMainComponentName() {
        return this.b;
    }

    public Activity getPlainActivity() {
        return (Activity) getContext();
    }

    public c62 getReactActivity() {
        return (c62) getContext();
    }

    public e72 getReactDelegate() {
        return this.e;
    }

    public e82 getReactHost() {
        return (e82) ((MainApplication) getPlainActivity().getApplication()).h.getValue();
    }

    @Deprecated
    public i92 getReactInstanceManager() {
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        y92 y92Var = e72Var.e;
        if (y92Var != null) {
            return y92Var.a();
        }
        w82.r("Cannot get ReactInstanceManager without a ReactNativeHost.");
        return null;
    }

    @Deprecated
    public y92 getReactNativeHost() {
        ((MainApplication) getPlainActivity().getApplication()).getClass();
        throw new RuntimeException("You should not use ReactNativeHost directly in the New Architecture");
    }

    public boolean isFabricEnabled() {
        return true;
    }

    public boolean isWideColorGamutEnabled() {
        return false;
    }

    public void loadApp(String str) {
        View view;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        Objects.requireNonNull(str);
        e72Var.c(str);
        Activity plainActivity = getPlainActivity();
        e72 e72Var2 = this.e;
        e72Var2.getClass();
        if (ir0.d.enableBridgelessArchitecture()) {
            vb2 vb2Var = e72Var2.g;
            view = vb2Var != null ? (xb2) ((wb2) vb2Var).c.get() : null;
        } else {
            view = e72Var2.b;
        }
        plainActivity.setContentView(view);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        e82 e82Var;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        y92 y92Var = e72Var.e;
        Activity activity = e72Var.a;
        if (!ir0.d.enableBridgelessArchitecture() || (e82Var = e72Var.f) == null) {
            if (y92Var == null || !y92Var.c()) {
                return;
            }
            y92Var.a().b();
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
        activity.getClass();
        String str = "onActivityResult(activity = \"" + activity + "\", requestCode = \"" + i + "\", resultCode = \"" + i2 + "\", data = \"" + intent + "\")";
        ReactContext c = reactHostImpl.c();
        if (c != null) {
            c.onActivityResult(activity, i, i2, intent);
        } else {
            reactHostImpl.h(str, "Tried to access onActivityResult while context is not ready", null);
        }
    }

    public boolean onBackPressed() {
        e82 e82Var;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        y92 y92Var = e72Var.e;
        if (ir0.d.enableBridgelessArchitecture() && (e82Var = e72Var.f) != null) {
            UiThreadUtil.assertOnUiThread();
            ReactInstance reactInstance = ((ReactHostImpl) e82Var).j;
            if (reactInstance == null) {
                return false;
            }
            t92 t92Var = (t92) DeviceEventManagerModule.class.getAnnotation(t92.class);
            DeviceEventManagerModule deviceEventManagerModule = (DeviceEventManagerModule) (t92Var != null ? reactInstance.d(t92Var.name()) : null);
            if (deviceEventManagerModule == null) {
                return false;
            }
            deviceEventManagerModule.emitHardwareBackPressed();
            return true;
        }
        if (y92Var == null || !y92Var.c()) {
            return false;
        }
        if (y92Var != null) {
            i92 a = y92Var.a();
            UiThreadUtil.assertOnUiThread();
            wg0.t(i92.s, "Instance detached from instance manager");
            UiThreadUtil.assertOnUiThread();
            v10 v10Var = a.k;
            if (v10Var != null) {
                v10Var.c();
            }
        }
        return true;
    }

    public void onConfigurationChanged(Configuration configuration) {
        e82 e82Var;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        v92 v92Var = ir0.d;
        if (!v92Var.enableBridgelessArchitecture() || (e82Var = e72Var.f) == null) {
            y92 y92Var = e72Var.e;
            if (y92Var == null || !y92Var.c()) {
                return;
            }
            y92 y92Var2 = e72Var.e;
            if (y92Var2 == null) {
                w82.r("Cannot get ReactInstanceManager without a ReactNativeHost.");
                return;
            }
            i92 a = y92Var2.a();
            if (e72Var.a == null) {
                w82.r("Required value was null.");
                return;
            } else {
                UiThreadUtil.assertOnUiThread();
                a.b();
                return;
            }
        }
        Activity activity = e72Var.a;
        if (activity == null) {
            w82.r("Required value was null.");
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
        ReactContext c = reactHostImpl.c();
        if (c != null) {
            if (v92Var.enableFontScaleChangesUpdatingLayout()) {
                float d0 = jo0.d0(1.0f, Float.NaN);
                f73.G(c);
                if (d0 != jo0.d0(1.0f, Float.NaN)) {
                    synchronized (reactHostImpl.h) {
                        Iterator it = reactHostImpl.h.iterator();
                        while (it.hasNext()) {
                            xb2 xb2Var = (xb2) ((wb2) it.next()).c.get();
                            if (xb2Var != null) {
                                xb2Var.requestLayout();
                            }
                        }
                    }
                }
            }
            AppearanceModule appearanceModule = (AppearanceModule) c.getNativeModule(AppearanceModule.class);
            if (appearanceModule != null) {
                appearanceModule.onConfigurationChanged(activity);
            }
        }
    }

    public void onCreate(Bundle bundle) {
        ek1 ek1Var = new ek1(9, this);
        Trace.beginSection(f00.p0("ReactActivityDelegate.onCreate::init"));
        try {
            ek1Var.run();
        } finally {
            Trace.endSection();
        }
    }

    public void onDestroy() {
        y92 y92Var;
        e82 e82Var;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        v92 v92Var = ir0.d;
        int i = 1;
        int i2 = 0;
        if (v92Var.enableBridgelessArchitecture()) {
            vb2 vb2Var = e72Var.g;
            if (vb2Var != null) {
                wb2 wb2Var = (wb2) vb2Var;
                ReactHostImpl a = wb2Var.a();
                if (a == null) {
                    g13 g13Var = g13.g;
                    ms1.o(new IllegalStateException("Trying to call ReactSurface.stop(), but no ReactHost is attached."));
                } else {
                    String g = st2.g("stopSurface(surfaceId = ", wb2Var.a.getSurfaceId(), ")");
                    a.n.f(g, "Schedule");
                    a.n.f("detachSurface(surfaceId = " + wb2Var.a.getSurfaceId() + ")", null);
                    synchronized (a.h) {
                        a.h.remove(wb2Var);
                    }
                    ((g13) a.i.a()).g(new f82(a, g, new r82(a, g, wb2Var, i2), i2), a.d).b(new o82(i), fr0.h);
                }
            }
            e72Var.g = null;
        } else {
            va2 va2Var = e72Var.b;
            if (va2Var != null) {
                UiThreadUtil.assertOnUiThread();
                i92 i92Var = va2Var.h;
                if (i92Var != null && va2Var.m) {
                    UiThreadUtil.assertOnUiThread();
                    i92Var.a.remove(va2Var);
                    va2Var.m = false;
                }
                va2Var.h = null;
                va2Var.n = false;
                e72Var.b = null;
            }
        }
        if (v92Var.enableBridgelessArchitecture() && (e82Var = e72Var.f) != null) {
            Activity activity = e72Var.a;
            ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
            reactHostImpl.n.f("onHostDestroy(activity)", null);
            if (reactHostImpl.b() == activity) {
                reactHostImpl.o.R0(reactHostImpl.c());
                reactHostImpl.i(null);
                FrameTimingsObserver frameTimingsObserver = reactHostImpl.u;
                if (frameTimingsObserver != null) {
                    frameTimingsObserver.setCurrentWindow(null);
                    return;
                }
                return;
            }
            return;
        }
        y92 y92Var2 = e72Var.e;
        if (y92Var2 == null || !y92Var2.c() || (y92Var = e72Var.e) == null) {
            return;
        }
        i92 a2 = y92Var.a();
        if (e72Var.a == a2.l) {
            UiThreadUtil.assertOnUiThread();
            if (a2.h) {
                a2.g.getClass();
            }
            synchronized (a2) {
                a2.b();
                a2.b = LifecycleState.h;
            }
            a2.l = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 != null ? ((com.facebook.react.runtime.ReactHostImpl) r2).f : null) == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKeyDown(int r3, android.view.KeyEvent r4) {
        /*
            r2 = this;
            e72 r2 = r2.e
            java.util.Objects.requireNonNull(r2)
            y92 r0 = r2.e
            r4.getClass()
            r1 = 90
            if (r3 != r1) goto L35
            v92 r3 = defpackage.ir0.d
            boolean r3 = r3.enableBridgelessArchitecture()
            r1 = 1
            if (r3 == 0) goto L23
            e82 r2 = r2.f
            if (r2 == 0) goto L20
            com.facebook.react.runtime.ReactHostImpl r2 = (com.facebook.react.runtime.ReactHostImpl) r2
            k60 r2 = r2.f
            goto L21
        L20:
            r2 = 0
        L21:
            if (r2 != 0) goto L31
        L23:
            if (r0 == 0) goto L35
            boolean r2 = r0.c()
            if (r2 != r1) goto L35
            boolean r2 = r0.b()
            if (r2 != r1) goto L35
        L31:
            r4.startTracking()
            return r1
        L35:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f62.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        e82 e82Var;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        y92 y92Var = e72Var.e;
        if (i != 4 && i != 90) {
            return false;
        }
        if (ir0.d.enableBridgelessArchitecture() && (e82Var = e72Var.f) != null) {
            k60 k60Var = ((ReactHostImpl) e82Var).f;
            if (k60Var == null || (k60Var instanceof jh2)) {
                return false;
            }
            k60Var.r();
            return true;
        }
        if (y92Var == null || !y92Var.c() || !y92Var.b()) {
            return false;
        }
        i92 a = y92Var.a();
        UiThreadUtil.assertOnUiThread();
        a.g.getClass();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKeyUp(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            e72 r4 = r4.e
            java.util.Objects.requireNonNull(r4)
            k60 r6 = r4.b()
            r0 = 0
            if (r6 == 0) goto L5a
            boolean r1 = r6.k()
            if (r1 == 0) goto L5a
            boolean r6 = r6 instanceof defpackage.jh2
            if (r6 == 0) goto L17
            goto L5a
        L17:
            r6 = 82
            r1 = 1
            if (r5 != r6) goto L1d
            return r1
        L1d:
            is2 r6 = r4.d
            android.app.Activity r4 = r4.a
            android.view.View r4 = r4.getCurrentFocus()
            r2 = 46
            if (r5 != r2) goto L4c
            boolean r4 = r4 instanceof android.widget.EditText
            if (r4 != 0) goto L4c
            boolean r4 = r6.h
            if (r4 == 0) goto L35
            r6.h = r0
            r4 = r1
            goto L4d
        L35:
            r6.h = r1
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            r4.<init>(r5)
            x4 r5 = new x4
            r2 = 17
            r5.<init>(r2, r6)
            r2 = 200(0xc8, double:9.9E-322)
            r4.postDelayed(r5, r2)
        L4c:
            r4 = r0
        L4d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = defpackage.a21.h(r4, r5)
            if (r4 == 0) goto L5a
            return r1
        L5a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f62.onKeyUp(int, android.view.KeyEvent):boolean");
    }

    public boolean onNewIntent(Intent intent) {
        e82 e82Var;
        DeviceEventManagerModule deviceEventManagerModule;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        Objects.requireNonNull(intent);
        y92 y92Var = e72Var.e;
        if (!ir0.d.enableBridgelessArchitecture() || (e82Var = e72Var.f) == null) {
            if (y92Var == null || !y92Var.c()) {
                return false;
            }
            i92 a = y92Var.a();
            UiThreadUtil.assertOnUiThread();
            a.b();
            wg0.t(i92.s, "Instance detached from instance manager");
            return true;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
        ReactContext c = reactHostImpl.c();
        if (c == null) {
            reactHostImpl.h("onNewIntent(intent = \"" + intent + "\")", "Tried to access onNewIntent while context is not ready", null);
            return true;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && (("android.intent.action.VIEW".equals(action) || "android.nfc.action.NDEF_DISCOVERED".equals(action)) && (deviceEventManagerModule = (DeviceEventManagerModule) c.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        c.onNewIntent(reactHostImpl.b(), intent);
        return true;
    }

    public void onPause() {
        y92 y92Var;
        e82 e82Var;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        v92 v92Var = ir0.d;
        if (v92Var.enableBridgelessArchitecture() && (e82Var = e72Var.f) != null) {
            Activity activity = e72Var.a;
            ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
            reactHostImpl.n.f("onHostPause(activity)", null);
            Activity b = reactHostImpl.b();
            if (b != null) {
                boolean z = activity == b;
                if (!z) {
                    String str = "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + b.getClass().getSimpleName() + " Paused activity: " + (activity == null ? "null" : activity.getClass().getSimpleName());
                    if (v92Var.skipActivityIdentityAssertionOnHostPause()) {
                        wg0.v("ReactHost", "onHostPause(activity)", str);
                    } else {
                        f73.h(z, str);
                    }
                }
            }
            reactHostImpl.q = null;
            jp0 jp0Var = reactHostImpl.o;
            ReactContext c = reactHostImpl.c();
            il0 il0Var = (il0) jp0Var.i;
            if (c != null) {
                int ordinal = ((LifecycleState) jp0Var.j).ordinal();
                if (ordinal == 0) {
                    il0Var.f("ReactContext.onHostResume()", null);
                    c.onHostResume(b);
                    il0Var.f("ReactContext.onHostPause()", null);
                    c.onHostPause();
                } else if (ordinal == 2) {
                    il0Var.f("ReactContext.onHostPause()", null);
                    c.onHostPause();
                }
            }
            jp0Var.j = LifecycleState.i;
            return;
        }
        y92 y92Var2 = e72Var.e;
        if (y92Var2 == null || !y92Var2.c() || (y92Var = e72Var.e) == null) {
            return;
        }
        i92 a = y92Var.a();
        Activity activity2 = e72Var.a;
        if (a.i) {
            if (a.l == null) {
                wg0.g(i92.s, "ReactInstanceManager.onHostPause called with null activity");
                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                    wg0.g(i92.s, stackTraceElement.toString());
                }
            }
            f73.g(a.l != null);
        }
        Activity activity3 = a.l;
        if (activity3 != null && activity2 != activity3) {
            String str2 = i92.s;
            StringBuilder sb = new StringBuilder("Pausing an activity that is not the current activity, this is incorrect! Current activity: ");
            sb.append(a.l.getClass().getSimpleName());
            sb.append(" Paused activity: ");
            sb.append(activity2 == null ? "null" : activity2.getClass().getSimpleName());
            wg0.t(str2, sb.toString());
        }
        UiThreadUtil.assertOnUiThread();
        a.k = null;
        if (a.h) {
            a.g.getClass();
        }
        synchronized (a) {
            a.b();
            a.b = LifecycleState.i;
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        LifecycleState lifecycleState = LifecycleState.h;
        d62 d62Var = new d62(this, i, strArr, iArr);
        if (isFabricEnabled()) {
            e82 reactHost = getReactHost();
            if (reactHost != null) {
                lifecycleState = (LifecycleState) ((ReactHostImpl) reactHost).o.j;
            }
        } else {
            y92 reactNativeHost = getReactNativeHost();
            if (reactNativeHost.c()) {
                lifecycleState = reactNativeHost.a().b;
            }
        }
        if (lifecycleState == LifecycleState.j) {
            d62Var.invoke(new Object[0]);
        } else {
            this.d = d62Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        e82 e82Var;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        y92 y92Var = e72Var.e;
        Activity activity = e72Var.a;
        if (!(activity instanceof v10)) {
            throw new ClassCastException(jv1.g("Host Activity `", activity.getClass().getSimpleName(), "` does not implement DefaultHardwareBackBtnHandler"));
        }
        if (ir0.d.enableBridgelessArchitecture() && (e82Var = e72Var.f) != null) {
            activity.getClass();
            ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
            reactHostImpl.q = (v10) activity;
            reactHostImpl.n.f("onHostResume(activity)", null);
            reactHostImpl.i(activity);
            FrameTimingsObserver frameTimingsObserver = reactHostImpl.u;
            if (frameTimingsObserver != null) {
                frameTimingsObserver.setCurrentWindow(activity.getWindow());
            }
            jp0 jp0Var = reactHostImpl.o;
            ReactContext c = reactHostImpl.c();
            LifecycleState lifecycleState = (LifecycleState) jp0Var.j;
            LifecycleState lifecycleState2 = LifecycleState.j;
            if (lifecycleState != lifecycleState2) {
                if (c != null) {
                    ((il0) jp0Var.i).f("ReactContext.onHostResume()", null);
                    c.onHostResume(activity);
                }
                jp0Var.j = lifecycleState2;
            }
        } else if (y92Var != null) {
            int i = 1;
            if (y92Var.c()) {
                i92 a = y92Var.a();
                activity.getClass();
                UiThreadUtil.assertOnUiThread();
                a.k = (v10) activity;
                jh2 jh2Var = a.g;
                UiThreadUtil.assertOnUiThread();
                a.l = activity;
                if (a.h) {
                    View decorView = activity.getWindow().getDecorView();
                    WeakHashMap weakHashMap = tc3.a;
                    if (decorView.isAttachedToWindow()) {
                        jh2Var.getClass();
                    } else {
                        decorView.addOnAttachStateChangeListener(new hp0(a, i, decorView));
                    }
                }
                synchronized (a) {
                    a.b();
                    a.b = LifecycleState.j;
                }
            }
        }
        d62 d62Var = this.d;
        if (d62Var != null) {
            d62Var.invoke(new Object[0]);
            this.d = null;
        }
    }

    public void onUserLeaveHint() {
        i92 a;
        Activity activity;
        e82 e82Var;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        y92 y92Var = e72Var.e;
        Activity activity2 = e72Var.a;
        if (ir0.d.enableBridgelessArchitecture() && (e82Var = e72Var.f) != null) {
            ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
            reactHostImpl.n.f("onUserLeaveHint(activity)", null);
            ReactContext c = reactHostImpl.c();
            if (c != null) {
                c.onUserLeaveHint(activity2);
                return;
            }
            return;
        }
        if (y92Var == null || !y92Var.c() || (activity = (a = y92Var.a()).l) == null || activity2 != activity) {
            return;
        }
        UiThreadUtil.assertOnUiThread();
        a.b();
    }

    public void onWindowFocusChanged(boolean z) {
        e82 e82Var;
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        y92 y92Var = e72Var.e;
        if (!ir0.d.enableBridgelessArchitecture() || (e82Var = e72Var.f) == null) {
            if (y92Var == null || !y92Var.c()) {
                return;
            }
            i92 a = y92Var.a();
            UiThreadUtil.assertOnUiThread();
            a.b();
            return;
        }
        ReactHostImpl reactHostImpl = (ReactHostImpl) e82Var;
        ReactContext c = reactHostImpl.c();
        if (c != null) {
            c.onWindowFocusChange(z);
            return;
        }
        reactHostImpl.h("onWindowFocusChange(hasFocus = \"" + z + "\")", "Tried to access onWindowFocusChange while context is not ready", null);
    }

    public void requestPermissions(String[] strArr, int i, ax1 ax1Var) {
        this.c = ax1Var;
        getPlainActivity().requestPermissions(strArr, i);
    }

    public void setReactRootView(va2 va2Var) {
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        e72Var.b = va2Var;
    }

    public void setReactSurface(vb2 vb2Var) {
        e72 e72Var = this.e;
        Objects.requireNonNull(e72Var);
        e72Var.g = vb2Var;
    }
}
