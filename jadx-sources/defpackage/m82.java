package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.facebook.react.runtime.ReactInstance;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class m82 implements ow {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;

    public /* synthetic */ m82(ReactHostImpl reactHostImpl, int i) {
        this.a = i;
        this.b = reactHostImpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, q82] */
    @Override // defpackage.ow
    public final Object a(g13 g13Var) {
        int i = this.a;
        s82 s82Var = null;
        final ReactHostImpl reactHostImpl = this.b;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.x;
                Object d = g13Var.d();
                if (d != null) {
                    JSBundleLoader jSBundleLoader = (JSBundleLoader) d;
                    vj vjVar = reactHostImpl.k;
                    k60 k60Var = reactHostImpl.f;
                    il0 il0Var = reactHostImpl.n;
                    zj zjVar = (zj) vjVar.c(new k82(reactHostImpl, 1 == true ? 1 : 0));
                    zjVar.setJSExceptionHandler(k60Var);
                    il0Var.f("getOrCreateReactInstanceTask()", "Creating ReactInstance");
                    hg0 hg0Var = reactHostImpl.b;
                    ComponentFactory componentFactory = reactHostImpl.c;
                    k60 k60Var2 = reactHostImpl.f;
                    k82 k82Var = new k82(reactHostImpl, 2);
                    if (reactHostImpl.t == null && InspectorFlags.getFuseboxEnabled()) {
                        ReactHostInspectorTarget reactHostInspectorTarget = new ReactHostInspectorTarget(reactHostImpl);
                        reactHostInspectorTarget.registerTracingStateListener(new rk(reactHostImpl, reactHostInspectorTarget));
                        reactHostImpl.t = reactHostInspectorTarget;
                    }
                    ReactInstance reactInstance = new ReactInstance(zjVar, hg0Var, componentFactory, k60Var2, k82Var, reactHostImpl.t);
                    reactHostImpl.j = reactInstance;
                    final WeakReference weakReference = new WeakReference(reactInstance);
                    ?? r7 = new MemoryPressureListener() { // from class: q82
                        @Override // com.facebook.react.bridge.MemoryPressureListener
                        public final void handleMemoryPressure(int i2) {
                            ReactHostImpl.this.d.execute(new g00(i2, 2, weakReference));
                        }
                    };
                    reactHostImpl.p = r7;
                    CopyOnWriteArrayList copyOnWriteArrayList = reactHostImpl.g.h;
                    if (!copyOnWriteArrayList.contains(r7)) {
                        copyOnWriteArrayList.add(r7);
                    }
                    reactInstance.e.getNativeModulesQueueThread().runOnQueue(new ek1(11, reactInstance));
                    il0Var.f("getOrCreateReactInstanceTask()", "Loading JS Bundle");
                    Trace.beginSection(f00.p0("ReactInstance.loadJSBundle"));
                    jSBundleLoader.loadScript(new g92(reactInstance));
                    Trace.endSection();
                    il0Var.f("getOrCreateReactInstanceTask()", "DevSupportManager.onNewReactContextCreated()");
                    k60Var.getClass();
                    zjVar.runOnJSQueueThread(new t5(5));
                    s82Var = new s82(reactInstance, zjVar, reactHostImpl.v != null);
                } else {
                    w82.r("Required value was null.");
                }
                return s82Var;
            default:
                AtomicInteger atomicInteger2 = ReactHostImpl.x;
                if (!g13Var.f()) {
                    return g13Var;
                }
                Exception c = g13Var.c();
                if (c != null) {
                    reactHostImpl.b.b(c);
                    return reactHostImpl.e("Reload failed");
                }
                w82.r("Required value was null.");
                return null;
        }
    }
}
