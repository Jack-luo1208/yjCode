package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.modules.appregistry.AppRegistry;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class va2 extends FrameLayout implements tj2 {
    public i92 h;
    public String i;
    public Bundle j;
    public ta2 k;
    public int l;
    public boolean m;
    public boolean n;
    public final q62 o;
    public boolean p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public final AtomicInteger w;

    public va2(Context context) {
        super(context);
        this.l = 0;
        q62 q62Var = new q62();
        q62Var.a = -1;
        this.o = q62Var;
        this.p = false;
        this.q = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.r = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.s = 0;
        this.t = 0;
        this.u = Integer.MIN_VALUE;
        this.v = Integer.MIN_VALUE;
        this.w = new AtomicInteger(0);
        setRootViewTag(wa2.v());
        setClipChildren(false);
        if (ir0.d.enableFontScaleChangesUpdatingLayout()) {
            f73.G(getContext().getApplicationContext());
        }
    }

    private ta2 getCustomGlobalLayoutListener() {
        if (this.k == null) {
            this.k = new ta2(this);
        }
        return this.k;
    }

    @Override // defpackage.tj2
    public void a(View view, MotionEvent motionEvent) {
        if (j()) {
            a21.x(getCurrentReactContext());
            throw null;
        }
    }

    @Override // defpackage.tj2
    public void b(View view, MotionEvent motionEvent) {
        ReactContext currentReactContext;
        if (j() && (currentReactContext = getCurrentReactContext()) != null) {
            a21.x(currentReactContext);
            throw null;
        }
    }

    public final void c() {
        Trace.beginSection(f00.p0("attachToReactInstanceManager"));
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactRootView", new by0("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID."));
        }
        try {
            if (!this.m) {
                this.m = true;
                i92 i92Var = this.h;
                f73.i(i92Var);
                i92Var.a(this);
                getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            }
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            Trace.endSection();
        }
    }

    public void d(KeyEvent keyEvent) {
        if (ir0.d.enableKeyEvents()) {
            if (h() && k()) {
                wg0.t("ReactRootView", "Unable to dispatch key event to JS before the dispatcher is available");
            } else {
                wg0.t("ReactRootView", "Unable to dispatch key event to JS as the catalyst instance has not been attached");
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e) {
            g(e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!h() || !k()) {
            wg0.t("ReactRootView", "Unable to handle key event as the catalyst instance has not been attached");
            return super.dispatchKeyEvent(keyEvent);
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        q62 q62Var = this.o;
        q62Var.getClass();
        keyEvent.getClass();
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        if (action == 1 || action == 0) {
            Map map = q62.b;
            if (map.containsKey(Integer.valueOf(keyCode))) {
                q62.a(currentReactContext, (String) map.get(Integer.valueOf(keyCode)), q62Var.a, action);
            }
        }
        d(keyEvent);
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        BlendMode blendMode;
        if (Build.VERSION.SDK_INT < 29 || !a21.Q(this)) {
            canvas2 = canvas;
            blendMode = null;
        } else {
            blendMode = sa2.d(view.getTag(R.id.mix_blend_mode));
            if (blendMode != null) {
                Paint paint = new Paint();
                paint.setBlendMode(blendMode);
                canvas2 = canvas;
                canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        }
        boolean drawChild = super.drawChild(canvas2, view, j);
        if (blendMode != null) {
            canvas2.restore();
        }
        return drawChild;
    }

    public void e(MotionEvent motionEvent, boolean z) {
        if (!h() || !k()) {
            wg0.t("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        } else if (ReactFeatureFlags.dispatchPointerEvents) {
            wg0.t("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
        }
    }

    public void f(MotionEvent motionEvent) {
        if (h() && k()) {
            wg0.t("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
        } else {
            wg0.t("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        }
    }

    public final void finalize() {
        super.finalize();
        f73.h(!this.m, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    public void g(StackOverflowError stackOverflowError) {
        if (!h()) {
            throw new RuntimeException(stackOverflowError);
        }
        String message = stackOverflowError.getMessage();
        message.getClass();
        by0 by0Var = new by0(message, stackOverflowError);
        by0Var.h = this;
        getCurrentReactContext().handleException(by0Var);
    }

    public Bundle getAppProperties() {
        return this.j;
    }

    public ReactContext getCurrentReactContext() {
        i92 i92Var = this.h;
        if (i92Var == null) {
            return null;
        }
        i92Var.b();
        return null;
    }

    public int getHeightMeasureSpec() {
        return this.r;
    }

    public String getJSModuleName() {
        String str = this.i;
        f73.i(str);
        return str;
    }

    public i92 getReactInstanceManager() {
        return this.h;
    }

    public ViewGroup getRootViewGroup() {
        return this;
    }

    public int getRootViewTag() {
        return this.l;
    }

    public AtomicInteger getState() {
        return this.w;
    }

    public String getSurfaceID() {
        Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    public int getUIManagerType() {
        return 2;
    }

    public int getWidthMeasureSpec() {
        return this.q;
    }

    public boolean h() {
        i92 i92Var = this.h;
        if (i92Var == null) {
            return false;
        }
        i92Var.b();
        return false;
    }

    public boolean i() {
        return this.h != null;
    }

    public final boolean j() {
        if (h() && k()) {
            wg0.t("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return false;
        }
        wg0.t("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
        return false;
    }

    public boolean k() {
        return this.m;
    }

    public final void l(int i, int i2, boolean z) {
        UIManager E;
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (!i()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            wg0.t("ReactRootView", "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        int i3 = this.l;
        if (i3 == 0 || i3 == -1) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            wg0.g("ReactRootView", "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null && (E = a21.E(currentReactContext)) != null) {
            Point w = ij.w(this);
            int i4 = w.x;
            int i5 = w.y;
            if (z || i4 != this.u || i5 != this.v) {
                E.updateRootLayoutSpecs(getRootViewTag(), i, i2, i4, i5);
            }
            this.u = i4;
            this.v = i5;
        }
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (k()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (k()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (!h() || !k()) {
            wg0.t("ReactRootView", "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(z, i, rect);
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            q62 q62Var = this.o;
            q62Var.getClass();
            int i2 = q62Var.a;
            if (i2 != -1) {
                q62.a(currentReactContext, "blur", i2, -1);
            }
            q62Var.a = -1;
        }
        super.onFocusChanged(z, i, rect);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        e(motionEvent, false);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        e(motionEvent, true);
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f(motionEvent);
        e(motionEvent, true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.p) {
            l(this.q, this.r, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0094 A[Catch: all -> 0x00bc, TryCatch #0 {all -> 0x00bc, blocks: (B:3:0x000e, B:5:0x0014, B:9:0x001c, B:13:0x002b, B:14:0x0056, B:18:0x005f, B:19:0x0089, B:21:0x0094, B:23:0x009a, B:24:0x00af, B:30:0x00a0, B:32:0x00a4, B:34:0x00a8, B:36:0x0065, B:38:0x006b, B:41:0x0032, B:43:0x0038), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0 A[Catch: all -> 0x00bc, TryCatch #0 {all -> 0x00bc, blocks: (B:3:0x000e, B:5:0x0014, B:9:0x001c, B:13:0x002b, B:14:0x0056, B:18:0x005f, B:19:0x0089, B:21:0x0094, B:23:0x009a, B:24:0x00af, B:30:0x00a0, B:32:0x00a4, B:34:0x00a8, B:36:0x0065, B:38:0x006b, B:41:0x0032, B:43:0x0038), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b A[Catch: all -> 0x00bc, LOOP:0: B:36:0x0065->B:38:0x006b, LOOP_END, TryCatch #0 {all -> 0x00bc, blocks: (B:3:0x000e, B:5:0x0014, B:9:0x001c, B:13:0x002b, B:14:0x0056, B:18:0x005f, B:19:0x0089, B:21:0x0094, B:23:0x009a, B:24:0x00af, B:30:0x00a0, B:32:0x00a4, B:34:0x00a8, B:36:0x0065, B:38:0x006b, B:41:0x0032, B:43:0x0038), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0038 A[Catch: all -> 0x00bc, LOOP:1: B:41:0x0032->B:43:0x0038, LOOP_END, TryCatch #0 {all -> 0x00bc, blocks: (B:3:0x000e, B:5:0x0014, B:9:0x001c, B:13:0x002b, B:14:0x0056, B:18:0x005f, B:19:0x0089, B:21:0x0094, B:23:0x009a, B:24:0x00af, B:30:0x00a0, B:32:0x00a4, B:34:0x00a8, B:36:0x0065, B:38:0x006b, B:41:0x0032, B:43:0x0038), top: B:2:0x000e }] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r9, int r10) {
        /*
            r8 = this;
            java.lang.String r0 = "ReactRootView.onMeasure"
            java.lang.String r0 = defpackage.f00.p0(r0)
            android.os.Trace.beginSection(r0)
            com.facebook.react.bridge.ReactMarkerConstants r0 = com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START
            com.facebook.react.bridge.ReactMarker.logMarker(r0)
            int r0 = r8.q     // Catch: java.lang.Throwable -> Lbc
            r1 = 1
            r2 = 0
            if (r9 != r0) goto L1b
            int r0 = r8.r     // Catch: java.lang.Throwable -> Lbc
            if (r10 == r0) goto L19
            goto L1b
        L19:
            r0 = r2
            goto L1c
        L1b:
            r0 = r1
        L1c:
            r8.q = r9     // Catch: java.lang.Throwable -> Lbc
            r8.r = r10     // Catch: java.lang.Throwable -> Lbc
            int r3 = android.view.View.MeasureSpec.getMode(r9)     // Catch: java.lang.Throwable -> Lbc
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r4) goto L30
            if (r3 != 0) goto L2b
            goto L30
        L2b:
            int r9 = android.view.View.MeasureSpec.getSize(r9)     // Catch: java.lang.Throwable -> Lbc
            goto L56
        L30:
            r9 = r2
            r3 = r9
        L32:
            int r5 = r8.getChildCount()     // Catch: java.lang.Throwable -> Lbc
            if (r3 >= r5) goto L56
            android.view.View r5 = r8.getChildAt(r3)     // Catch: java.lang.Throwable -> Lbc
            int r6 = r5.getLeft()     // Catch: java.lang.Throwable -> Lbc
            int r7 = r5.getMeasuredWidth()     // Catch: java.lang.Throwable -> Lbc
            int r6 = r6 + r7
            int r7 = r5.getPaddingLeft()     // Catch: java.lang.Throwable -> Lbc
            int r6 = r6 + r7
            int r5 = r5.getPaddingRight()     // Catch: java.lang.Throwable -> Lbc
            int r6 = r6 + r5
            int r9 = java.lang.Math.max(r9, r6)     // Catch: java.lang.Throwable -> Lbc
            int r3 = r3 + 1
            goto L32
        L56:
            int r3 = android.view.View.MeasureSpec.getMode(r10)     // Catch: java.lang.Throwable -> Lbc
            if (r3 == r4) goto L64
            if (r3 != 0) goto L5f
            goto L64
        L5f:
            int r10 = android.view.View.MeasureSpec.getSize(r10)     // Catch: java.lang.Throwable -> Lbc
            goto L89
        L64:
            r10 = r2
        L65:
            int r3 = r8.getChildCount()     // Catch: java.lang.Throwable -> Lbc
            if (r2 >= r3) goto L89
            android.view.View r3 = r8.getChildAt(r2)     // Catch: java.lang.Throwable -> Lbc
            int r4 = r3.getTop()     // Catch: java.lang.Throwable -> Lbc
            int r5 = r3.getMeasuredHeight()     // Catch: java.lang.Throwable -> Lbc
            int r4 = r4 + r5
            int r5 = r3.getPaddingTop()     // Catch: java.lang.Throwable -> Lbc
            int r4 = r4 + r5
            int r3 = r3.getPaddingBottom()     // Catch: java.lang.Throwable -> Lbc
            int r4 = r4 + r3
            int r10 = java.lang.Math.max(r10, r4)     // Catch: java.lang.Throwable -> Lbc
            int r2 = r2 + 1
            goto L65
        L89:
            r8.setMeasuredDimension(r9, r10)     // Catch: java.lang.Throwable -> Lbc
            r8.p = r1     // Catch: java.lang.Throwable -> Lbc
            boolean r2 = r8.i()     // Catch: java.lang.Throwable -> Lbc
            if (r2 == 0) goto L9e
            boolean r2 = r8.k()     // Catch: java.lang.Throwable -> Lbc
            if (r2 != 0) goto L9e
            r8.c()     // Catch: java.lang.Throwable -> Lbc
            goto Laf
        L9e:
            if (r0 != 0) goto La8
            int r0 = r8.s     // Catch: java.lang.Throwable -> Lbc
            if (r0 != r9) goto La8
            int r0 = r8.t     // Catch: java.lang.Throwable -> Lbc
            if (r0 == r10) goto Laf
        La8:
            int r0 = r8.q     // Catch: java.lang.Throwable -> Lbc
            int r2 = r8.r     // Catch: java.lang.Throwable -> Lbc
            r8.l(r0, r2, r1)     // Catch: java.lang.Throwable -> Lbc
        Laf:
            r8.s = r9     // Catch: java.lang.Throwable -> Lbc
            r8.t = r10     // Catch: java.lang.Throwable -> Lbc
            com.facebook.react.bridge.ReactMarkerConstants r8 = com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END
            com.facebook.react.bridge.ReactMarker.logMarker(r8)
            android.os.Trace.endSection()
            return
        Lbc:
            r8 = move-exception
            com.facebook.react.bridge.ReactMarkerConstants r9 = com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END
            com.facebook.react.bridge.ReactMarker.logMarker(r9)
            android.os.Trace.endSection()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.va2.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f(motionEvent);
        e(motionEvent, false);
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.n) {
            this.n = false;
            ReactMarker.logMarker(ReactMarkerConstants.CONTENT_APPEARED, getJSModuleName(), this.l);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!h() || !k()) {
            wg0.t("ReactRootView", "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(view, view2);
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            q62 q62Var = this.o;
            q62Var.getClass();
            view2.getClass();
            if (q62Var.a != view2.getId()) {
                int i = q62Var.a;
                if (i != -1) {
                    q62.a(currentReactContext, "blur", i, -1);
                }
                q62Var.a = view2.getId();
                q62.a(currentReactContext, "focus", view2.getId(), -1);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAppProperties(Bundle bundle) {
        UiThreadUtil.assertOnUiThread();
        this.j = bundle;
        int i = this.l;
        if (i == 0 || i == -1) {
            return;
        }
        Trace.beginSection(f00.p0("ReactRootView.runApplication"));
        try {
            if (i() && k()) {
                ReactContext currentReactContext = getCurrentReactContext();
                if (currentReactContext == null) {
                    return;
                }
                CatalystInstance catalystInstance = currentReactContext.getCatalystInstance();
                String jSModuleName = getJSModuleName();
                if (this.p) {
                    l(this.q, this.r, true);
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("rootTag", getRootViewTag());
                Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    writableNativeMap.putMap("initialProps", Arguments.fromBundle(appProperties));
                }
                this.n = true;
                ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).runApplication(jSModuleName, writableNativeMap);
            }
        } finally {
            Trace.endSection();
        }
    }

    public void setEventListener(ua2 ua2Var) {
    }

    @Deprecated
    public void setIsFabric(boolean z) {
    }

    public void setRootViewTag(int i) {
        this.l = i;
    }

    public void setShouldLogContentAppeared(boolean z) {
        this.n = z;
    }
}
