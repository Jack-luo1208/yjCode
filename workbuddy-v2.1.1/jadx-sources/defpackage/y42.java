package defpackage;

import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerDetectorViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y42 extends xf implements gd3 {
    public final qz2 a = new qz2(new s5(15));

    @Override // defpackage.gd3
    public final ViewManager a(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        str.getClass();
        ModuleSpec moduleSpec = (ModuleSpec) ((Map) this.a.getValue()).get(str);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    @Override // defpackage.gd3
    public final Collection b(ReactApplicationContext reactApplicationContext) {
        return us.G0(((Map) this.a.getValue()).keySet());
    }

    @Override // defpackage.xf, defpackage.ha2
    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return vs.P(new RNGestureHandlerRootViewManager(), new RNGestureHandlerButtonViewManager(), new RNGestureHandlerDetectorViewManager());
    }

    @Override // defpackage.xf
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        reactApplicationContext.getClass();
        if (str.equals("RNGestureHandlerModule")) {
            return new RNGestureHandlerModule(reactApplicationContext);
        }
        return null;
    }

    @Override // defpackage.xf
    public final u92 getReactModuleInfoProvider() {
        try {
            Object newInstance = Class.forName("com.swmansion.gesturehandler.RNGestureHandlerPackage$$ReactModuleInfoProvider").getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (u92) newInstance;
        } catch (ClassNotFoundException unused) {
            return new c00(1);
        } catch (IllegalAccessException e) {
            w82.l("No ReactModuleInfoProvider for RNGestureHandlerPackage$$ReactModuleInfoProvider", e);
            return null;
        } catch (InstantiationException e2) {
            w82.l("No ReactModuleInfoProvider for RNGestureHandlerPackage$$ReactModuleInfoProvider", e2);
            return null;
        }
    }

    @Override // defpackage.xf
    public final List getViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return us.H0(((Map) this.a.getValue()).values());
    }
}
