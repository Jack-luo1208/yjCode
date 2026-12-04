package defpackage;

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
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerDetectorViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import com.swmansion.reanimated.NativeProxy;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import io.github.expo.kolibri.binary.BinaryTag;
import javax.inject.Provider;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class ka1 implements Provider, g60 {
    public final /* synthetic */ int h;

    public /* synthetic */ ka1(int i) {
        this.h = i;
    }

    public /* synthetic */ ka1(NativeProxy nativeProxy) {
        this.h = 23;
    }

    public static /* synthetic */ void a() {
        throw new qf();
    }

    public static /* synthetic */ void b(int i, Object obj, Object obj2, Object obj3, String str) {
        throw new IllegalArgumentException((str + obj + obj2 + i + obj3).toString());
    }

    public static /* synthetic */ void c(Object obj, Object obj2, String str) {
        throw new AssertionError(str + obj + obj2);
    }

    public static /* synthetic */ void d(String str) {
        throw new RuntimeException(str);
    }

    public static /* synthetic */ void e(String str, Object obj) {
        throw new iy(str + obj);
    }

    public static /* synthetic */ void f(StringBuilder sb, Object obj) {
        sb.append(", ");
        sb.append(obj);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static /* synthetic */ void g(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void h(String str, Object obj) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void i(String str, Object obj) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void j(String str, Object obj) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.inject.Provider
    public Object get() {
        switch (this.h) {
            case 4:
                return new ReactProgressBarViewManager();
            case BinaryTag.DOUBLE /* 5 */:
                return new ReactSafeAreaViewManager();
            case BinaryTag.LIST /* 6 */:
                int i = 1;
                return ir0.d.useNestedScrollViewAndroid() ? new ReactNestedScrollViewManager(null, i, 0 == true ? 1 : 0) : new ReactScrollViewManager(0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
            case BinaryTag.MAP /* 7 */:
                return new ReactSwitchManager();
            case 8:
                return new SwipeRefreshLayoutManager();
            case 9:
                return new ReactImageManager(null, null, null, 7, null);
            case 10:
                return new ReactModalHostManager();
            case 11:
                return new ReactDrawerLayoutManager();
            case 12:
                return new ReactTextInputManager();
            case 13:
                int i2 = 1;
                return ir0.d.enablePreparedTextLayout() ? new PreparedLayoutTextViewManager(null, i2, 0 == true ? 1 : 0) : new ReactTextViewManager(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0);
            case 14:
                return new SelectableTextViewManager(null, 1, 0 == true ? 1 : 0);
            case WorkletsWebSocket.OPCODE_MASK /* 15 */:
                return new ReactViewManager();
            case 16:
                return new ReactVirtualViewManager();
            case 17:
                return new ReactUnimplementedViewManager();
            case 18:
                return new ReactHorizontalScrollViewManager(null, 1, 0 == true ? 1 : 0);
            case 19:
                return new ReactHorizontalScrollContainerViewManager();
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            default:
                return new RNGestureHandlerDetectorViewManager();
            case 27:
                return new RNGestureHandlerRootViewManager();
            case 28:
                return new RNGestureHandlerButtonViewManager();
        }
    }
}
