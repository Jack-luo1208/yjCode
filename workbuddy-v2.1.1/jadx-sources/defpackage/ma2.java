package defpackage;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class ma2 extends TurboModuleManagerDelegate {
    private final List<la2> moduleProviders;
    private final Map<la2, Map<String, ReactModuleInfo>> packageModuleInfos;
    private final boolean shouldEnableLegacyModuleInterop;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma2(final ReactApplicationContext reactApplicationContext, List list, HybridData hybridData) {
        super(hybridData);
        String name;
        reactApplicationContext.getClass();
        list.getClass();
        hybridData.getClass();
        this.moduleProviders = new ArrayList();
        this.packageModuleInfos = new LinkedHashMap();
        v92 v92Var = ir0.d;
        this.shouldEnableLegacyModuleInterop = v92Var.enableBridgelessArchitecture() && v92Var.useTurboModuleInterop();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ha2 ha2Var = (ha2) it.next();
            if (ha2Var instanceof xf) {
                final xf xfVar = (xf) ha2Var;
                la2 la2Var = new la2() { // from class: ia2
                    @Override // defpackage.la2
                    public final NativeModule getModule(String str) {
                        return xf.this.getModule(str, reactApplicationContext);
                    }
                };
                this.moduleProviders.add(la2Var);
                this.packageModuleInfos.put(la2Var, xfVar.getReactModuleInfoProvider().a());
            } else if (this.shouldEnableLegacyModuleInterop) {
                List<NativeModule> createNativeModules = ha2Var.createNativeModules(reactApplicationContext);
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (NativeModule nativeModule : createNativeModules) {
                    Class<?> cls = nativeModule.getClass();
                    t92 t92Var = (t92) cls.getAnnotation(t92.class);
                    if (t92Var == null || (name = t92Var.name()) == null) {
                        name = nativeModule.getName();
                        name.getClass();
                    }
                    String str = name;
                    linkedHashMap2.put(str, t92Var != null ? new ReactModuleInfo(str, cls.getName(), t92Var.canOverrideExistingModule(), true, TurboModule.class.isAssignableFrom(cls)) : new ReactModuleInfo(str, cls.getName(), nativeModule.canOverrideExistingModule(), true, TurboModule.class.isAssignableFrom(cls)));
                    linkedHashMap.put(str, nativeModule);
                }
                la2 la2Var2 = new la2() { // from class: ja2
                    @Override // defpackage.la2
                    public final NativeModule getModule(String str2) {
                        return (NativeModule) linkedHashMap.get(str2);
                    }
                };
                this.moduleProviders.add(la2Var2);
                this.packageModuleInfos.put(la2Var2, linkedHashMap2);
            }
        }
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public List<String> getEagerInitModuleNames() {
        Collection<ReactModuleInfo> collection;
        hg1 g = zk2.g();
        Iterator<la2> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            if (map == null || (collection = map.values()) == null) {
                collection = zc0.h;
            }
            for (ReactModuleInfo reactModuleInfo : collection) {
                if (reactModuleInfo.e && reactModuleInfo.d) {
                    g.add(reactModuleInfo.a);
                }
            }
        }
        return zk2.b(g);
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public NativeModule getLegacyModule(String str) {
        str.getClass();
        if (this.shouldEnableLegacyModuleInterop) {
            NativeModule nativeModule = null;
            for (la2 la2Var : this.moduleProviders) {
                Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(la2Var);
                ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
                if (reactModuleInfo != null && !reactModuleInfo.e && (nativeModule == null || reactModuleInfo.c)) {
                    NativeModule module = la2Var.getModule(str);
                    if (module != null) {
                        nativeModule = module;
                    }
                }
            }
            if (!(nativeModule instanceof TurboModule)) {
                return nativeModule;
            }
        }
        return null;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public TurboModule getModule(String str) {
        str.getClass();
        NativeModule nativeModule = null;
        for (la2 la2Var : this.moduleProviders) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(la2Var);
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.e && (nativeModule == null || reactModuleInfo.c)) {
                NativeModule module = la2Var.getModule(str);
                if (module != null) {
                    nativeModule = module;
                }
            }
        }
        if (!(nativeModule instanceof TurboModule)) {
            return null;
        }
        nativeModule.getClass();
        return (TurboModule) nativeModule;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isLegacyModuleRegistered(String str) {
        str.getClass();
        Iterator<la2> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && !reactModuleInfo.e) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isModuleRegistered(String str) {
        str.getClass();
        Iterator<la2> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.e) {
                return true;
            }
        }
        return false;
    }
}
