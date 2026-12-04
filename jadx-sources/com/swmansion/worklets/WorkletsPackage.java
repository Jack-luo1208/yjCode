package com.swmansion.worklets;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import defpackage.ox;
import defpackage.t92;
import defpackage.u92;
import defpackage.w82;
import defpackage.xf;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/swmansion/worklets/WorkletsPackage;", "Lxf;", "Lha2;", "<init>", "()V", "", "name", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "Lcom/facebook/react/bridge/NativeModule;", "getModule", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;", "Lu92;", "getReactModuleInfoProvider", "()Lu92;", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WorkletsPackage extends xf {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map getReactModuleInfoProvider$lambda$0(HashMap hashMap) {
        return hashMap;
    }

    @Override // defpackage.xf
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        name.getClass();
        reactContext.getClass();
        if (name.equals("WorkletsModule")) {
            return new WorkletsModule(reactContext);
        }
        return null;
    }

    @Override // defpackage.xf
    public u92 getReactModuleInfoProvider() {
        HashMap hashMap = new HashMap();
        Class cls = new Class[]{WorkletsModule.class}[0];
        Annotation annotation = cls.getAnnotation(t92.class);
        if (annotation == null) {
            w82.r("Required value was null.");
            return null;
        }
        t92 t92Var = (t92) annotation;
        String name = t92Var.name();
        String name2 = t92Var.name();
        String name3 = cls.getName();
        boolean canOverrideExistingModule = t92Var.canOverrideExistingModule();
        boolean needsEagerInit = t92Var.needsEagerInit();
        t92Var.isCxxModule();
        hashMap.put(name, new ReactModuleInfo(name2, name3, canOverrideExistingModule, needsEagerInit, true));
        return new ox(hashMap, 1);
    }
}
