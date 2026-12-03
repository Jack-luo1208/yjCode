package defpackage;

import android.app.Application;
import android.content.Context;
import com.facebook.hermes.reactexecutor.HermesExecutor;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.common.LifecycleState;
import com.facebook.soloader.SoLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class y92 {
    public static final /* synthetic */ int c = 0;
    public final Application a;
    public i92 b;

    public y92(Application application) {
        application.getClass();
        this.a = application;
    }

    public final synchronized i92 a() {
        i92 i92Var;
        try {
            if (this.b == null) {
                ReactMarker.logMarker(ReactMarkerConstants.INIT_REACT_RUNTIME_START);
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_START);
                this.b = createReactInstanceManager();
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_END);
            }
            i92Var = this.b;
            i92Var.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return i92Var;
    }

    public abstract boolean b();

    public final synchronized boolean c() {
        return this.b != null;
    }

    public i92 createReactInstanceManager() {
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_START);
        j92 baseReactInstanceManagerBuilder = getBaseReactInstanceManagerBuilder();
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_END);
        Application application = baseReactInstanceManagerBuilder.e;
        if (application == null) {
            throw new IllegalStateException("Application property has not been set with this builder");
        }
        if (baseReactInstanceManagerBuilder.i == LifecycleState.j) {
            throw new IllegalStateException("Activity needs to be set if initial lifecycle state is resumed");
        }
        if (!baseReactInstanceManagerBuilder.f && baseReactInstanceManagerBuilder.b == null && baseReactInstanceManagerBuilder.c == null) {
            throw new IllegalStateException("JS Bundle File or Asset URL has to be provided when dev support is disabled");
        }
        if (baseReactInstanceManagerBuilder.d == null && baseReactInstanceManagerBuilder.b == null && baseReactInstanceManagerBuilder.c == null) {
            throw new IllegalStateException("Either MainModulePath or JS Bundle File needs to be provided");
        }
        String packageName = application.getPackageName();
        is1.n();
        String str = baseReactInstanceManagerBuilder.b;
        JavaScriptExecutorFactory javaScriptExecutorFactory = baseReactInstanceManagerBuilder.k;
        if (javaScriptExecutorFactory == null) {
            packageName.getClass();
            Context applicationContext = application.getApplicationContext();
            applicationContext.getClass();
            String str2 = i92.s;
            try {
                SoLoader.e(applicationContext, 0);
                try {
                    ev0 ev0Var = HermesExecutor.a;
                    if (HermesExecutor.b == null) {
                        SoLoader.m("hermesvm");
                        SoLoader.m("hermes_executor");
                        HermesExecutor.b = "Release";
                    }
                    javaScriptExecutorFactory = new h10(20);
                } catch (UnsatisfiedLinkError unused) {
                    wg0.g("j92", "Unable to load Hermes. Your application is not built correctly and will fail to execute");
                    javaScriptExecutorFactory = null;
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        JSBundleLoader jSBundleLoader = baseReactInstanceManagerBuilder.c;
        if (jSBundleLoader == null && str != null) {
            jSBundleLoader = JSBundleLoader.INSTANCE.createAssetLoader(application, str, false);
        }
        JSBundleLoader jSBundleLoader2 = jSBundleLoader;
        String str3 = baseReactInstanceManagerBuilder.d;
        ArrayList arrayList = baseReactInstanceManagerBuilder.a;
        boolean z = baseReactInstanceManagerBuilder.f;
        l60 l60Var = baseReactInstanceManagerBuilder.g;
        if (l60Var == null) {
            l60Var = new jj1(16);
        }
        l60 l60Var2 = l60Var;
        boolean z2 = baseReactInstanceManagerBuilder.h;
        LifecycleState lifecycleState = baseReactInstanceManagerBuilder.i;
        if (lifecycleState == null) {
            throw new IllegalStateException("Initial lifecycle state was not set");
        }
        new i92(application, javaScriptExecutorFactory, jSBundleLoader2, str3, arrayList, z, l60Var2, z2, lifecycleState, baseReactInstanceManagerBuilder.j, baseReactInstanceManagerBuilder.l, baseReactInstanceManagerBuilder.m);
        throw null;
    }

    public final Application getApplication() {
        return this.a;
    }

    public j92 getBaseReactInstanceManagerBuilder() {
        String str = i92.s;
        j92 j92Var = new j92();
        j92Var.e = this.a;
        String jSMainModuleName = getJSMainModuleName();
        jSMainModuleName.getClass();
        j92Var.d = jSMainModuleName;
        j92Var.f = b();
        j92Var.g = getDevSupportManagerFactory();
        getDevLoadingViewManager();
        j92Var.h = true;
        j92Var.j = getJSExceptionHandler();
        getRedBoxHandler();
        j92Var.k = getJavaScriptExecutorFactory();
        j92Var.l = getUIManagerProvider();
        j92Var.i = LifecycleState.h;
        getReactPackageTurboModuleManagerDelegateBuilder();
        j92Var.m = getChoreographerProvider();
        getPausedInDebuggerOverlayManager();
        for (ha2 ha2Var : getPackages()) {
            ha2Var.getClass();
            j92Var.a.add(ha2Var);
        }
        String jSBundleFile = getJSBundleFile();
        if (jSBundleFile == null) {
            String bundleAssetName = getBundleAssetName();
            f73.i(bundleAssetName);
            j92Var.b = "assets://".concat(bundleAssetName);
            j92Var.c = null;
            return j92Var;
        }
        if (gy2.D0(jSBundleFile, "assets://", false)) {
            j92Var.b = jSBundleFile;
            j92Var.c = null;
            return j92Var;
        }
        JSBundleLoader createFileLoader = JSBundleLoader.INSTANCE.createFileLoader(jSBundleFile);
        createFileLoader.getClass();
        j92Var.c = createFileLoader;
        j92Var.b = null;
        return j92Var;
    }

    public String getBundleAssetName() {
        return "index.android.bundle";
    }

    public op getChoreographerProvider() {
        return null;
    }

    public e60 getDevLoadingViewManager() {
        return null;
    }

    public l60 getDevSupportManagerFactory() {
        return null;
    }

    public String getJSBundleFile() {
        return null;
    }

    public JSExceptionHandler getJSExceptionHandler() {
        return null;
    }

    public String getJSMainModuleName() {
        return "index.android";
    }

    public JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        return null;
    }

    public abstract List<ha2> getPackages();

    public vw1 getPausedInDebuggerOverlayManager() {
        return null;
    }

    public ka2 getReactPackageTurboModuleManagerDelegateBuilder() {
        return null;
    }

    public mf2 getRedBoxHandler() {
        return null;
    }

    public UIManagerProvider getUIManagerProvider() {
        return new w82(2);
    }
}
