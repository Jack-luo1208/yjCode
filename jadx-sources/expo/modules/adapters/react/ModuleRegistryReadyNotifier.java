package expo.modules.adapters.react;

import com.facebook.react.bridge.BaseJavaModule;
import defpackage.bo1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ModuleRegistryReadyNotifier extends BaseJavaModule {
    private bo1 mModuleRegistry;

    public ModuleRegistryReadyNotifier(bo1 bo1Var) {
        this.mModuleRegistry = bo1Var;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ModuleRegistryReadyNotifier";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        bo1 bo1Var = this.mModuleRegistry;
        synchronized (bo1Var) {
            if (!bo1Var.c) {
                bo1Var.a();
                bo1Var.c = true;
            }
        }
    }
}
