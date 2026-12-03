package defpackage;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.core.HeadlessJsTaskSupportModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.HashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class px extends xf {
    public final k60 a;
    public final n82 b;

    public px(k60 k60Var, n82 n82Var) {
        k60Var.getClass();
        this.a = k60Var;
        this.b = n82Var;
    }

    @Override // defpackage.xf
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        reactApplicationContext.getClass();
        int hashCode = str.hashCode();
        k60 k60Var = this.a;
        switch (hashCode) {
            case -2013505529:
                if (str.equals("LogBox")) {
                    return new LogBoxModule(reactApplicationContext, k60Var);
                }
                return null;
            case -1633589448:
                if (str.equals("DevSettings")) {
                    return new DevSettingsModule(reactApplicationContext, k60Var);
                }
                return null;
            case -1520650172:
                if (str.equals("DeviceInfo")) {
                    return new DeviceInfoModule(reactApplicationContext);
                }
                return null;
            case -1071344908:
                if (str.equals("DevMenu")) {
                    return new DevMenuModule(reactApplicationContext, k60Var);
                }
                return null;
            case -1037217463:
                if (str.equals("DeviceEventManager")) {
                    return new DeviceEventManagerModule(reactApplicationContext, this.b);
                }
                return null;
            case -790603268:
                if (str.equals("PlatformConstants")) {
                    return new AndroidInfoModule(reactApplicationContext);
                }
                return null;
            case 512434409:
                if (str.equals("ExceptionsManager")) {
                    return new ExceptionsManagerModule(k60Var);
                }
                return null;
            case 881516744:
                if (str.equals("SourceCode")) {
                    return new SourceCodeModule(reactApplicationContext);
                }
                return null;
            case 1256514152:
                if (str.equals("HeadlessJsTaskSupport")) {
                    return new HeadlessJsTaskSupportModule(reactApplicationContext);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // defpackage.xf
    public final u92 getReactModuleInfoProvider() {
        Class[] clsArr = {AndroidInfoModule.class, DeviceInfoModule.class, SourceCodeModule.class, DevMenuModule.class, DevSettingsModule.class, DeviceEventManagerModule.class, LogBoxModule.class, ExceptionsManagerModule.class, HeadlessJsTaskSupportModule.class};
        HashMap hashMap = new HashMap();
        for (int i = 0; i < 9; i++) {
            Class cls = clsArr[i];
            t92 t92Var = (t92) cls.getAnnotation(t92.class);
            if (t92Var != null) {
                String name = t92Var.name();
                String name2 = t92Var.name();
                String name3 = cls.getName();
                boolean canOverrideExistingModule = t92Var.canOverrideExistingModule();
                boolean needsEagerInit = t92Var.needsEagerInit();
                t92Var.isCxxModule();
                hashMap.put(name, new ReactModuleInfo(name2, name3, canOverrideExistingModule, needsEagerInit, TurboModule.class.isAssignableFrom(cls)));
            }
        }
        return new ox(hashMap, 0);
    }
}
