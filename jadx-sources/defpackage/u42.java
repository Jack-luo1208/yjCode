package defpackage;

import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.swmansion.reanimated.NodesManager;
import com.swmansion.reanimated.ReanimatedModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class u42 implements tu1 {
    public final ReactApplicationContext a;
    public final uz1 b = new uz1(4, false);

    public u42(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
    }

    public final void a(String str, WritableMap writableMap) {
        JavaScriptModule jSModule = this.a.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        jSModule.getClass();
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule).emit(str, writableMap);
    }

    public final void b(me0 me0Var) {
        NodesManager mNodesManager;
        uz1 uz1Var = this.b;
        if (((ReanimatedModule) uz1Var.i) == null) {
            uz1Var.i = (ReanimatedModule) this.a.getNativeModule(ReanimatedModule.class);
        }
        ReanimatedModule reanimatedModule = (ReanimatedModule) uz1Var.i;
        if (reanimatedModule == null || (mNodesManager = reanimatedModule.getMNodesManager()) == null) {
            return;
        }
        mNodesManager.onEventDispatch(me0Var);
    }
}
