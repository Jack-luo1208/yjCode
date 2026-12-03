package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.WindowUtilKt;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class xb2 extends va2 {
    public final il0 A;
    public boolean B;
    public int C;
    public int D;
    public final wb2 x;
    public final z21 y;
    public final w21 z;

    public xb2(Context context, wb2 wb2Var) {
        super(context);
        this.x = wb2Var;
        this.y = new z21(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.z = new w21(this);
        }
        if (ir0.d.enableKeyEvents()) {
            il0 il0Var = new il0();
            il0Var.h = -1;
            this.A = il0Var;
        }
    }

    private final Point getViewportOffset() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        if (!WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
            WeakHashMap weakHashMap = tc3.a;
            wh3 a = mc3.a(this);
            if (a != null) {
                m01 h = a.a.h(129);
                h.getClass();
                iArr[0] = iArr[0] - h.a;
                iArr[1] = iArr[1] - h.b;
            }
        }
        return new Point(iArr[0], iArr[1]);
    }

    @Override // defpackage.va2, defpackage.tj2
    public final void a(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        ReactHostImpl a = this.x.a();
        if (a != null) {
            ReactInstance reactInstance = a.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = ls1.j;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            return;
        }
        z21 z21Var = this.y;
        z21Var.getClass();
        z21Var.d = false;
        w21 w21Var = this.z;
        if (w21Var != null) {
            w21Var.f = -1;
        }
    }

    @Override // defpackage.va2, defpackage.tj2
    public final void b(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        w21 w21Var;
        wb2 wb2Var = this.x;
        ReactHostImpl a = wb2Var.a();
        if (a != null) {
            ReactInstance reactInstance = a.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = ls1.j;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            return;
        }
        ReactHostImpl a2 = wb2Var.a();
        this.y.d(motionEvent, eventDispatcher, a2 != null ? a2.c() : null);
        if (view == null || (w21Var = this.z) == null) {
            return;
        }
        w21Var.c(view, motionEvent, eventDispatcher);
    }

    @Override // defpackage.va2
    public final void d(KeyEvent keyEvent) {
        EventDispatcher eventDispatcher;
        il0 il0Var = this.A;
        if (il0Var == null) {
            if (ir0.d.enableKeyEvents()) {
                wg0.t("ReactSurfaceView", "Unable to dispatch key events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        wb2 wb2Var = this.x;
        ReactHostImpl a = wb2Var.a();
        if (a != null) {
            ReactInstance reactInstance = a.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = ls1.j;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            wg0.t("ReactSurfaceView", "Unable to dispatch key events to JS as the React instance has not been attached");
            return;
        }
        int surfaceId = wb2Var.a.getSurfaceId();
        if (il0Var.h == -1) {
            return;
        }
        int action = keyEvent.getAction();
        if (action == 0) {
            eventDispatcher.a(new sa1(surfaceId, keyEvent, il0Var.h));
        } else {
            if (action != 1) {
                return;
            }
            eventDispatcher.a(new va1(surfaceId, keyEvent, il0Var.h));
        }
    }

    @Override // defpackage.va2
    public final void e(MotionEvent motionEvent, boolean z) {
        EventDispatcher eventDispatcher;
        motionEvent.getClass();
        w21 w21Var = this.z;
        if (w21Var == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                wg0.t("ReactSurfaceView", "Unable to dispatch pointer events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        ReactHostImpl a = this.x.a();
        if (a != null) {
            ReactInstance reactInstance = a.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = ls1.j;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher != null) {
            w21Var.b(motionEvent, eventDispatcher, z);
        } else {
            wg0.t("ReactSurfaceView", "Unable to dispatch pointer events to JS as the React instance has not been attached");
        }
    }

    @Override // defpackage.va2
    public final void f(MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        motionEvent.getClass();
        wb2 wb2Var = this.x;
        ReactHostImpl a = wb2Var.a();
        if (a != null) {
            ReactInstance reactInstance = a.j;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f.getEventDispatcher();
                eventDispatcher.getClass();
            } else {
                eventDispatcher = ls1.j;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            wg0.t("ReactSurfaceView", "Unable to dispatch touch events to JS as the React instance has not been attached");
        } else {
            ReactHostImpl a2 = wb2Var.a();
            this.y.c(motionEvent, eventDispatcher, a2 != null ? a2.c() : null);
        }
    }

    @Override // defpackage.va2
    public final void g(StackOverflowError stackOverflowError) {
        String objects = Objects.toString(stackOverflowError.getMessage(), "");
        objects.getClass();
        by0 by0Var = new by0(objects, stackOverflowError);
        by0Var.h = this;
        ReactHostImpl a = this.x.a();
        if (a == null) {
            throw by0Var;
        }
        a.g(by0Var);
    }

    @Override // defpackage.va2
    public ReactContext getCurrentReactContext() {
        ReactHostImpl a;
        wb2 wb2Var = this.x;
        if (wb2Var.a() == null || (a = wb2Var.a()) == null) {
            return null;
        }
        return a.c();
    }

    @Override // defpackage.va2
    public String getJSModuleName() {
        return this.x.a.getModuleName();
    }

    public final wb2 getSurface$ReactAndroid() {
        return this.x;
    }

    @Override // defpackage.va2
    public final boolean h() {
        wb2 wb2Var = this.x;
        if (wb2Var.a() == null) {
            return false;
        }
        ReactHostImpl a = wb2Var.a();
        return (a != null ? a.c() : null) != null;
    }

    @Override // defpackage.va2
    public final boolean i() {
        ReactHostImpl a;
        wb2 wb2Var = this.x;
        return (wb2Var.a() == null || (a = wb2Var.a()) == null || a.j == null) ? false : true;
    }

    @Override // defpackage.va2
    public final boolean k() {
        return this.x.a() != null;
    }

    @Override // defpackage.va2, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (ir0.d.enableKeyEvents()) {
            il0 il0Var = this.A;
            if (!z) {
                if (il0Var != null) {
                    il0Var.h = -1;
                }
            } else {
                View focusedChild = getFocusedChild();
                Integer valueOf = focusedChild != null ? Integer.valueOf(focusedChild.getId()) : null;
                if (valueOf == null || il0Var == null) {
                    return;
                }
                il0Var.h = valueOf.intValue();
            }
        }
    }

    @Override // defpackage.va2, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.B && z) {
            Point viewportOffset = getViewportOffset();
            this.x.b(this.C, this.D, viewportOffset.x, viewportOffset.y);
        }
    }

    @Override // defpackage.va2, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        Trace.beginSection(f00.p0("ReactSurfaceView.onMeasure"));
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int childCount = getChildCount();
            int i5 = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                i5 = Math.max(i5, childAt.getPaddingRight() + childAt.getPaddingLeft() + childAt.getMeasuredWidth() + childAt.getLeft());
            }
            i3 = i5;
        } else {
            i3 = View.MeasureSpec.getSize(i);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int childCount2 = getChildCount();
            int i7 = 0;
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt2 = getChildAt(i8);
                i7 = Math.max(i7, childAt2.getPaddingBottom() + childAt2.getPaddingTop() + childAt2.getMeasuredHeight() + childAt2.getTop());
            }
            i4 = i7;
        } else {
            i4 = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(i3, i4);
        this.B = true;
        this.C = i;
        this.D = i2;
        Point viewportOffset = getViewportOffset();
        this.x.b(i, i2, viewportOffset.x, viewportOffset.y);
        Trace.endSection();
    }

    @Override // defpackage.va2, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        il0 il0Var;
        super.requestChildFocus(view, view2);
        if (ir0.d.enableKeyEvents()) {
            Integer valueOf = view2 != null ? Integer.valueOf(view2.getId()) : null;
            if (valueOf == null || (il0Var = this.A) == null) {
                return;
            }
            il0Var.h = valueOf.intValue();
        }
    }

    @Override // defpackage.va2, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }
}
