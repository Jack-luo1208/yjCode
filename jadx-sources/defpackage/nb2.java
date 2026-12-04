package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.react.bridge.ScrollEndedListeners;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class nb2 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static int c = 250;
    public static boolean d;

    public static final void a(FrameLayout frameLayout) {
        Iterator it = b.iterator();
        it.getClass();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                ya.a();
                return;
            }
        }
    }

    public static final void b(FrameLayout frameLayout) {
        Iterator it = a.iterator();
        it.getClass();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                ya.a();
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(ViewGroup viewGroup, co2 co2Var, float f, float f2, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        co2 co2Var2 = co2.k;
        if (!z && co2Var == co2Var2) {
            if (r1.getScrollEventThrottle() >= Math.max(17L, currentTimeMillis - ((gb2) viewGroup).getLastScrollDispatchTime())) {
                return;
            }
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return;
        }
        Iterator it = us.G0(a).iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() != null) {
                ya.a();
                return;
            }
        }
        Context context = viewGroup.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        int C = a21.C(reactContext);
        EventDispatcher x = a21.x(reactContext);
        my1 my1Var = bo2.o;
        x.a(bq1.J(C, viewGroup.getId(), co2Var, viewGroup.getScrollX(), viewGroup.getScrollY(), f, f2, childAt.getWidth(), childAt.getHeight(), viewGroup.getWidth(), viewGroup.getHeight()));
        if (co2Var == co2Var2) {
            ((gb2) viewGroup).setLastScrollDispatchTime(currentTimeMillis);
        }
    }

    public static final void d(FrameLayout frameLayout, int i, int i2) {
        c(frameLayout, co2.l, i, i2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View e(FrameLayout frameLayout, View view, int i) {
        FabricUIManager fabricUIManager;
        Integer findNextFocusableElement;
        Context context = frameLayout.getContext();
        context.getClass();
        UIManager E = a21.E((ReactContext) context);
        if (E == null || (findNextFocusableElement = (fabricUIManager = (FabricUIManager) E).findNextFocusableElement(frameLayout.getId(), view.getId(), i)) == null) {
            return null;
        }
        int intValue = findNextFocusableElement.intValue();
        int[] relativeAncestorList = fabricUIManager.getRelativeAncestorList(frameLayout.getChildAt(0).getId(), intValue);
        if (relativeAncestorList == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(uj1.j0(relativeAncestorList.length));
        for (int i2 : relativeAncestorList) {
            linkedHashSet.add(Integer.valueOf(i2));
        }
        linkedHashSet.add(findNextFocusableElement);
        ((x62) frameLayout).f(linkedHashSet);
        return frameLayout.findViewById(intValue);
    }

    public static final int f(Context context) {
        if (!d) {
            d = true;
            try {
                kb2 kb2Var = new kb2(context);
                kb2Var.a = 250;
                kb2Var.startScroll(0, 0, 0, 0);
                c = kb2Var.a;
            } catch (Throwable unused) {
            }
        }
        return c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int g(FrameLayout frameLayout, int i, int i2, int i3) {
        lb2 reactScrollViewScrollState = ((hb2) frameLayout).getReactScrollViewScrollState();
        return (!reactScrollViewScrollState.f || (reactScrollViewScrollState.e && ((i2 - i) * (i3 != 0 ? i3 / Math.abs(i3) : 0) > 0))) ? i2 : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(FrameLayout frameLayout, mx2 mx2Var) {
        ReadableNativeMap stateData;
        hb2 hb2Var = (hb2) frameLayout;
        if (hb2Var.getReactScrollViewScrollState().h || (stateData = mx2Var.getStateData()) == null) {
            return;
        }
        int c0 = (int) jo0.c0((float) stateData.getDouble("contentOffsetLeft"));
        int c02 = (int) jo0.c0((float) stateData.getDouble("contentOffsetTop"));
        int c03 = (int) jo0.c0((float) stateData.getDouble("scrollAwayPaddingTop"));
        int c04 = (int) jo0.c0((float) stateData.getDouble("scrollAwayPaddingBottom"));
        lb2 reactScrollViewScrollState = hb2Var.getReactScrollViewScrollState();
        Point point = reactScrollViewScrollState.a;
        Point point2 = reactScrollViewScrollState.d;
        boolean z = reactScrollViewScrollState.e;
        boolean z2 = reactScrollViewScrollState.f;
        float f = reactScrollViewScrollState.g;
        boolean z3 = reactScrollViewScrollState.h;
        point.getClass();
        point2.getClass();
        lb2 lb2Var = new lb2(point, c03, c04, point2, z, z2, f, z3);
        point2.set(c0, c02);
        hb2Var.setReactScrollViewScrollState(lb2Var);
    }

    public static final void i(ViewGroup viewGroup) {
        ScrollEndedListeners scrollEndedListeners;
        Context context = viewGroup.getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null || (scrollEndedListeners = reactContext.getScrollEndedListeners()) == null) {
            return;
        }
        scrollEndedListeners.notifyScrollEnded(viewGroup);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        if (r3.equals("auto") != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int j(java.lang.String r3) {
        /*
            r0 = 1
            if (r3 == 0) goto L41
            int r1 = r3.hashCode()
            r2 = -1414557169(0xffffffffabaf920f, float:-1.2475037E-12)
            if (r1 == r2) goto L2b
            r2 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r1 == r2) goto L22
            r2 = 104712844(0x63dca8c, float:3.5695757E-35)
            if (r1 == r2) goto L17
            goto L33
        L17:
            java.lang.String r1 = "never"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L20
            goto L33
        L20:
            r3 = 2
            return r3
        L22:
            java.lang.String r1 = "auto"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L33
            goto L41
        L2b:
            java.lang.String r1 = "always"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L3f
        L33:
            java.lang.String r1 = "wrong overScrollMode: "
            java.lang.String r3 = r1.concat(r3)
            java.lang.String r1 = "ReactNative"
            defpackage.wg0.t(r1, r3)
            return r0
        L3f:
            r3 = 0
            return r3
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb2.j(java.lang.String):int");
    }

    public static final int k(String str) {
        if (str == null) {
            return 0;
        }
        if ("start".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("center".equalsIgnoreCase(str)) {
            return 2;
        }
        if ("end".equals(str)) {
            return 3;
        }
        wg0.t("ReactNative", "wrong snap alignment value: ".concat(str));
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Point l(FrameLayout frameLayout, int i, int i2, int i3, int i4) {
        lb2 reactScrollViewScrollState = ((hb2) frameLayout).getReactScrollViewScrollState();
        OverScroller overScroller = new OverScroller(frameLayout.getContext());
        overScroller.setFriction(1.0f - reactScrollViewScrollState.g);
        int width = (frameLayout.getWidth() - frameLayout.getPaddingStart()) - frameLayout.getPaddingEnd();
        int height = (frameLayout.getHeight() - frameLayout.getPaddingBottom()) - frameLayout.getPaddingTop();
        Point point = reactScrollViewScrollState.a;
        overScroller.fling(g(frameLayout, frameLayout.getScrollX(), point.x, i), g(frameLayout, frameLayout.getScrollY(), point.y, i2), i, i2, 0, i3, 0, i4, width / 2, height / 2);
        return new Point(overScroller.getFinalX(), overScroller.getFinalY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(FrameLayout frameLayout, int i, int i2) {
        fb2 fb2Var = (fb2) frameLayout;
        ValueAnimator flingAnimator = fb2Var.getFlingAnimator();
        if (flingAnimator.getListeners() == null || flingAnimator.getListeners().size() == 0) {
            fb2Var.getFlingAnimator().addListener(new mb2(frameLayout, 1));
        }
        ((hb2) frameLayout).getReactScrollViewScrollState().a.set(i, i2);
        int scrollX = frameLayout.getScrollX();
        int scrollY = frameLayout.getScrollY();
        if (scrollX != i) {
            fb2Var.d(scrollX, i);
        }
        if (scrollY != i2) {
            fb2Var.d(scrollY, i2);
        }
    }

    public static final void n(ViewGroup viewGroup) {
        o(viewGroup, viewGroup.getScrollX(), viewGroup.getScrollY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o(ViewGroup viewGroup, int i, int i2) {
        jb2 jb2Var = (jb2) viewGroup;
        if (jb2Var.getStateWrapper() == null) {
            return;
        }
        hb2 hb2Var = (hb2) viewGroup;
        lb2 reactScrollViewScrollState = hb2Var.getReactScrollViewScrollState();
        reactScrollViewScrollState.h = true;
        Point point = reactScrollViewScrollState.d;
        if (point.equals(i, i2)) {
            return;
        }
        point.set(i, i2);
        lb2 reactScrollViewScrollState2 = hb2Var.getReactScrollViewScrollState();
        int i3 = reactScrollViewScrollState2.b;
        int i4 = reactScrollViewScrollState2.c;
        Point point2 = reactScrollViewScrollState2.d;
        int i5 = point2.x;
        int i6 = point2.y;
        mx2 stateWrapper = jb2Var.getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("contentOffsetLeft", jo0.b0(i5));
            writableNativeMap.putDouble("contentOffsetTop", jo0.b0(i6));
            writableNativeMap.putDouble("scrollAwayPaddingTop", jo0.b0(i3));
            writableNativeMap.putDouble("scrollAwayPaddingBottom", jo0.b0(i4));
            stateWrapper.updateState(writableNativeMap);
        }
    }
}
