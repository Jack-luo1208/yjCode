package com.facebook.react.runtime;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.uimanager.UIManagerModule;
import defpackage.a21;
import defpackage.bm1;
import defpackage.c13;
import defpackage.c9;
import defpackage.e82;
import defpackage.ek1;
import defpackage.f73;
import defpackage.f82;
import defpackage.fr0;
import defpackage.g13;
import defpackage.g82;
import defpackage.h82;
import defpackage.hg0;
import defpackage.i30;
import defpackage.i82;
import defpackage.il0;
import defpackage.is1;
import defpackage.j02;
import defpackage.j60;
import defpackage.jh2;
import defpackage.jp0;
import defpackage.jv1;
import defpackage.k60;
import defpackage.k82;
import defpackage.ks1;
import defpackage.l82;
import defpackage.ms1;
import defpackage.nb;
import defpackage.oc0;
import defpackage.ok;
import defpackage.ow;
import defpackage.p4;
import defpackage.q82;
import defpackage.st2;
import defpackage.t92;
import defpackage.v10;
import defpackage.v82;
import defpackage.vd2;
import defpackage.vj;
import defpackage.vt1;
import defpackage.wb2;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\u0006J!\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00138CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/facebook/react/runtime/ReactHostImpl;", "Le82;", "", "message", "", "setPausedInDebuggerMessage", "(Ljava/lang/String;)V", "url", "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", "listener", "loadNetworkResource", "(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V", "colorScheme", "setEmulatedMedia", "format", "", "quality", "captureScreenshot", "(Ljava/lang/String;I)Ljava/lang/String;", "", "getHostMetadata", "()Ljava/util/Map;", "hostMetadata", "s82", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReactHostImpl implements e82 {
    public static final AtomicInteger x = new AtomicInteger(0);
    public final Context a;
    public final hg0 b;
    public final ComponentFactory c;
    public final Executor d;
    public final Executor e;
    public final k60 f;
    public final bm1 g;
    public final HashSet h;
    public final vj i;
    public ReactInstance j;
    public final vj k;
    public final AtomicReference l;
    public final AtomicReference m;
    public final il0 n;
    public final jp0 o;
    public q82 p;
    public v10 q;
    public final CopyOnWriteArrayList r;
    public final CopyOnWriteArrayList s;
    public ReactHostInspectorTarget t;
    public FrameTimingsObserver u;
    public g13 v;
    public g13 w;

    public ReactHostImpl(Context context, hg0 hg0Var, ComponentFactory componentFactory) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        newSingleThreadExecutor.getClass();
        g13 g13Var = g13.g;
        p4 p4Var = fr0.g;
        this.a = context;
        this.b = hg0Var;
        this.c = componentFactory;
        this.d = newSingleThreadExecutor;
        this.e = p4Var;
        new v82(this);
        context.getApplicationContext().getClass();
        this.f = new jh2();
        this.g = new bm1(context);
        this.h = new HashSet();
        g13 g13Var2 = g13.g;
        this.i = new vj(ms1.t(null));
        this.k = new vj(null);
        int andIncrement = x.getAndIncrement();
        this.l = new AtomicReference();
        this.m = new AtomicReference(new WeakReference(null));
        il0 il0Var = new il0(andIncrement);
        this.n = il0Var;
        this.o = new jp0(il0Var);
        this.r = new CopyOnWriteArrayList();
        this.s = new CopyOnWriteArrayList();
    }

    private final String captureScreenshot(String format, int quality) {
        Window window;
        Activity b = b();
        if (b == null || (window = b.getWindow()) == null) {
            return null;
        }
        View rootView = window.getDecorView().getRootView();
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        rootView.draw(new Canvas(createBitmap));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bitmap.CompressFormat compressFormat = a21.h(format, "jpeg") ? Bitmap.CompressFormat.JPEG : a21.h(format, "webp") ? Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.PNG;
        if (quality < 0 || quality >= 101) {
            quality = 80;
        }
        createBitmap.compress(compressFormat, quality, byteArrayOutputStream);
        createBitmap.recycle();
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
    }

    private final Map<String, String> getHostMetadata() {
        return is1.p(this.a);
    }

    private final void loadNetworkResource(String url, InspectorNetworkRequestListener listener) {
        url.getClass();
        listener.getClass();
        try {
            i30 i30Var = new i30(3);
            i30Var.q(url);
            c9 b = i30Var.b();
            vt1 vt1Var = j60.a;
            vt1Var.getClass();
            new vd2(vt1Var, b, false).e(new oc0(10, listener));
        } catch (IllegalArgumentException unused) {
            listener.onError("Not a valid URL: ".concat(url));
        }
    }

    private final void setEmulatedMedia(String colorScheme) {
        UiThreadUtil.runOnUiThread(new nb(colorScheme, 1));
    }

    private final void setPausedInDebuggerMessage(String message) {
        k60 k60Var = this.f;
        if (message == null) {
            k60Var.getClass();
        } else {
            new ks1(this);
            k60Var.getClass();
        }
    }

    public final void a(String str, String str2, NativeArray nativeArray) {
        str.getClass();
        String str3 = "callFunctionOnModule(\"" + str + "\", \"" + str2 + "\")";
        j02 j02Var = new j02(str, str2, nativeArray, 1);
        g13 g13Var = g13.g;
        ((g13) this.i.a()).g(new f82(this, str3, j02Var, 0), fr0.h);
    }

    public final Activity b() {
        return (Activity) this.l.get();
    }

    public final ReactContext c() {
        return (ReactContext) this.k.b();
    }

    public final NativeModule d(Class cls) {
        t92 t92Var;
        if (cls.equals(UIManagerModule.class)) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose("ReactHost", new ReactNoCrashSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.j;
        if (reactInstance == null || (t92Var = (t92) cls.getAnnotation(t92.class)) == null) {
            return null;
        }
        return reactInstance.d(t92Var.name());
    }

    public final g13 e(String str) {
        Object a;
        Executor executor = this.d;
        Executor executor2 = this.e;
        String str2 = "getOrCreateDestroyTask()";
        il0 il0Var = this.n;
        il0Var.f("getOrCreateDestroyTask()", null);
        g13 g13Var = this.w;
        if (g13Var != null) {
            return g13Var;
        }
        l82 l82Var = new l82(this, "Destroy", str, str2);
        il0Var.f("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
        vj vjVar = this.i;
        synchronized (vjVar) {
            a = vjVar.a();
            vjVar.d();
        }
        int i = 1;
        g13 a2 = ((g13) a).b(new g82(this, l82Var, str, i), executor2).b(new h82(l82Var, this, 4), executor).b(new g82(l82Var, this, str), executor2).b(new h82(l82Var, this, 5), executor).a(new i82(this, str, i), fr0.h);
        this.w = a2;
        return a2;
    }

    public final g13 f(String str) {
        Object a;
        Executor executor = this.e;
        Executor executor2 = this.d;
        String str2 = "getOrCreateReloadTask()";
        il0 il0Var = this.n;
        il0Var.f("getOrCreateReloadTask()", null);
        g13 g13Var = this.v;
        if (g13Var != null) {
            return g13Var;
        }
        l82 l82Var = new l82(this, "Reload", str, str2);
        il0Var.f("getOrCreateReloadTask()", "Resetting createReactInstance task ref");
        vj vjVar = this.i;
        synchronized (vjVar) {
            a = vjVar.a();
            vjVar.d();
        }
        int i = 0;
        g13 b = ((g13) a).b(new g82(this, l82Var, str, i), executor).b(new h82(l82Var, this, i), executor2).b(new h82(l82Var, this, 1), executor).b(new h82(l82Var, this, 2), executor2).b(new h82(l82Var, this, 3), executor2).b(new i82(this, str, i), executor2);
        this.v = b;
        return b;
    }

    public final void g(Exception exc) {
        String g = jv1.g("handleHostException(message = \"", exc.getMessage(), "\")");
        this.n.f(g, null);
        this.b.b(exc);
        g13 g13Var = g13.g;
        ms1.l(new ok(this, g, exc, 1), this.d);
    }

    public final void h(String str, String str2, Exception exc) {
        String g = jv1.g("raiseSoftException(", str, ")");
        this.n.f(g, str2);
        ReactSoftExceptionLogger.logSoftException("ReactHost", new ReactNoCrashSoftException(st2.k(g, ": ", str2), exc));
    }

    public final void i(Activity activity) {
        this.l.set(activity);
        if (activity != null) {
            this.m.set(new WeakReference(activity));
        }
    }

    public final void j(String str, ReactInstance reactInstance) {
        this.n.f(str, "Stopping all React Native surfaces");
        synchronized (this.h) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                wb2 wb2Var = (wb2) it.next();
                reactInstance.h(wb2Var);
                UiThreadUtil.runOnUiThread(new ek1(12, wb2Var));
            }
        }
    }

    public final void k(ReactInstance reactInstance) {
        if (reactInstance != null) {
            if (InspectorFlags.getFuseboxEnabled()) {
                ReactHostInspectorTarget reactHostInspectorTarget = this.t;
                boolean z = false;
                if (reactHostInspectorTarget != null && reactHostInspectorTarget.isValid()) {
                    z = true;
                }
                f73.h(z, "Host inspector target destroyed before instance was unregistered");
            }
            reactInstance.unregisterFromInspector();
        }
    }

    public final g13 l(final int i) {
        g13 g13Var = this.v;
        il0 il0Var = this.n;
        if (g13Var != null) {
            il0Var.f("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return g13Var;
        }
        g13 g13Var2 = this.w;
        if (g13Var2 != null) {
            if (i < 4) {
                il0Var.f("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + i + ").");
                ow owVar = new ow() { // from class: j82
                    @Override // defpackage.ow
                    public final Object a(g13 g13Var3) {
                        AtomicInteger atomicInteger = ReactHostImpl.x;
                        return ReactHostImpl.this.l(i + 1);
                    }
                };
                Executor executor = this.d;
                executor.getClass();
                return g13Var2.b(new c13(owVar, 1), executor);
            }
            h("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.", null);
        }
        il0Var.f("getOrCreateReactInstanceTask()", null);
        return (g13) this.i.c(new k82(this, 0));
    }
}
