package defpackage;

import android.content.Context;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class g82 implements ow {
    public final /* synthetic */ int a;
    public final /* synthetic */ ReactHostImpl b;
    public final /* synthetic */ l82 c;
    public final /* synthetic */ String d;

    public /* synthetic */ g82(ReactHostImpl reactHostImpl, l82 l82Var, String str, int i) {
        this.a = i;
        this.b = reactHostImpl;
        this.c = l82Var;
        this.d = str;
    }

    public /* synthetic */ g82(l82 l82Var, ReactHostImpl reactHostImpl, String str) {
        this.a = 2;
        this.c = l82Var;
        this.b = reactHostImpl;
        this.d = str;
    }

    @Override // defpackage.ow
    public final Object a(g13 g13Var) {
        switch (this.a) {
            case 0:
                ReactHostImpl reactHostImpl = this.b;
                l82 l82Var = this.c;
                String str = this.d;
                AtomicInteger atomicInteger = ReactHostImpl.x;
                il0 il0Var = reactHostImpl.n;
                il0Var.f("getOrCreateReloadTask()", "Starting React Native reload");
                ReactInstance reactInstance = (ReactInstance) l82Var.invoke(g13Var, "1: Starting reload");
                reactHostImpl.k(reactInstance);
                zj zjVar = (zj) reactHostImpl.k.b();
                if (zjVar == null) {
                    reactHostImpl.h("getOrCreateReloadTask()", "ReactContext is null. Reload reason: ".concat(str), null);
                }
                if (zjVar != null && ((LifecycleState) reactHostImpl.o.j) == LifecycleState.j) {
                    il0Var.f("getOrCreateReloadTask()", "Calling ReactContext.onHostPause()");
                    zjVar.onHostPause();
                }
                g13 g13Var2 = g13.g;
                return ms1.t(reactInstance);
            case 1:
                ReactHostImpl reactHostImpl2 = this.b;
                l82 l82Var2 = this.c;
                String str2 = this.d;
                AtomicInteger atomicInteger2 = ReactHostImpl.x;
                il0 il0Var2 = reactHostImpl2.n;
                il0Var2.f("getOrCreateDestroyTask()", "Starting React Native destruction");
                ReactInstance reactInstance2 = (ReactInstance) l82Var2.invoke(g13Var, "1: Starting destroy");
                reactHostImpl2.k(reactInstance2);
                zj zjVar2 = (zj) reactHostImpl2.k.b();
                if (zjVar2 == null) {
                    reactHostImpl2.h("getOrCreateDestroyTask()", "ReactContext is null. Destroy reason: ".concat(str2), null);
                }
                il0Var2.f("getOrCreateDestroyTask()", "Move ReactHost to onHostDestroy()");
                reactHostImpl2.o.R0(zjVar2);
                g13 g13Var3 = g13.g;
                return ms1.t(reactInstance2);
            default:
                l82 l82Var3 = this.c;
                ReactHostImpl reactHostImpl3 = this.b;
                String str3 = this.d;
                AtomicInteger atomicInteger3 = ReactHostImpl.x;
                l82Var3.invoke(g13Var, "3: Destroying ReactContext");
                Iterator it = reactHostImpl3.s.iterator();
                while (it.hasNext()) {
                    ((jr0) it.next()).invoke();
                }
                zj zjVar3 = (zj) reactHostImpl3.k.b();
                if (zjVar3 == null) {
                    reactHostImpl3.h("getOrCreateDestroyTask()", "ReactContext is null. Destroy reason: ".concat(str3), null);
                }
                reactHostImpl3.n.f("getOrCreateDestroyTask()", "Destroying MemoryPressureRouter");
                bm1 bm1Var = reactHostImpl3.g;
                Context context = reactHostImpl3.a;
                bm1Var.getClass();
                context.getClass();
                context.getApplicationContext().unregisterComponentCallbacks(bm1Var);
                if (zjVar3 != null) {
                    reactHostImpl3.n.f("getOrCreateDestroyTask()", "Resetting ReactContext ref");
                    reactHostImpl3.k.d();
                    reactHostImpl3.n.f("getOrCreateDestroyTask()", "Destroying ReactContext");
                }
                reactHostImpl3.i(null);
                ni2 ni2Var = ni2.a;
                synchronized (ni2.class) {
                    ni2.b.clear();
                }
                return g13Var;
        }
    }
}
