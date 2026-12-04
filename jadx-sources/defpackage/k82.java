package defpackage;

import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class k82 implements QueueThreadExceptionHandler {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;

    public /* synthetic */ k82(ReactHostImpl reactHostImpl, int i) {
        this.a = i;
        this.b = reactHostImpl;
    }

    public Object a() {
        g13 o;
        int i = this.a;
        ReactHostImpl reactHostImpl = this.b;
        switch (i) {
            case 0:
                il0 il0Var = reactHostImpl.n;
                Executor executor = reactHostImpl.d;
                il0Var.f("getOrCreateReactInstanceTask()", "Start");
                ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_START, 1);
                il0Var.f("getJSBundleLoader()", null);
                reactHostImpl.f.getClass();
                try {
                    g13 g13Var = g13.g;
                    o = ms1.t(reactHostImpl.b.a());
                } catch (Exception e) {
                    g13 g13Var2 = g13.g;
                    o = ms1.o(e);
                }
                int i2 = 0;
                g13 g = o.g(new m82(reactHostImpl, i2), executor);
                g.a(new u82(new q(13, reactHostImpl)), reactHostImpl.e);
                return g.g(new o82(i2), fr0.h);
            default:
                reactHostImpl.n.f("getOrCreateReactInstanceTask()", "Creating BridgelessReactContext");
                return new zj(reactHostImpl.a, reactHostImpl);
        }
    }

    @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
    public void handleException(Exception exc) {
        AtomicInteger atomicInteger = ReactHostImpl.x;
        exc.getClass();
        this.b.g(exc);
    }
}
