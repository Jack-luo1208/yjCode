package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.RuntimeExecutor;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.MainRuntimeInstaller;
import io.github.expo.modules.v2.Module;
import io.github.expo.modules.v2.modules.ModuleRegistry;
import io.github.expo.modules.v2.react.ExpoModulesV2React;
import io.github.expo.modules.v2.react.ReactRuntime;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xc1 {
    public final xa a;

    public xc1(fo1 fo1Var, bo1 bo1Var, WeakReference weakReference) {
        bo1Var.getClass();
        this.a = new xa(fo1Var, bo1Var, weakReference);
    }

    /* JADX WARN: Finally extract failed */
    public final void a() {
        JavaScriptContextHolder javaScriptContextHolder;
        ReactRuntime attach$default;
        xa xaVar = this.a;
        dj1 dj1Var = xaVar.b;
        synchronized (dj1Var) {
            if (dj1Var.c != null) {
                di1.b(ix.a, "⚠️ JSI interop was already installed");
            } else {
                Trace.beginSection(f00.p0("[ExpoModulesCore] ".concat(dj1Var + ".install")));
                try {
                    ReactApplicationContext reactApplicationContext = (ReactApplicationContext) dj1Var.a.get();
                    if (reactApplicationContext != null && (javaScriptContextHolder = reactApplicationContext.getJavaScriptContextHolder()) != null) {
                        long context = javaScriptContextHolder.getContext();
                        Long valueOf = Long.valueOf(context);
                        if (context == 0) {
                            valueOf = null;
                        }
                        if (valueOf == null) {
                            ix.a.a(bi1.Error, "❌ Cannot install JSI interop - JS runtime pointer is null", null);
                        } else {
                            long longValue = valueOf.longValue();
                            MainRuntimeInstaller mainRuntimeInstaller = new MainRuntimeInstaller(dj1Var);
                            RuntimeExecutor runtimeExecutor = reactApplicationContext.getCatalystInstance().getRuntimeExecutor();
                            runtimeExecutor.getClass();
                            JSIContext a = mainRuntimeInstaller.a(longValue, runtimeExecutor);
                            a.getClass();
                            dj1Var.c = a;
                            ix.a.a(bi1.Info, "✅ JSI interop was installed", null);
                        }
                    }
                } catch (Throwable th) {
                    try {
                        di1 di1Var = ix.a;
                        di1Var.getClass();
                        di1Var.a(bi1.Error, "❌ Cannot install JSI interop: " + th, th);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                Trace.endSection();
            }
        }
        ReactApplicationContext f = xaVar.b.f();
        if (f != null) {
            synchronized (gg0.a) {
                if (gg0.b != null) {
                    di1.b(ix.a, "⚠️ Expo Modules v2 was already installed");
                    return;
                }
                try {
                    List a2 = gg0.a();
                    if (a2.isEmpty()) {
                        return;
                    }
                    try {
                        ExpoModulesV2React.INSTANCE.ensureLoaded();
                        attach$default = ReactRuntime.Companion.attach$default(ReactRuntime.INSTANCE, f, null, null, 6, null);
                    } catch (Throwable th3) {
                        di1 di1Var2 = ix.a;
                        di1Var2.getClass();
                        di1Var2.a(bi1.Error, "❌ Cannot install Expo Modules v2: " + th3, th3);
                    }
                    try {
                        ModuleRegistry moduleRegistry = attach$default.getModuleRegistry();
                        Iterator it = a2.iterator();
                        while (it.hasNext()) {
                            moduleRegistry.register((Module) it.next());
                        }
                        gg0.b = attach$default;
                        ix.a.a(bi1.Info, "✅ Expo Modules v2 installed " + a2.size() + " module(s) on globalThis.expo.modules", null);
                    } catch (Throwable th4) {
                        attach$default.close();
                        throw th4;
                    }
                } catch (Throwable th5) {
                    di1 di1Var3 = ix.a;
                    di1Var3.getClass();
                    di1Var3.a(bi1.Error, "❌ Cannot collect Expo Modules v2 modules: " + th5, th5);
                }
            }
        }
    }
}
