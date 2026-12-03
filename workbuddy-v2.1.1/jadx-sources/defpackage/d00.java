package defpackage;

import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Lazy;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class d00 extends xf implements gd3 {
    public final Lazy a = n20.N(xe1.j, new s5(3));

    @Override // defpackage.gd3
    public final ViewManager a(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        str.getClass();
        ModuleSpec moduleSpec = (ModuleSpec) ((Map) this.a.getValue()).getOrDefault(str, null);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    @Override // defpackage.gd3
    public final Collection b(ReactApplicationContext reactApplicationContext) {
        return ((Map) this.a.getValue()).keySet();
    }

    @Override // defpackage.xf
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        reactApplicationContext.getClass();
        return null;
    }

    @Override // defpackage.xf
    public final u92 getReactModuleInfoProvider() {
        return new c00(0);
    }

    @Override // defpackage.xf
    public final List getViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return us.G0(((Map) this.a.getValue()).values());
    }
}
