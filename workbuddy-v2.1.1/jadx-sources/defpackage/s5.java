package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.HasChildPressedStateDelay;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager;
import com.facebook.soloader.SoLoader;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerDetectorViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import com.swmansion.worklets.networking.Networking;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class s5 implements jr0 {
    public final /* synthetic */ int h;

    public /* synthetic */ s5(int i) {
        this.h = i;
    }

    public /* synthetic */ s5(gr0 gr0Var) {
        this.h = 8;
    }

    @Override // defpackage.jr0
    public final Object invoke() {
        Object cj2Var;
        no0 mCookieHandler_delegate$lambda$0;
        Handler mainHandler_delegate$lambda$0;
        int i = this.h;
        ad0 ad0Var = ad0.h;
        int i2 = 29;
        switch (i) {
            case 0:
                HandlerThread handlerThread = new HandlerThread("FrescoAnimationWorker");
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            case 1:
                BitmapUtil bitmapUtil = BitmapUtil.INSTANCE;
                return new my1(12);
            case 2:
                return Pattern.compile("[-/ ]");
            case 3:
                return uj1.k0(new Pair(DebuggingOverlayManager.REACT_CLASS, ModuleSpec.INSTANCE.viewManagerSpec(new ya())));
            case 4:
                return ad0Var;
            case BinaryTag.DOUBLE /* 5 */:
                try {
                    eg0 eg0Var = fg0.Companion;
                    Object newInstance = fg0.class.getConstructor(null).newInstance(null);
                    newInstance.getClass();
                    return (fo1) newInstance;
                } catch (Exception e) {
                    Log.e("ExpoModulesHelper", "Couldn't get expo modules list.", e);
                    return null;
                }
            case BinaryTag.LIST /* 6 */:
                try {
                    eg0 eg0Var2 = fg0.Companion;
                    Object invoke = fg0.class.getMethod("getPackageList", null).invoke(null, null);
                    invoke.getClass();
                    return us.C0((List) invoke, new hl1(5));
                } catch (Exception e2) {
                    Log.e("ExpoModulesPackage", "Couldn't get expo package list.", e2);
                    return zc0.h;
                }
            case BinaryTag.MAP /* 7 */:
                return new hy0();
            case 8:
                return Boolean.TRUE;
            case 9:
                throw new IllegalStateException("CT type can't be obtain as KType");
            case 10:
                return tj1.n0(new Pair(29, "KeyA"), new Pair(30, "KeyB"), new Pair(31, "KeyC"), new Pair(32, "KeyD"), new Pair(33, "KeyE"), new Pair(34, "KeyF"), new Pair(35, "KeyG"), new Pair(36, "KeyH"), new Pair(37, "KeyI"), new Pair(38, "KeyJ"), new Pair(39, "KeyK"), new Pair(40, "KeyL"), new Pair(41, "KeyM"), new Pair(42, "KeyN"), new Pair(43, "KeyO"), new Pair(44, "KeyP"), new Pair(45, "KeyQ"), new Pair(46, "KeyR"), new Pair(47, "KeyS"), new Pair(48, "KeyT"), new Pair(49, "KeyU"), new Pair(50, "KeyV"), new Pair(51, "KeyW"), new Pair(52, "KeyX"), new Pair(53, "KeyY"), new Pair(54, "KeyZ"), new Pair(7, "Digit0"), new Pair(8, "Digit1"), new Pair(9, "Digit2"), new Pair(10, "Digit3"), new Pair(11, "Digit4"), new Pair(12, "Digit5"), new Pair(13, "Digit6"), new Pair(14, "Digit7"), new Pair(15, "Digit8"), new Pair(16, "Digit9"), new Pair(66, "Enter"), new Pair(62, "Space"), new Pair(61, "Tab"), new Pair(67, "Backspace"), new Pair(111, "Escape"), new Pair(59, "ShiftLeft"), new Pair(60, "ShiftRight"), new Pair(113, "ControlLeft"), new Pair(114, "ControlRight"), new Pair(57, "AltLeft"), new Pair(58, "AltRight"), new Pair(117, "MetaLeft"), new Pair(118, "MetaRight"), new Pair(19, "ArrowUp"), new Pair(20, "ArrowDown"), new Pair(21, "ArrowLeft"), new Pair(22, "ArrowRight"), new Pair(23, "Enter"));
            case 11:
                return tj1.n0(new Pair(66, "Enter"), new Pair(23, "Enter"), new Pair(62, " "), new Pair(61, "Tab"), new Pair(67, "Backspace"), new Pair(111, "Escape"), new Pair(59, "Shift"), new Pair(60, "Shift"), new Pair(113, "Control"), new Pair(114, "Control"), new Pair(57, "Alt"), new Pair(58, "Alt"), new Pair(117, "Meta"), new Pair(118, "Meta"), new Pair(19, "ArrowUp"), new Pair(20, "ArrowDown"), new Pair(21, "ArrowLeft"), new Pair(22, "ArrowRight"));
            case 12:
                try {
                    return HasChildPressedStateDelay.class.getMethod("setHasChildPressedStateDelay", Boolean.class);
                } catch (ReflectiveOperationException unused) {
                    return null;
                }
            case 13:
                mCookieHandler_delegate$lambda$0 = Networking.mCookieHandler_delegate$lambda$0();
                return mCookieHandler_delegate$lambda$0;
            case 14:
                return ad0Var;
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                ModuleSpec.Companion companion = ModuleSpec.INSTANCE;
                return tj1.n0(new Pair(RNGestureHandlerRootViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(27))), new Pair(RNGestureHandlerButtonViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(28))), new Pair(RNGestureHandlerDetectorViewManager.REACT_CLASS, companion.viewManagerSpec(new ka1(i2))));
            case 16:
                l20 l20Var = k80.a;
                return wu1.a(zi1.a);
            case 17:
                return new v92();
            case 18:
                ym2 ym2Var = ScreenDummyLayoutHelper.q;
                return "[RNScreens] ReactContext missing in onHostResume! This should not happen.";
            case 19:
                throw new IllegalStateException("Star projection doesn't have type");
            case 20:
                mainHandler_delegate$lambda$0 = UiThreadUtil.mainHandler_delegate$lambda$0();
                return mainHandler_delegate$lambda$0;
            default:
                try {
                    cj2Var = Boolean.valueOf(SoLoader.m("expo-modules-worklets"));
                } catch (Throwable th) {
                    cj2Var = new cj2(th);
                }
                return Boolean.valueOf(!(cj2Var instanceof cj2));
        }
    }
}
