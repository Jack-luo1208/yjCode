package defpackage;

import android.os.Bundle;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class j81 implements oe0, pe0 {
    public final pe0 a;
    public final WeakReference b;

    public j81(pe0 pe0Var, WeakReference weakReference) {
        this.a = pe0Var;
        this.b = weakReference;
    }

    @Override // defpackage.oe0
    public void c(Map map) {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.b.get();
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = reactApplicationContext != null ? (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class) : null;
        if (rCTDeviceEventEmitter != null) {
            rCTDeviceEventEmitter.emit("downloadProgress", is1.v(map, jj1.n));
        }
    }

    @Override // defpackage.pe0
    public void d(String str, Bundle bundle) {
        this.a.d(str, bundle);
    }
}
