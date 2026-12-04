package defpackage;

import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class h82 implements ow {
    public final /* synthetic */ int a;
    public final /* synthetic */ l82 b;
    public final /* synthetic */ ReactHostImpl c;

    public /* synthetic */ h82(l82 l82Var, ReactHostImpl reactHostImpl, int i) {
        this.a = i;
        this.b = l82Var;
        this.c = reactHostImpl;
    }

    @Override // defpackage.ow
    public final Object a(g13 g13Var) {
        switch (this.a) {
            case 0:
                l82 l82Var = this.b;
                ReactHostImpl reactHostImpl = this.c;
                AtomicInteger atomicInteger = ReactHostImpl.x;
                ReactInstance reactInstance = (ReactInstance) l82Var.invoke(g13Var, "2: Surface shutdown");
                if (reactInstance == null) {
                    reactHostImpl.h("getOrCreateReloadTask()", "Skipping surface shutdown: ReactInstance null", null);
                } else {
                    reactHostImpl.j("getOrCreateReloadTask()", reactInstance);
                }
                return g13Var;
            case 1:
                l82 l82Var2 = this.b;
                ReactHostImpl reactHostImpl2 = this.c;
                AtomicInteger atomicInteger2 = ReactHostImpl.x;
                l82Var2.invoke(g13Var, "3: Destroying ReactContext");
                CopyOnWriteArrayList copyOnWriteArrayList = reactHostImpl2.s;
                vj vjVar = reactHostImpl2.k;
                il0 il0Var = reactHostImpl2.n;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((jr0) it.next()).invoke();
                }
                q82 q82Var = reactHostImpl2.p;
                if (q82Var != null) {
                    il0Var.f("getOrCreateReloadTask()", "Removing memory pressure listener");
                    bm1 bm1Var = reactHostImpl2.g;
                    bm1Var.getClass();
                    bm1Var.h.remove(q82Var);
                }
                if (((zj) vjVar.b()) != null) {
                    il0Var.f("getOrCreateReloadTask()", "Resetting ReactContext ref");
                    vjVar.d();
                    il0Var.f("getOrCreateReloadTask()", "Destroying ReactContext");
                }
                return g13Var;
            case 2:
                l82 l82Var3 = this.b;
                ReactHostImpl reactHostImpl3 = this.c;
                il0 il0Var2 = reactHostImpl3.n;
                AtomicInteger atomicInteger3 = ReactHostImpl.x;
                ReactInstance reactInstance2 = (ReactInstance) l82Var3.invoke(g13Var, "4: Destroying ReactInstance");
                if (reactInstance2 == null) {
                    reactHostImpl3.h("getOrCreateReloadTask()", "Skipping ReactInstance.destroy(): ReactInstance null", null);
                } else {
                    il0Var2.f("getOrCreateReloadTask()", "Resetting ReactInstance ptr");
                    reactHostImpl3.j = null;
                    il0Var2.f("getOrCreateReloadTask()", "Destroying ReactInstance");
                    reactInstance2.c();
                }
                il0Var2.f("getOrCreateReloadTask()", "Resetting start task ref");
                il0Var2.f("getOrCreateReactInstanceTask()", null);
                return (g13) reactHostImpl3.i.c(new k82(reactHostImpl3, 0));
            case 3:
                l82 l82Var4 = this.b;
                ReactHostImpl reactHostImpl4 = this.c;
                AtomicInteger atomicInteger4 = ReactHostImpl.x;
                ReactInstance reactInstance3 = (ReactInstance) l82Var4.invoke(g13Var, "5: Restarting surfaces");
                if (reactInstance3 == null) {
                    reactHostImpl4.h("getOrCreateReloadTask()", "Skipping surface restart: ReactInstance null", null);
                } else {
                    reactHostImpl4.n.f("getOrCreateReloadTask()", "Restarting previously running React Native Surfaces");
                    synchronized (reactHostImpl4.h) {
                        Iterator it2 = reactHostImpl4.h.iterator();
                        while (it2.hasNext()) {
                            reactInstance3.g((wb2) it2.next());
                        }
                    }
                }
                return g13Var;
            case 4:
                l82 l82Var5 = this.b;
                ReactHostImpl reactHostImpl5 = this.c;
                AtomicInteger atomicInteger5 = ReactHostImpl.x;
                ReactInstance reactInstance4 = (ReactInstance) l82Var5.invoke(g13Var, "2: Stopping surfaces");
                if (reactInstance4 == null) {
                    reactHostImpl5.h("getOrCreateDestroyTask()", "Skipping surface shutdown: ReactInstance null", null);
                } else {
                    reactHostImpl5.j("getOrCreateDestroyTask()", reactInstance4);
                    synchronized (reactHostImpl5.h) {
                        reactHostImpl5.h.clear();
                    }
                }
                return g13Var;
            default:
                l82 l82Var6 = this.b;
                ReactHostImpl reactHostImpl6 = this.c;
                il0 il0Var3 = reactHostImpl6.n;
                AtomicInteger atomicInteger6 = ReactHostImpl.x;
                ReactInstance reactInstance5 = (ReactInstance) l82Var6.invoke(g13Var, "4: Destroying ReactInstance");
                if (reactInstance5 == null) {
                    reactHostImpl6.h("getOrCreateDestroyTask()", "Skipping ReactInstance.destroy(): ReactInstance null", null);
                } else {
                    il0Var3.f("getOrCreateDestroyTask()", "Resetting ReactInstance ptr");
                    reactHostImpl6.j = null;
                    il0Var3.f("getOrCreateDestroyTask()", "Destroying ReactInstance");
                    reactInstance5.c();
                }
                il0Var3.f("getOrCreateDestroyTask()", "Resetting start/destroy task ref");
                reactHostImpl6.w = null;
                return g13Var;
        }
    }
}
