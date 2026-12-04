package com.swmansion.reanimated;

import ai.workbuddy.mobile.MainApplication;
import android.content.Context;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.runtime.ReactHostImpl;
import defpackage.e82;
import defpackage.g60;
import defpackage.ka1;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/swmansion/reanimated/DevMenuUtils;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "Lg60;", "handler", "", "addDevMenuOption", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lg60;)V", "react-native-reanimated_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DevMenuUtils {
    public static final DevMenuUtils INSTANCE = new DevMenuUtils();

    private DevMenuUtils() {
    }

    public static final void addDevMenuOption(ReactApplicationContext context, g60 handler) {
        context.getClass();
        handler.getClass();
        if (context.getApplicationContext() instanceof MainApplication) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            e82 e82Var = (e82) ((MainApplication) applicationContext).h.getValue();
            e82Var.getClass();
            if (((ReactHostImpl) e82Var).f != null) {
                return;
            }
            ka1.d("[Reanimated] DevSupportManager is not available");
        }
    }
}
