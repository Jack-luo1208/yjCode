package defpackage;

import android.util.Log;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.swmansion.rnscreens.ModalScreenViewManager;
import com.swmansion.rnscreens.ScreenContainerViewManager;
import com.swmansion.rnscreens.ScreenContentWrapperManager;
import com.swmansion.rnscreens.ScreenFooterManager;
import com.swmansion.rnscreens.ScreenStackHeaderConfigViewManager;
import com.swmansion.rnscreens.ScreenStackHeaderSubviewManager;
import com.swmansion.rnscreens.ScreenStackViewManager;
import com.swmansion.rnscreens.ScreenViewManager;
import com.swmansion.rnscreens.ScreensModule;
import com.swmansion.rnscreens.SearchBarManager;
import com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetContentWrapperViewManager;
import com.swmansion.rnscreens.gamma.modals.formsheet.FormSheetHostViewManager;
import com.swmansion.rnscreens.gamma.scrollviewmarker.ScrollViewMarkerViewManager;
import com.swmansion.rnscreens.gamma.stack.header.config.StackHeaderConfigViewManager;
import com.swmansion.rnscreens.gamma.stack.header.subview.StackHeaderSubviewViewManager;
import com.swmansion.rnscreens.gamma.stack.host.StackHostViewManager;
import com.swmansion.rnscreens.gamma.stack.screen.StackScreenViewManager;
import com.swmansion.rnscreens.gamma.tabs.host.TabsHostViewManager;
import com.swmansion.rnscreens.gamma.tabs.screen.TabsScreenViewManager;
import com.swmansion.rnscreens.safearea.SafeAreaViewManager;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import com.th3rdwave.safeareacontext.SafeAreaContextModule;
import com.th3rdwave.safeareacontext.SafeAreaProviderManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class g52 extends xf {
    public final /* synthetic */ int a;

    public /* synthetic */ g52(int i) {
        this.a = i;
    }

    @Override // defpackage.xf, defpackage.ha2
    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        int i = this.a;
        reactApplicationContext.getClass();
        switch (i) {
            case 0:
                ScreenDummyLayoutHelper screenDummyLayoutHelper = new ScreenDummyLayoutHelper();
                screenDummyLayoutHelper.m = cm.c;
                screenDummyLayoutHelper.n = new WeakReference(reactApplicationContext);
                try {
                    System.loadLibrary("react_codegen_rnscreens");
                } catch (UnsatisfiedLinkError unused) {
                    Log.w("ScreenDummyLayoutHelper", "[RNScreens] Failed to load react_codegen_rnscreens library.");
                }
                ScreenDummyLayoutHelper.r = new WeakReference(screenDummyLayoutHelper);
                screenDummyLayoutHelper.b(reactApplicationContext);
                reactApplicationContext.addLifecycleEventListener(screenDummyLayoutHelper);
                LifecycleEventListener lifecycleEventListener = p01.h;
                if (p01.l) {
                    Log.w("[RNScreens]", "InsetObserverProxy registers on new context while it has not been invalidated on the old one. Please report this as issue at https://github.com/software-mansion/react-native-screens/issues");
                }
                p01.l = true;
                reactApplicationContext.addLifecycleEventListener(lifecycleEventListener);
                return vs.P(new ScreenContainerViewManager(), new ScreenViewManager(), new ModalScreenViewManager(), new ScreenStackViewManager(), new ScreenStackHeaderConfigViewManager(), new ScreenStackHeaderSubviewManager(), new SearchBarManager(), new ScreenFooterManager(), new ScreenContentWrapperManager(), new TabsHostViewManager(), new TabsScreenViewManager(), new SafeAreaViewManager(), new StackHostViewManager(), new StackScreenViewManager(), new ScrollViewMarkerViewManager(), new StackHeaderConfigViewManager(), new StackHeaderSubviewViewManager(), new FormSheetHostViewManager(), new FormSheetContentWrapperViewManager());
            default:
                return vs.P(new SafeAreaProviderManager(), new com.th3rdwave.safeareacontext.SafeAreaViewManager());
        }
    }

    @Override // defpackage.xf
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        int i = this.a;
        str.getClass();
        reactApplicationContext.getClass();
        switch (i) {
            case 0:
                if (str.equals("RNSModule")) {
                    return new ScreensModule(reactApplicationContext);
                }
                return null;
            default:
                if (str.equals("RNCSafeAreaContext")) {
                    return new SafeAreaContextModule(reactApplicationContext);
                }
                return null;
        }
    }

    @Override // defpackage.xf
    public final u92 getReactModuleInfoProvider() {
        switch (this.a) {
            case 0:
                return new c00(2);
            default:
                HashMap hashMap = new HashMap();
                Class cls = new Class[]{SafeAreaContextModule.class}[0];
                t92 t92Var = (t92) cls.getAnnotation(t92.class);
                if (t92Var != null) {
                    String name = t92Var.name();
                    String name2 = t92Var.name();
                    String name3 = cls.getName();
                    boolean needsEagerInit = t92Var.needsEagerInit();
                    t92Var.isCxxModule();
                    hashMap.put(name, new ReactModuleInfo(name2, name3, true, needsEagerInit, true));
                }
                return new ox(hashMap, 0);
        }
    }
}
