package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateListener;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import java.io.IOException;
import java.util.Map;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class w82 implements TracingStateListener, UIConstantsProviderBinding.DefaultEventTypesProvider, UIManagerProvider, h23 {
    public static final w82 i = new w82(19);
    public static final w82 j = new w82(20);
    public static final w82 k = new w82(21);
    public static final w82 l = new w82(22);
    public static final w82 m = new w82(23);
    public final /* synthetic */ int h;

    public /* synthetic */ w82(int i2) {
        this.h = i2;
    }

    public /* synthetic */ w82(xw1 xw1Var) {
        this.h = 0;
    }

    public static /* synthetic */ void a() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void b(int i2, int i3) {
        throw new IndexOutOfBoundsException("Index: " + i2 + ((Object) ", Size: ") + i3);
    }

    public static /* synthetic */ void c(int i2, String str) {
        throw new IllegalStateException((str + i2).toString());
    }

    public static /* synthetic */ void d(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    public static /* synthetic */ void e(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void g(String str) {
        throw new JSApplicationIllegalArgumentException(str);
    }

    public static /* synthetic */ void h(String str, double d) {
        throw new IllegalArgumentException((str + d + ((Object) ".")).toString());
    }

    public static /* synthetic */ void i(String str, int i2, Object obj, int i3) {
        throw new IndexOutOfBoundsException(str + i2 + obj + i3 + ((Object) ")."));
    }

    public static /* synthetic */ void j(String str, Object obj) {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void l(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void m(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void n(String str) {
        throw new bk(str);
    }

    public static /* synthetic */ void o(String str, Object obj) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void p(String str, Object obj, Object obj2, Object obj3) {
        throw new iy(str + obj + obj2 + obj3 + ')');
    }

    public static /* synthetic */ void q(Object obj, Object obj2, String str) {
        throw new IOException(str + obj + obj2);
    }

    public static /* synthetic */ void r(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void s(String str, Object obj) {
        throw new UnsupportedOperationException(str + obj);
    }

    public static /* synthetic */ void t(String str) {
        throw new UnsupportedOperationException(str);
    }

    @Override // com.facebook.react.bridge.UIManagerProvider
    public UIManager createUIManager(ReactApplicationContext reactApplicationContext) {
        int i2 = y92.c;
        reactApplicationContext.getClass();
        return null;
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.DefaultEventTypesProvider
    public NativeMap getDefaultEventTypes() {
        int i2 = ReactInstance.h;
        return Arguments.makeNativeMap((Map<String, ? extends Object>) tj1.n0(new Pair("bubblingEventTypes", t83.a), new Pair("directEventTypes", t83.b)));
    }

    @Override // com.facebook.react.devsupport.inspector.TracingStateListener
    public void onStateChanged(TracingState tracingState, boolean z) {
        ReactHostInspectorTarget.addPerfMonitorListener$lambda$0(null, tracingState, z);
    }
}
