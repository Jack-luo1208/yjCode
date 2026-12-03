package expo.modules.adapters.react;

import android.os.Trace;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import defpackage.a21;
import defpackage.af0;
import defpackage.ao1;
import defpackage.at;
import defpackage.bi1;
import defpackage.bo1;
import defpackage.cg0;
import defpackage.di1;
import defpackage.dj1;
import defpackage.ed3;
import defpackage.f00;
import defpackage.fo1;
import defpackage.gg0;
import defpackage.h10;
import defpackage.i91;
import defpackage.ix;
import defpackage.l11;
import defpackage.lw;
import defpackage.oi3;
import defpackage.st2;
import defpackage.tj1;
import defpackage.uj1;
import defpackage.wu1;
import defpackage.xa;
import defpackage.xc1;
import defpackage.xn1;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JSHeapAccessExecutor;
import io.github.expo.modules.v2.react.ReactRuntime;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class NativeModulesProxy extends ReactContextBaseJavaModule {
    private static final String EXPORTED_METHODS_KEY = "exportedMethods";
    private static final String MODULES_CONSTANTS_KEY = "modulesConstants";
    private static final String NAME = "NativeUnimoduleProxy";
    private static final String UNDEFINED_METHOD_ERROR = "E_UNDEFINED_METHOD";
    private static final String VIEW_MANAGERS_METADATA_KEY = "viewManagersMetadata";
    private Map<String, Object> cachedConstants;
    private xc1 mKotlinInteropModuleRegistry;
    private bo1 mModuleRegistry;

    public NativeModulesProxy(ReactApplicationContext reactApplicationContext, bo1 bo1Var) {
        super(reactApplicationContext);
        this.mModuleRegistry = bo1Var;
        fo1 fo1Var = (fo1) cg0.a.getValue();
        Objects.requireNonNull(fo1Var);
        this.mKotlinInteropModuleRegistry = new xc1(fo1Var, bo1Var, new WeakReference(reactApplicationContext));
    }

    public NativeModulesProxy(ReactApplicationContext reactApplicationContext, bo1 bo1Var, fo1 fo1Var) {
        super(reactApplicationContext);
        this.mModuleRegistry = bo1Var;
        Objects.requireNonNull(fo1Var);
        this.mKotlinInteropModuleRegistry = new xc1(fo1Var, bo1Var, new WeakReference(reactApplicationContext));
    }

    @ReactMethod
    public void callMethod(String str, String str2, ReadableArray readableArray, Promise promise) {
        xc1 xc1Var = this.mKotlinInteropModuleRegistry;
        xc1Var.getClass();
        str.getClass();
        ao1 ao1Var = xc1Var.a.i;
        ao1Var.getClass();
        if (!ao1Var.i.containsKey(str)) {
            promise.reject(UNDEFINED_METHOD_ERROR, st2.l("Method ", str2, " of Java module ", str, " is undefined."));
            return;
        }
        xc1 xc1Var2 = this.mKotlinInteropModuleRegistry;
        i91 i91Var = new i91(promise);
        xc1Var2.getClass();
        str2.getClass();
        readableArray.getClass();
        try {
            xn1 h = xc1Var2.a.i.h(str);
            if (h != null) {
                Object[] array = readableArray.toArrayList().toArray();
                array.getClass();
                h.b(str2, array, i91Var);
            } else {
                throw new IllegalArgumentException(("Trying to call '" + str2 + "' on the non-existing module '" + str + "'").toString());
            }
        } catch (CodedException e) {
            i91Var.f(e);
        } catch (Throwable th) {
            i91Var.f(new UnexpectedException(th));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        Map<String, Object> map = this.cachedConstants;
        if (map != null) {
            return map;
        }
        bo1 bo1Var = this.mModuleRegistry;
        synchronized (bo1Var) {
            if (!bo1Var.c) {
                bo1Var.a();
                bo1Var.c = true;
            }
        }
        xc1 kotlinInteropModuleRegistry = getKotlinInteropModuleRegistry();
        kotlinInteropModuleRegistry.a();
        xa xaVar = kotlinInteropModuleRegistry.a;
        xaVar.getClass();
        Trace.beginSection(f00.p0("[ExpoModulesCore] AppContext.onCreate"));
        try {
            xaVar.i.m();
            Trace.endSection();
            HashMap hashMap = new HashMap(3);
            hashMap.put(MODULES_CONSTANTS_KEY, new HashMap());
            hashMap.put(EXPORTED_METHODS_KEY, new HashMap());
            xc1 xc1Var = this.mKotlinInteropModuleRegistry;
            xc1Var.getClass();
            Trace.beginSection(f00.p0("[ExpoModulesCore] KotlinInteropModuleRegistry.viewManagersMetadata"));
            try {
                ao1 ao1Var = xc1Var.a.i;
                ArrayList arrayList = new ArrayList();
                Iterator it = ao1Var.iterator();
                while (it.hasNext()) {
                    xn1 xn1Var = (xn1) it.next();
                    Map map2 = xn1Var.c.c;
                    ArrayList arrayList2 = new ArrayList(map2.size());
                    for (Map.Entry entry : map2.entrySet()) {
                        String str = (String) entry.getKey();
                        ed3 ed3Var = (ed3) entry.getValue();
                        arrayList2.add(new Pair(a21.h(str, "DEFAULT_MODULE_VIEW") ? xn1Var.c() : xn1Var.c() + "_" + str, uj1.k0(new Pair("propsNames", ed3Var.i))));
                    }
                    at.W(arrayList, arrayList2);
                }
                Map s0 = tj1.s0(arrayList);
                Trace.endSection();
                hashMap.put(VIEW_MANAGERS_METADATA_KEY, s0);
                ix.a.a(bi1.Info, "✅ Constants were exported", null);
                this.cachedConstants = hashMap;
                return hashMap;
            } finally {
            }
        } finally {
        }
    }

    public xc1 getKotlinInteropModuleRegistry() {
        return this.mKotlinInteropModuleRegistry;
    }

    public bo1 getModuleRegistry() {
        return this.mModuleRegistry;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    public ReactApplicationContext getReactContext() {
        return getReactApplicationContext();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        JSHeapAccessExecutor jsHeapAccessExecutor;
        super.invalidate();
        bo1 bo1Var = this.mModuleRegistry;
        bo1Var.getClass();
        ArrayList arrayList = new ArrayList(bo1Var.a.values());
        Iterator it = bo1Var.b.iterator();
        while (it.hasNext()) {
            l11 l11Var = (l11) ((WeakReference) it.next()).get();
            if (l11Var != null) {
                arrayList.add(l11Var);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((l11) it2.next()).e();
        }
        xa xaVar = this.mKotlinInteropModuleRegistry.a;
        xaVar.getClass();
        Trace.beginSection(f00.p0("[ExpoModulesCore] AppContext.onDestroy"));
        try {
            ReactApplicationContext f = xaVar.b.f();
            if (f != null) {
                f.removeLifecycleEventListener(xaVar.d);
                f.removeActivityEventListener(xaVar.d);
            }
            ao1 ao1Var = xaVar.i;
            ao1Var.l(af0.i);
            ao1Var.i.clear();
            di1 di1Var = ix.a;
            bi1 bi1Var = bi1.Info;
            di1Var.a(bi1Var, "✅ ModuleRegistry was destroyed", null);
            wu1.f(xaVar.g, new lw(0));
            wu1.f(xaVar.h, new lw(0));
            wu1.f(xaVar.f, new lw(0));
            synchronized (gg0.a) {
                try {
                    ReactRuntime reactRuntime = gg0.b;
                    if (reactRuntime != null) {
                        reactRuntime.close();
                    }
                    gg0.b = null;
                } finally {
                }
            }
            dj1 dj1Var = xaVar.b;
            JNIDeallocator jNIDeallocator = dj1Var.e;
            try {
                if ((dj1Var.c != null) && (jsHeapAccessExecutor = dj1Var.d().getJsHeapAccessExecutor()) != null) {
                    jsHeapAccessExecutor.invalidate();
                }
                jNIDeallocator.b();
                if (xaVar.c.i != h10.t) {
                    ((oi3) xaVar.c.getValue()).e.b();
                }
                di1Var.a(bi1Var, "✅ AppContext was destroyed", null);
                Trace.endSection();
                di1Var.a(bi1Var, "✅ KotlinInteropModuleRegistry was destroyed", null);
            } catch (Throwable th) {
                jNIDeallocator.b();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }
}
