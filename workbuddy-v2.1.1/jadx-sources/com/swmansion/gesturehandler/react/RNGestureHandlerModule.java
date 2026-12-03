package com.swmansion.gesturehandler.react;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.turbomodule.core.interfaces.BindingsInstallerHolder;
import com.facebook.react.turbomodule.core.interfaces.TurboModuleWithJSIBindings;
import com.facebook.soloader.SoLoader;
import com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec;
import defpackage.b52;
import defpackage.jk;
import defpackage.st2;
import defpackage.t92;
import defpackage.tx2;
import defpackage.u42;
import defpackage.ut0;
import defpackage.v42;
import defpackage.w42;
import defpackage.w82;
import defpackage.x42;
import defpackage.z42;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001RB\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u0010\u001a\u00020\u000f\"\b\b\u0000\u0010\b*\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0082 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H\u0082 ¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bH\u0082 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000fH\u0082 ¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b$\u0010%J'\u0010(\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"H\u0017¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b,\u0010+J\u001f\u0010.\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010-\u001a\u00020\rH\u0017¢\u0006\u0004\b.\u0010+J\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000fH\u0017¢\u0006\u0004\b1\u0010\u001fJ\u000f\u00102\u001a\u00020\u001bH\u0017¢\u0006\u0004\b2\u0010\u001dJ\u001f\u00103\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0007¢\u0006\u0004\b3\u0010\u0014J\u000f\u00104\u001a\u00020\u0018H\u0016¢\u0006\u0004\b4\u0010\u001aJ\u000f\u00105\u001a\u00020\"H\u0017¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u0010\u001fJ\u0015\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u000f2\u0006\u00109\u001a\u000208¢\u0006\u0004\b<\u0010;R\u0014\u0010=\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u0002080E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010H\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\bH\u0010I\u0012\u0004\bJ\u0010\u001fR\u0016\u0010K\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020M8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006S"}, d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;", "Lcom/swmansion/gesturehandler/NativeRNGestureHandlerModuleSpec;", "Lcom/facebook/react/turbomodule/core/interfaces/TurboModuleWithJSIBindings;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lut0;", "T", "", "handlerName", "", "handlerTag", "Lcom/facebook/react/bridge/ReadableMap;", "config", "", "createGestureHandlerHelper", "(Ljava/lang/String;ILcom/facebook/react/bridge/ReadableMap;)V", "newState", "setGestureStateSync", "(II)V", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "Lcom/facebook/react/turbomodule/core/interfaces/BindingsInstallerHolder;", "getBindingsInstallerCxx", "()Lcom/facebook/react/turbomodule/core/interfaces/BindingsInstallerHolder;", "", "installUIRuntimeBindingsNative", "()Z", "invalidateNative", "()V", "getName", "()Ljava/lang/String;", "", "handlerTagDouble", "createGestureHandler", "(Ljava/lang/String;DLcom/facebook/react/bridge/ReadableMap;)V", "viewTagDouble", "actionTypeDouble", "attachGestureHandler", "(DDD)V", "setGestureHandlerConfig", "(DLcom/facebook/react/bridge/ReadableMap;)V", "updateGestureHandlerConfig", "relations", "configureRelations", "dropGestureHandler", "(D)V", "flushOperations", "installUIRuntimeBindings", "setGestureHandlerState", "getBindingsInstaller", "getModuleId", "()D", "invalidate", "Lb52;", "root", "registerRootHelper", "(Lb52;)V", "unregisterRootHelper", "moduleId", "I", "Lu42;", "eventDispatcher", "Lu42;", "Lw42;", "interactionManager", "Lw42;", "", "roots", "Ljava/util/List;", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "uiRuntimeDecorated", "Z", "Lz42;", "getRegistry", "()Lz42;", "registry", "Companion", "x42", "react-native-gesture-handler_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "RNGestureHandlerModule")
/* loaded from: classes.dex */
public final class RNGestureHandlerModule extends NativeRNGestureHandlerModuleSpec implements TurboModuleWithJSIBindings {
    public static final String NAME = "RNGestureHandlerModule";
    private static int nextModuleId;
    private final u42 eventDispatcher;
    private final w42 interactionManager;
    private HybridData mHybridData;
    private final int moduleId;
    private final List<b52> roots;
    private boolean uiRuntimeDecorated;
    public static final x42 Companion = new x42();
    private static final Map<Integer, z42> registries = new LinkedHashMap();
    private static final Map<Integer, WeakReference<RNGestureHandlerModule>> modules = new ConcurrentHashMap();

