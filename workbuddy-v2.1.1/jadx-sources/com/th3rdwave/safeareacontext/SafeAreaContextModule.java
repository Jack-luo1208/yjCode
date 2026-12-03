package com.th3rdwave.safeareacontext;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.jo0;
import defpackage.kb0;
import defpackage.ke2;
import defpackage.qx;
import defpackage.t92;
import defpackage.tj1;
import defpackage.tx2;
import defpackage.uj1;
import defpackage.uk2;
import defpackage.vk2;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0016¢\u0006\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaContextModule;", "Lcom/th3rdwave/safeareacontext/NativeSafeAreaContextSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "", "", "getInitialWindowMetrics", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "getTypedExportedConstants", "Companion", "uk2", "react-native-safe-area-context_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "RNCSafeAreaContext")
/* loaded from: classes.dex */
public final class SafeAreaContextModule extends NativeSafeAreaContextSpec {
    public static final uk2 Companion = new uk2();
    public static final String NAME = "RNCSafeAreaContext";

    public SafeAreaContextModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private final Map<String, Object> getInitialWindowMetrics() {
        View findViewById;
        Window window;
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        ViewGroup viewGroup = (ViewGroup) ((currentActivity == null || (window = currentActivity.getWindow()) == null) ? null : window.getDecorView());
        if (viewGroup != null && (findViewById = viewGroup.findViewById(R.id.content)) != null) {
            kb0 z = jo0.z(viewGroup, null);
            ke2 w = jo0.w(viewGroup, findViewById);
            ArrayList c = vk2.c(viewGroup);
            if (z != null && w != null) {
                return tj1.n0(new Pair("insets", tx2.x(z)), new Pair("verticalCornerAdaptedInsets", tx2.x(vk2.a(viewGroup, z, c, qx.i))), new Pair("horizontalCornerAdaptedInsets", tx2.x(vk2.a(viewGroup, z, c, qx.j))), new Pair("frame", tj1.n0(new Pair("x", Float.valueOf(jo0.b0(w.a))), new Pair("y", Float.valueOf(jo0.b0(w.b))), new Pair("width", Float.valueOf(jo0.b0(w.c))), new Pair("height", Float.valueOf(jo0.b0(w.d))))));
            }
        }
        return null;
    }

    @Override // com.th3rdwave.safeareacontext.NativeSafeAreaContextSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCSafeAreaContext";
    }

    @Override // com.th3rdwave.safeareacontext.NativeSafeAreaContextSpec
    public Map<String, Object> getTypedExportedConstants() {
        return uj1.k0(new Pair("initialWindowMetrics", getInitialWindowMetrics()));
    }
}
