package defpackage;

import android.app.Activity;
import android.view.MenuItem;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateListener;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class rk implements TracingStateListener, x33, kz2 {
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ rk(ed0 ed0Var, sk skVar, gm gmVar) {
        this.h = ed0Var;
        this.i = skVar;
    }

    public /* synthetic */ rk(Object obj, Object obj2) {
        this.h = obj;
        this.i = obj2;
    }

    @Override // defpackage.x33
    public boolean onMenuItemClick(MenuItem menuItem) {
        Map map = (Map) this.h;
        dv2 dv2Var = (dv2) this.i;
        String str = (String) map.get(Integer.valueOf(menuItem.getItemId()));
        if (str == null) {
            return true;
        }
        dv2Var.invoke(str, menuItem);
        return true;
    }

    @Override // com.facebook.react.devsupport.inspector.TracingStateListener
    public void onStateChanged(TracingState tracingState, boolean z) {
        ReactHostImpl reactHostImpl = (ReactHostImpl) this.h;
        ReactHostInspectorTarget reactHostInspectorTarget = (ReactHostInspectorTarget) this.i;
        AtomicInteger atomicInteger = ReactHostImpl.x;
        tracingState.getClass();
        int i = t82.a[tracingState.ordinal()];
        if (i == 1 || i == 2) {
            if (InspectorFlags.getFrameRecordingEnabled()) {
                FrameTimingsObserver frameTimingsObserver = new FrameTimingsObserver(z, new q(12, reactHostInspectorTarget));
                Activity b = reactHostImpl.b();
                frameTimingsObserver.setCurrentWindow(b != null ? b.getWindow() : null);
                frameTimingsObserver.start();
                reactHostImpl.u = frameTimingsObserver;
                return;
            }
            return;
        }
        if (i != 3) {
            ka1.a();
            return;
        }
        FrameTimingsObserver frameTimingsObserver2 = reactHostImpl.u;
        if (frameTimingsObserver2 != null) {
            frameTimingsObserver2.stop();
        }
        reactHostImpl.u = null;
    }
}
