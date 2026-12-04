package com.swmansion.reanimated;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import com.swmansion.reanimated.ReanimatedPackage;
import com.swmansion.reanimated.view.REASharedTransitionBoundaryManager;
import defpackage.t92;
import defpackage.u92;
import defpackage.uj1;
import defpackage.xf;
import defpackage.zk2;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swmansion/reanimated/ReanimatedPackage;", "Lxf;", "<init>", "()V", "", "name", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Lcom/facebook/react/bridge/NativeModule;", "getModule", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;", "", "Lcom/facebook/react/uimanager/ViewManager;", "createViewManagers", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;", "Lu92;", "getReactModuleInfoProvider", "()Lu92;", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReanimatedPackage extends xf {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map getReactModuleInfoProvider$lambda$0(t92 t92Var, ReactModuleInfo reactModuleInfo) {
        return uj1.k0(new Pair(t92Var.name(), reactModuleInfo));
    }

    @Override // defpackage.xf, defpackage.ha2
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactContext) {
        reactContext.getClass();
        return zk2.w(new REASharedTransitionBoundaryManager());
    }

    @Override // defpackage.xf
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        name.getClass();
        reactContext.getClass();
        if (name.equals(NativeReanimatedModuleSpec.NAME)) {
            return new ReanimatedModule(reactContext);
        }
        return null;
    }

    @Override // defpackage.xf
    public u92 getReactModuleInfoProvider() {
        Annotation annotation = ReanimatedModule.class.getAnnotation(t92.class);
        annotation.getClass();
        final t92 t92Var = (t92) annotation;
        String name = t92Var.name();
        String name2 = ReanimatedModule.class.getName();
        boolean canOverrideExistingModule = t92Var.canOverrideExistingModule();
        boolean needsEagerInit = t92Var.needsEagerInit();
        t92Var.isCxxModule();
        final ReactModuleInfo reactModuleInfo = new ReactModuleInfo(name, name2, canOverrideExistingModule, needsEagerInit, true);
        return new u92() { // from class: ge2
            @Override // defpackage.u92
            public final Map a() {
                Map reactModuleInfoProvider$lambda$0;
                reactModuleInfoProvider$lambda$0 = ReanimatedPackage.getReactModuleInfoProvider$lambda$0(t92.this, reactModuleInfo);
                return reactModuleInfoProvider$lambda$0;
            }
        };
    }
}
