package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b52 {
    public final ReactContext a;
    public final int b;
    public final wt0 c;
    public final a52 d;
    public final ViewGroup e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    public b52(ReactContext reactContext, c52 c52Var, int i) {
        Map map;
        this.a = reactContext;
        this.b = i;
        RNGestureHandlerModule.Companion.getClass();
        map = RNGestureHandlerModule.registries;
        z42 z42Var = (z42) map.get(Integer.valueOf(i));
        if (z42Var == null) {
            throw new Exception(jv1.d(i, "Tried to access a non-existent registry for module "));
        }
        UiThreadUtil.assertOnUiThread();
        int id = c52Var.getId();
        NativeModule nativeModule = reactContext.getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        nativeModule.getClass();
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        UiThreadUtil.assertOnUiThread();
        ViewParent viewParent = c52Var;
        while (viewParent != null && !(viewParent instanceof tj2)) {
            viewParent = viewParent.getParent();
        }
        if (viewParent == null) {
            w82.f(c52Var, " has not been mounted under ReactRootView", "View ");
            throw null;
        }
        ViewGroup viewGroup = (ViewGroup) viewParent;
        this.e = viewGroup;
        Log.i("ReactNative", "[GESTURE HANDLER] Initialize gesture handler for root view " + viewGroup);
        wt0 wt0Var = new wt0(c52Var, z42Var, new ms1(25), viewGroup, new uz1(1, this));
        wt0Var.e = 0.01f;
        this.c = wt0Var;
        a52 a52Var = new a52(this, -id);
        this.d = a52Var;
        z42Var.h(a52Var);
        z42Var.a(a52Var.d, id, 0, null);
        rNGestureHandlerModule.registerRootHelper(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
    
        if (r4 != 7) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c6 A[Catch: all -> 0x00d0, LOOP:0: B:13:0x00c0->B:15:0x00c6, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:12:0x00b9, B:13:0x00c0, B:15:0x00c6), top: B:11:0x00b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b52.a(android.view.MotionEvent):boolean");
    }

    public final void b() {
        Map map;
        RNGestureHandlerModule.Companion.getClass();
        map = RNGestureHandlerModule.registries;
        int i = this.b;
        z42 z42Var = (z42) map.get(Integer.valueOf(i));
        if (z42Var == null) {
            throw new Exception(jv1.d(i, "Tried to access a non-existent registry for module "));
        }
        Log.i("ReactNative", "[GESTURE HANDLER] Tearing down gesture handler registered for root view " + this.e);
        NativeModule nativeModule = ((v23) this.a).a.getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        nativeModule.getClass();
        a52 a52Var = this.d;
        a52Var.getClass();
        z42Var.e(a52Var.d);
        ((RNGestureHandlerModule) nativeModule).unregisterRootHelper(this);
    }
}
