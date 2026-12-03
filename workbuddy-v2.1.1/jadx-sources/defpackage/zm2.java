package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zm2 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ ScreenDummyLayoutHelper b;

    public zm2(Activity activity, ScreenDummyLayoutHelper screenDummyLayoutHelper) {
        this.a = activity;
        this.b = screenDummyLayoutHelper;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        if (activity == this.a) {
            ScreenDummyLayoutHelper screenDummyLayoutHelper = this.b;
            Application application = activity.getApplication();
            application.getClass();
            ym2 ym2Var = ScreenDummyLayoutHelper.q;
            synchronized (screenDummyLayoutHelper) {
                screenDummyLayoutHelper.h = null;
                screenDummyLayoutHelper.i = null;
                screenDummyLayoutHelper.j = null;
                screenDummyLayoutHelper.m = cm.c;
                screenDummyLayoutHelper.p = false;
                zm2 zm2Var = screenDummyLayoutHelper.o;
                if (zm2Var != null) {
                    application.unregisterActivityLifecycleCallbacks(zm2Var);
                    screenDummyLayoutHelper.o = null;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
