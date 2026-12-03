package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lz1 extends tc0 {
    final /* synthetic */ mz1 this$0;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    public static final class a extends tc0 {
        final /* synthetic */ mz1 this$0;

        public a(mz1 mz1Var) {
            this.this$0 = mz1Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.c();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            mz1 mz1Var = this.this$0;
            int i = mz1Var.h + 1;
            mz1Var.h = i;
            if (i == 1 && mz1Var.k) {
                mz1Var.m.d(hf1.ON_START);
                mz1Var.k = false;
            }
        }
    }

    public lz1(mz1 mz1Var) {
        this.this$0 = mz1Var;
    }

    @Override // defpackage.tc0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = vh2.i;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            findFragmentByTag.getClass();
            ((vh2) findFragmentByTag).h = this.this$0.o;
        }
    }

    @Override // defpackage.tc0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        mz1 mz1Var = this.this$0;
        int i = mz1Var.i - 1;
        mz1Var.i = i;
        if (i == 0) {
            Handler handler = mz1Var.l;
            handler.getClass();
            handler.postDelayed(mz1Var.n, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        kz1.a(activity, new a(this.this$0));
    }

    @Override // defpackage.tc0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        mz1 mz1Var = this.this$0;
        int i = mz1Var.h - 1;
        mz1Var.h = i;
        if (i == 0 && mz1Var.j) {
            mz1Var.m.d(hf1.ON_STOP);
            mz1Var.k = true;
        }
    }
}
