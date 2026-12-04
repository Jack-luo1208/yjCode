package com.swmansion.rnscreens.utils;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.bx;
import defpackage.cm;
import defpackage.is1;
import defpackage.on2;
import defpackage.s5;
import defpackage.s7;
import defpackage.u7;
import defpackage.w82;
import defpackage.ya;
import defpackage.ym2;
import defpackage.zm2;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\nJ'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/swmansion/rnscreens/utils/ScreenDummyLayoutHelper;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "", "fontSize", "", "isTitleEmpty", "applyTopInset", "", "computeDummyLayout", "(IZZ)F", "ym2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ScreenDummyLayoutHelper implements LifecycleEventListener {
    public static final ym2 q = new ym2();
    public static WeakReference r = new WeakReference(null);
    public CoordinatorLayout h;
    public u7 i;
    public Toolbar j;
    public float k;
    public int l;
    public cm m;
    public WeakReference n;
    public zm2 o;
    public volatile boolean p;

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1 A[Catch: all -> 0x001f, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x000e, B:9:0x0016, B:13:0x0022, B:14:0x0029, B:15:0x002a, B:17:0x003e, B:19:0x0044, B:22:0x004a, B:24:0x005a, B:30:0x006a, B:32:0x0078, B:35:0x0081, B:36:0x008d, B:38:0x00a1, B:39:0x00b4, B:43:0x00c2, B:44:0x00c6, B:45:0x00c4, B:46:0x00c9, B:49:0x00aa), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00aa A[Catch: all -> 0x001f, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0006, B:7:0x000e, B:9:0x0016, B:13:0x0022, B:14:0x0029, B:15:0x002a, B:17:0x003e, B:19:0x0044, B:22:0x004a, B:24:0x005a, B:30:0x006a, B:32:0x0078, B:35:0x0081, B:36:0x008d, B:38:0x00a1, B:39:0x00b4, B:43:0x00c2, B:44:0x00c6, B:45:0x00c4, B:46:0x00c9, B:49:0x00aa), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final synchronized float computeDummyLayout(int r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper.computeDummyLayout(int, boolean, boolean):float");
    }

    public static final ScreenDummyLayoutHelper getInstance() {
        return q.getInstance();
    }

    public final void a(Activity activity) {
        CoordinatorLayout coordinatorLayout = new CoordinatorLayout(activity, null);
        u7 u7Var = new u7(activity);
        u7Var.setLayoutParams(new bx(-1, -2));
        Toolbar toolbar = new Toolbar(activity, null);
        toolbar.setTitle("FontSize123!#$");
        s7 s7Var = new s7(-2);
        s7Var.a = 0;
        toolbar.setLayoutParams(s7Var);
        on2.P.getClass();
        TextView g = is1.g(toolbar);
        if (g == null) {
            w82.r("[RNScreens] Failed to find TextView in children of Toolbar");
            return;
        }
        this.k = g.getTextSize();
        this.l = toolbar.getContentInsetStartWithNavigation();
        u7Var.addView(toolbar);
        View view = new View(activity);
        view.setLayoutParams(new bx(-1, -1));
        coordinatorLayout.addView(u7Var);
        coordinatorLayout.addView(view);
        this.h = coordinatorLayout;
        this.i = u7Var;
        this.j = toolbar;
        this.p = true;
    }

    public final boolean b(ReactApplicationContext reactApplicationContext) {
        if (this.p) {
            return true;
        }
        if (!reactApplicationContext.hasCurrentActivity()) {
            return false;
        }
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            ya.i("[RNScreens] Attempt to use context detached from activity. This could happen only due to race-condition.");
            return false;
        }
        synchronized (this) {
            if (this.p) {
                return true;
            }
            a(currentActivity);
            if (this.o == null) {
                this.o = new zm2(currentActivity, this);
                currentActivity.getApplication().registerActivityLifecycleCallbacks(this.o);
            }
            return true;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.n.get();
        if (reactApplicationContext != null) {
            reactApplicationContext.removeLifecycleEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        ReactApplicationContext reactApplicationContext;
        s5 s5Var = new s5(18);
        Object obj = this.n.get();
        if (obj != null) {
            reactApplicationContext = (ReactApplicationContext) obj;
        } else {
            ya.f(s5Var.invoke());
            reactApplicationContext = null;
        }
        if (b(reactApplicationContext)) {
            reactApplicationContext.removeLifecycleEventListener(this);
        } else {
            Log.w("ScreenDummyLayoutHelper", "[RNScreens] Failed to initialise dummy layout in onHostResume.");
        }
    }
}