    static {
        SoLoader.m("gesturehandler");
    }

    public RNGestureHandlerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        int i = nextModuleId;
        nextModuleId = i + 1;
        this.moduleId = i;
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        reactApplicationContext2.getClass();
        this.eventDispatcher = new u42(reactApplicationContext2);
        this.interactionManager = new w42();
        this.roots = new ArrayList();
        this.mHybridData = initHybrid();
        registries.put(Integer.valueOf(i), new z42());
        modules.put(Integer.valueOf(i), new WeakReference<>(this));
    }

    private final <T extends ut0> void createGestureHandlerHelper(String handlerName, int handlerTag, ReadableMap config) {
        tx2 tx2Var;
        if (getRegistry().f(handlerTag) != null) {
            w82.r(st2.g("Handler with tag ", handlerTag, " already exists. Please ensure that no Gesture instance is used across multiple GestureDetectors."));
            return;
        }
        handlerName.getClass();
        int i = 0;
        while (true) {
            if (i >= 9) {
                tx2Var = null;
                break;
            }
            tx2Var = v42.a[i];
            if (tx2Var.E().equals(handlerName)) {
                break;
            } else {
                i++;
            }
        }
        if (tx2Var == null) {
            w82.g("Invalid handler name ".concat(handlerName));
            return;
        }
        ut0 u = tx2Var.u(getReactApplicationContext());
        u.d = handlerTag;
        u.G = this.eventDispatcher;
        getRegistry().h(u);
        this.interactionManager.a(u, config);
        u.C();
        tx2Var.Z(u, config);
    }

    private final native BindingsInstallerHolder getBindingsInstallerCxx();

    private static /* synthetic */ void getMHybridData$annotations() {
    }

    private final z42 getRegistry() {
        z42 z42Var = registries.get(Integer.valueOf(this.moduleId));
        z42Var.getClass();
        return z42Var;
    }

    private final native HybridData initHybrid();

    private final native boolean installUIRuntimeBindingsNative();

    private final native void invalidateNative();

    /* JADX INFO: Access modifiers changed from: private */
    public final void setGestureStateSync(int handlerTag, int newState) {
        UiThreadUtil.assertOnUiThread();
        ut0 f = getRegistry().f(handlerTag);
        if (f != null) {
            int i = f.h;
            if (i != 0 || f.b > 0) {
                if (newState == 4) {
                    if (f.b > 0 && i == 0) {
                        f.d();
                    }
                    if (f.h != 2) {
                        return;
                    }
                }
                if (newState == 1) {
                    f.m();
                    return;
                }
                if (newState == 2) {
                    f.d();
                    return;
                }
                if (newState == 3) {
                    f.e();
                } else if (newState == 4) {
                    f.a(true);
                } else {
                    if (newState != 5) {
                        return;
                    }
                    f.k();
                }
            }
        }
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void attachGestureHandler(double handlerTagDouble, double viewTagDouble, double actionTypeDouble) {
        int i = (int) handlerTagDouble;
        if (getRegistry().a(i, (int) viewTagDouble, (int) actionTypeDouble, null)) {
            return;
        }
        w82.g(st2.g("Handler with tag ", i, " does not exists"));
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void configureRelations(double handlerTagDouble, ReadableMap relations) {
        relations.getClass();
        int i = (int) handlerTagDouble;
        ut0 f = getRegistry().f(i);
        if (f == null) {
            return;
        }
        w42 w42Var = this.interactionManager;
        w42Var.a.remove(i);
        w42Var.b.remove(i);
        w42Var.c.remove(i);
        this.interactionManager.a(f, relations);
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void createGestureHandler(String handlerName, double handlerTagDouble, ReadableMap config) {
        handlerName.getClass();
        config.getClass();
        createGestureHandlerHelper(handlerName, (int) handlerTagDouble, config);
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void dropGestureHandler(double handlerTagDouble) {
        int i = (int) handlerTagDouble;
        w42 w42Var = this.interactionManager;
        w42Var.a.remove(i);
        w42Var.b.remove(i);
        w42Var.c.remove(i);
        getRegistry().e(i);
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void flushOperations() {
    }

    @Override // com.facebook.react.turbomodule.core.interfaces.TurboModuleWithJSIBindings
    public BindingsInstallerHolder getBindingsInstaller() {
        return getBindingsInstallerCxx();
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod(isBlockingSynchronousMethod = true)
    public double getModuleId() {
        return this.moduleId;
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNGestureHandlerModule";
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public boolean installUIRuntimeBindings() {
        if (!this.uiRuntimeDecorated) {
            this.uiRuntimeDecorated = installUIRuntimeBindingsNative();
        }
        return this.uiRuntimeDecorated;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        z42 registry = getRegistry();
        synchronized (registry) {
            registry.a.clear();
            registry.b.clear();
            registry.c.clear();
        }
        w42 w42Var = this.interactionManager;
        w42Var.a.clear();
        w42Var.b.clear();
        w42Var.c.clear();
        synchronized (this.roots) {
            while (!this.roots.isEmpty()) {
                this.roots.size();
                this.roots.get(0).b();
                this.roots.size();
            }
        }
        registries.remove(Integer.valueOf(this.moduleId));
        modules.remove(Integer.valueOf(this.moduleId));
        invalidateNative();
        super.invalidate();
    }

    public final void registerRootHelper(b52 root) {
        root.getClass();
        synchronized (this.roots) {
            this.roots.contains(root);
            this.roots.add(root);
        }
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void setGestureHandlerConfig(double handlerTagDouble, ReadableMap config) {
        tx2 tx2Var;
        config.getClass();
        ut0 f = getRegistry().f((int) handlerTagDouble);
        if (f == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= 9) {
                tx2Var = null;
                break;
            }
            tx2Var = v42.a[i];
            if (tx2Var.G().equals(f.getClass())) {
                break;
            } else {
                i++;
            }
        }
        if (tx2Var == null) {
            return;
        }
        f.C();
        tx2Var.Z(f, config);
    }

    public final void setGestureHandlerState(int handlerTag, int newState) {
        if (UiThreadUtil.isOnUiThread()) {
            setGestureStateSync(handlerTag, newState);
        } else {
            UiThreadUtil.runOnUiThread(new jk(this, handlerTag, newState, 2));
        }
    }

    public final void unregisterRootHelper(b52 root) {
        root.getClass();
        synchronized (this.roots) {
            this.roots.remove(root);
        }
    }

    @Override // com.swmansion.gesturehandler.NativeRNGestureHandlerModuleSpec
    @ReactMethod
    public void updateGestureHandlerConfig(double handlerTagDouble, ReadableMap config) {
        tx2 tx2Var;
        config.getClass();
        ut0 f = getRegistry().f((int) handlerTagDouble);
        if (f == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= 9) {
                tx2Var = null;
                break;
            }
            tx2Var = v42.a[i];
            if (tx2Var.G().equals(f.getClass())) {
                break;
            } else {
                i++;
            }
        }
        if (tx2Var == null) {
            return;
        }
        tx2Var.Z(f, config);
    }
}
