package com.swmansion.worklets;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class NativeWorkletsModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "WorkletsModule";

    public NativeWorkletsModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "WorkletsModule";
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean installTurboModule(boolean z);

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean prepareBundleMode();

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean start();

    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean toggleSlowAnimationsOnUIRuntime();
}
