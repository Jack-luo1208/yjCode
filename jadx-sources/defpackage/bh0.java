package defpackage;

import android.os.Trace;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.NodesManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bh0 implements EventDispatcher, LifecycleEventListener {
    public final ReactApplicationContext h;
    public final FabricEventEmitter i;
    public final CopyOnWriteArrayList j;
    public final CopyOnWriteArrayList k;
    public final ah0 l;

    public bh0(ReactApplicationContext reactApplicationContext, FabricEventEmitter fabricEventEmitter) {
        reactApplicationContext.getClass();
        this.h = reactApplicationContext;
        this.i = fabricEventEmitter;
        this.j = new CopyOnWriteArrayList();
        this.k = new CopyOnWriteArrayList();
        this.l = new ah0(this);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public final void a(me0 me0Var) {
        me0Var.getClass();
        Iterator it = this.j.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ne0) it.next()).onEventDispatch(me0Var);
        }
        if (me0Var.d()) {
            Trace.beginSection(f00.p0("FabricEventDispatcher.dispatchSynchronous('" + me0Var.i() + "')"));
            try {
                UIManager E = a21.E(this.h);
                if (E instanceof rz2) {
                    ((rz2) E).receiveEvent(me0Var.a, me0Var.b, me0Var.i(), me0Var.a(), me0Var.h(), me0Var.g(), true, me0Var.c);
                } else {
                    ReactSoftExceptionLogger.logSoftException("FabricEventDispatcher", new IllegalStateException("Fabric UIManager expected to implement SynchronousEventReceiver."));
                }
            } finally {
                Trace.endSection();
            }
        } else {
            me0Var.c(this.i);
        }
        me0Var.k();
        c();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public final void b(ne0 ne0Var) {
        this.j.add(ne0Var);
    }

    public final void c() {
        ah0 ah0Var = this.l;
        if (ah0Var.a) {
            return;
        }
        if (!ah0Var.c.h.isOnUiQueueThread()) {
            ah0Var.c.h.runOnUiQueueThread(new x4(20, ah0Var));
            return;
        }
        if (ah0Var.a) {
            return;
        }
        ah0Var.a = true;
        v62 v62Var = v62.f;
        if (v62Var != null) {
            v62Var.b(u62.k, ah0Var.c.l);
        } else {
            w82.r("ReactChoreographer needs to be initialized.");
        }
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public final void d(NodesManager nodesManager) {
        this.j.remove(nodesManager);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        UiThreadUtil.assertOnUiThread();
        this.l.b = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        UiThreadUtil.assertOnUiThread();
        this.l.b = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        c();
        this.l.b = false;
    }
}
