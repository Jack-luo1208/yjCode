package defpackage;

import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.blob.FileReaderModule;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.facebook.react.modules.clipboard.ClipboardModule;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.facebook.react.modules.devtoolsruntimesettings.ReactDevToolsRuntimeSettingsModule;
import com.facebook.react.modules.dialog.DialogModule;
import com.facebook.react.modules.fresco.FrescoModule;
import com.facebook.react.modules.i18nmanager.I18nManagerModule;
import com.facebook.react.modules.image.ImageLoaderModule;
import com.facebook.react.modules.intent.IntentModule;
import com.facebook.react.modules.network.NetworkingModule;
import com.facebook.react.modules.permissions.PermissionsModule;
import com.facebook.react.modules.reactdevtoolssettings.ReactDevToolsSettingsManagerModule;
import com.facebook.react.modules.share.ShareModule;
import com.facebook.react.modules.sound.SoundManagerModule;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.facebook.react.modules.toast.ToastModule;
import com.facebook.react.modules.vibration.VibrationModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.safeareaview.ReactSafeAreaViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactNestedScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.PreparedLayoutTextViewManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.SelectableTextViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import com.facebook.react.views.virtual.view.ReactVirtualViewManager;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class cj1 extends xf implements gd3 {
    public final Map a;

    public cj1() {
        ModuleSpec.Companion companion = ModuleSpec.INSTANCE;
        this.a = tj1.n0(new Pair(ReactDrawerLayoutManager.REACT_CLASS, companion.viewManagerSpec(new ka1(11))), new Pair(ReactHorizontalScrollViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(18))), new Pair(ReactHorizontalScrollContainerViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(19))), new Pair(ReactProgressBarViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(4))), new Pair(ReactSafeAreaViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(5))), new Pair("RCTScrollView", companion.viewManagerSpec(new ka1(6))), new Pair(ReactSwitchManager.REACT_CLASS, companion.viewManagerSpec(new ka1(7))), new Pair(SwipeRefreshLayoutManager.REACT_CLASS, companion.viewManagerSpec(new ka1(8))), new Pair(ReactImageManager.REACT_CLASS, companion.viewManagerSpec(new ka1(9))), new Pair(ReactModalHostManager.REACT_CLASS, companion.viewManagerSpec(new ka1(10))), new Pair(ReactTextInputManager.REACT_CLASS, companion.viewManagerSpec(new ka1(12))), new Pair("RCTText", companion.viewManagerSpec(new ka1(13))), new Pair(SelectableTextViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(14))), new Pair(ReactViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(15))), new Pair(ReactVirtualViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(16))), new Pair(ReactUnimplementedViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(17))));
    }

    @Override // defpackage.gd3
    public final ViewManager a(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        str.getClass();
        ModuleSpec moduleSpec = (ModuleSpec) this.a.get(str);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    @Override // defpackage.gd3
    public final Collection b(ReactApplicationContext reactApplicationContext) {
        return this.a.keySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xf, defpackage.ha2
    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        ReactDrawerLayoutManager reactDrawerLayoutManager = new ReactDrawerLayoutManager();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        int i = 1;
        ReactHorizontalScrollViewManager reactHorizontalScrollViewManager = new ReactHorizontalScrollViewManager(null, i, 0 == true ? 1 : 0);
        ReactHorizontalScrollContainerViewManager reactHorizontalScrollContainerViewManager = new ReactHorizontalScrollContainerViewManager();
        ReactProgressBarViewManager reactProgressBarViewManager = new ReactProgressBarViewManager();
        v92 v92Var = ir0.d;
        return vs.P(reactDrawerLayoutManager, reactHorizontalScrollViewManager, reactHorizontalScrollContainerViewManager, reactProgressBarViewManager, v92Var.useNestedScrollViewAndroid() ? new ReactNestedScrollViewManager(objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0) : new ReactScrollViewManager(objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0), new ReactSwitchManager(), new ReactSafeAreaViewManager(), new SwipeRefreshLayoutManager(), new ReactImageManager(null, null, null, 7, null), new ReactModalHostManager(), new ReactTextInputManager(), v92Var.enablePreparedTextLayout() ? new PreparedLayoutTextViewManager(objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0) : new ReactTextViewManager(null, 1, null), new SelectableTextViewManager(null, 1, null), new ReactViewManager(), new ReactVirtualViewManager(), new ReactUnimplementedViewManager());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.xf
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        String str2;
        str.getClass();
        reactApplicationContext.getClass();
        if (str.equals("AccessibilityInfo")) {
            return new AccessibilityInfoModule(reactApplicationContext);
        }
        pb pbVar = null;
        Object[] objArr = 0;
        if (str.equals("Appearance")) {
            return new AppearanceModule(reactApplicationContext, pbVar, 2, objArr == true ? 1 : 0);
        }
        if (str.equals("AppState")) {
            return new AppStateModule(reactApplicationContext);
        }
        if (str.equals("BlobModule")) {
            return new BlobModule(reactApplicationContext);
        }
        if (str.equals("DevLoadingView")) {
            return new DevLoadingModule(reactApplicationContext);
        }
        FileReaderModule.Companion.getClass();
        str2 = FileReaderModule.NAME;
        if (str.equals(str2)) {
            return new FileReaderModule(reactApplicationContext);
        }
        if (str.equals("Clipboard")) {
            return new ClipboardModule(reactApplicationContext);
        }
        if (str.equals("DialogManagerAndroid")) {
            return new DialogModule(reactApplicationContext);
        }
        if (str.equals(FrescoModule.NAME)) {
            return new FrescoModule(reactApplicationContext, true, (ty0) null);
        }
        if (str.equals("I18nManager")) {
            return new I18nManagerModule(reactApplicationContext);
        }
        if (str.equals("ImageLoader")) {
            return new ImageLoaderModule(reactApplicationContext);
        }
        if (str.equals("ImageStoreManager")) {
            return new ImageStoreManager(reactApplicationContext);
        }
        if (str.equals("IntentAndroid")) {
            return new IntentModule(reactApplicationContext);
        }
        if (str.equals("NativeAnimatedModule")) {
            if (!ir0.d.cxxNativeAnimatedEnabled()) {
                return new NativeAnimatedModule(reactApplicationContext);
            }
        } else {
            if (str.equals("Networking")) {
                return new NetworkingModule(reactApplicationContext);
            }
            if (str.equals("PermissionsAndroid")) {
                return new PermissionsModule(reactApplicationContext);
            }
            if (str.equals("ShareModule")) {
                return new ShareModule(reactApplicationContext);
            }
            if (str.equals("StatusBarManager")) {
                return new StatusBarModule(reactApplicationContext);
            }
            if (str.equals("SoundManager")) {
                return new SoundManagerModule(reactApplicationContext);
            }
            if (str.equals("ToastAndroid")) {
                return new ToastModule(reactApplicationContext);
            }
            if (str.equals("Vibration")) {
                return new VibrationModule(reactApplicationContext);
            }
            if (str.equals("WebSocketModule")) {
                return new WebSocketModule(reactApplicationContext);
            }
            if (str.equals("ReactDevToolsSettingsManager")) {
                return new ReactDevToolsSettingsManagerModule(reactApplicationContext);
            }
            if (str.equals("ReactDevToolsRuntimeSettingsModule")) {
                return new ReactDevToolsRuntimeSettingsModule(reactApplicationContext);
            }
        }
        return null;
    }

    @Override // defpackage.xf
    public final u92 getReactModuleInfoProvider() {
        Class[] clsArr = (Class[]) mc.n0(new Class[]{AccessibilityInfoModule.class, AppearanceModule.class, AppStateModule.class, BlobModule.class, DevLoadingModule.class, FileReaderModule.class, ClipboardModule.class, DialogModule.class, FrescoModule.class, I18nManagerModule.class, ImageLoaderModule.class, ImageStoreManager.class, IntentModule.class, ir0.d.cxxNativeAnimatedEnabled() ? null : NativeAnimatedModule.class, NetworkingModule.class, PermissionsModule.class, ReactDevToolsSettingsManagerModule.class, ReactDevToolsRuntimeSettingsModule.class, ShareModule.class, StatusBarModule.class, SoundManagerModule.class, ToastModule.class, VibrationModule.class, WebSocketModule.class}).toArray(new Class[0]);
        ArrayList arrayList = new ArrayList();
        for (Class cls : clsArr) {
            if (cls.isAnnotationPresent(t92.class)) {
                arrayList.add(cls);
            }
        }
        int j0 = uj1.j0(ws.T(arrayList));
        if (j0 < 16) {
            j0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Class cls2 = (Class) it.next();
            Annotation annotation = cls2.getAnnotation(t92.class);
            if (annotation == null) {
                w82.r("Required value was null.");
                return null;
            }
            t92 t92Var = (t92) annotation;
            String name = t92Var.name();
            String name2 = t92Var.name();
            String name3 = cls2.getName();
            boolean canOverrideExistingModule = t92Var.canOverrideExistingModule();
            boolean needsEagerInit = t92Var.needsEagerInit();
            t92Var.isCxxModule();
            linkedHashMap.put(name, new ReactModuleInfo(name2, name3, canOverrideExistingModule, needsEagerInit, TurboModule.class.isAssignableFrom(cls2)));
        }
        return new ox(linkedHashMap, 2);
    }

    @Override // defpackage.xf
    public final List getViewManagers(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getClass();
        return us.G0(this.a.values());
    }
}
