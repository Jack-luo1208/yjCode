package com.facebook.react.views.scroll;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.ay1;
import defpackage.b82;
import defpackage.c82;
import defpackage.cb2;
import defpackage.d82;
import defpackage.db2;
import defpackage.df1;
import defpackage.eb2;
import defpackage.ef1;
import defpackage.ej1;
import defpackage.f00;
import defpackage.f73;
import defpackage.ir0;
import defpackage.jo0;
import defpackage.ks1;
import defpackage.ls1;
import defpackage.mx2;
import defpackage.nb2;
import defpackage.ni;
import defpackage.pi;
import defpackage.qa2;
import defpackage.qi1;
import defpackage.ra2;
import defpackage.t92;
import defpackage.tc3;
import defpackage.tx2;
import defpackage.ub2;
import defpackage.v23;
import defpackage.v92;
import defpackage.wo0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 m2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001nB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u001aH\u0007¢\u0006\u0004\b%\u0010\u001eJ\u001f\u0010'\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u001aH\u0007¢\u0006\u0004\b'\u0010\u001eJ\u001f\u0010)\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010(\u001a\u00020 H\u0007¢\u0006\u0004\b)\u0010#J!\u0010+\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u001aH\u0007¢\u0006\u0004\b2\u0010\u001eJ\u001f\u00104\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u001aH\u0007¢\u0006\u0004\b4\u0010\u001eJ\u001f\u00106\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u001aH\u0007¢\u0006\u0004\b6\u0010\u001eJ\u001f\u00108\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u001aH\u0007¢\u0006\u0004\b8\u0010\u001eJ!\u0010:\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b:\u0010,J\u001f\u0010<\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u001aH\u0007¢\u0006\u0004\b<\u0010\u001eJ!\u0010=\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b=\u0010,J!\u0010>\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b>\u0010\u001eJ)\u0010C\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010A\u001a\u00020@2\b\u0010B\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bC\u0010DJ)\u0010C\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bC\u0010EJ\u0017\u0010F\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u0002H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010I\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010O\u001a\u00020@H\u0007¢\u0006\u0004\bP\u0010QJ)\u0010T\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010R\u001a\u00020@2\u0006\u0010S\u001a\u00020 H\u0007¢\u0006\u0004\bT\u0010UJ#\u0010W\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bW\u0010,J)\u0010Y\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010R\u001a\u00020@2\u0006\u0010X\u001a\u00020 H\u0007¢\u0006\u0004\bY\u0010UJ)\u0010Z\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010R\u001a\u00020@2\b\u0010O\u001a\u0004\u0018\u00010@H\u0007¢\u0006\u0004\bZ\u0010[J!\u0010]\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\\\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b]\u0010,J\u001f\u0010^\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b^\u0010\u001eJ\u001f\u0010`\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020_H\u0007¢\u0006\u0004\b`\u0010aJ!\u0010c\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010bH\u0007¢\u0006\u0004\bc\u0010dJ!\u0010e\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010bH\u0007¢\u0006\u0004\be\u0010dJ!\u0010g\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bg\u0010,J\u001f\u0010i\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010h\u001a\u00020@H\u0007¢\u0006\u0004\bi\u0010QJ!\u0010k\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010j\u001a\u00020\u001aH\u0007¢\u0006\u0004\bk\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010l¨\u0006o"}, d2 = {"Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lb82;", "Lcb2;", "Lwo0;", "fpsListener", "<init>", "(Lwo0;)V", "Lv23;", "reactContext", "view", "prepareToRecycleView", "(Lv23;Lb82;)Lb82;", "", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lv23;)Lb82;", "Lub2;", "props", "Lmx2;", "stateWrapper", "", "updateState", "(Lb82;Lub2;Lmx2;)Ljava/lang/Object;", "", "value", "", "setScrollEnabled", "(Lb82;Z)V", "setShowsHorizontalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(Lb82;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "scrollsChildToFocus", "setScrollsChildToFocus", "snapToInterval", "setSnapToInterval", "alignment", "setSnapToAlignment", "(Lb82;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(Lb82;Lcom/facebook/react/bridge/ReadableArray;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "setOverScrollMode", "setNestedScrollEnabled", "scrollView", "", "commandId", "args", "receiveCommand", "(Lb82;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lb82;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(Lb82;)V", "Ldb2;", "data", "scrollTo", "(Lb82;Ldb2;)V", "Leb2;", "scrollToEnd", "(Lb82;Leb2;)V", "color", "setBottomFillColor", "(Lb82;I)V", "index", "borderRadius", "setBorderRadius", "(Lb82;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lb82;ILjava/lang/Integer;)V", "overflow", "setOverflow", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(Lb82;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(Lb82;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle", "setScrollEventThrottle", "horizontal", "setHorizontal", "Lwo0;", "Companion", "c82", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ReactHorizontalScrollViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public class ReactHorizontalScrollViewManager extends ViewGroupManager<b82> implements cb2 {
    public static final c82 Companion = new c82();
    public static final String REACT_CLASS = "AndroidHorizontalScrollView";
    private final wo0 fpsListener;

    /* JADX WARN: Multi-variable type inference failed */
    public ReactHorizontalScrollViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ReactHorizontalScrollViewManager(wo0 wo0Var) {
        super(null, 1, null);
        if (ir0.d.enableViewRecyclingForScrollView()) {
            setupViewRecycling();
        }
    }

    public /* synthetic */ ReactHorizontalScrollViewManager(wo0 wo0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : wo0Var);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public b82 createViewInstance(v23 context) {
        context.getClass();
        return new b82(context);
    }

    @Override // defpackage.cb2
    public void flashScrollIndicators(b82 scrollView) {
        scrollView.getClass();
        scrollView.a();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public b82 prepareToRecycleView(v23 reactContext, b82 view) {
        reactContext.getClass();
        view.getClass();
        b82 b82Var = (b82) super.prepareToRecycleView(reactContext, (v23) view);
        if (b82Var != null) {
            b82Var.m();
            if (b82Var.getParent() != null) {
                ViewParent parent = b82Var.getParent();
                parent.getClass();
                ((ViewGroup) parent).removeView(b82Var);
            }
        }
        return b82Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(b82 scrollView, int commandId, ReadableArray args) {
        scrollView.getClass();
        tx2.R(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(b82 scrollView, String commandId, ReadableArray args) {
        scrollView.getClass();
        commandId.getClass();
        tx2.S(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // defpackage.cb2
    public void scrollTo(b82 scrollView, db2 data) {
        scrollView.getClass();
        data.getClass();
        int i = data.b;
        OverScroller overScroller = scrollView.j;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        boolean z = data.c;
        int i2 = data.a;
        if (z) {
            scrollView.i(i2, i);
        } else {
            scrollView.scrollTo(i2, i);
        }
    }

    @Override // defpackage.cb2
    public void scrollToEnd(b82 scrollView, eb2 data) {
        scrollView.getClass();
        data.getClass();
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on HorizontalScrollView without child");
        }
        int paddingRight = scrollView.getPaddingRight() + childAt.getWidth();
        OverScroller overScroller = scrollView.j;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        if (data.a) {
            scrollView.i(paddingRight, scrollView.getScrollY());
        } else {
            scrollView.scrollTo(paddingRight, scrollView.getScrollY());
        }
    }

    @ra2(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(b82 view, int index, Integer color) {
        view.getClass();
        f00.b0(view, qi1.i, color);
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(b82 view, int index, float borderRadius) {
        if (view != null) {
            f00.c0(view, (ni) ni.v.get(index), Float.isNaN(borderRadius) ? null : new df1(borderRadius, ef1.h));
        }
    }

    @qa2(name = "borderStyle")
    public final void setBorderStyle(b82 view, String borderStyle) {
        pi k;
        if (view != null) {
            if (borderStyle == null) {
                k = null;
            } else {
                pi.h.getClass();
                k = ks1.k(borderStyle);
            }
            f00.d0(view, k);
        }
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(b82 view, int index, float width) {
        if (view != null) {
            f00.e0(view, (qi1) qi1.v.get(index), Float.valueOf(width));
        }
    }

    @qa2(customType = "Color", defaultInt = 0, name = "endFillColor")
    public final void setBottomFillColor(b82 view, int color) {
        view.getClass();
        view.setEndFillColor(color);
    }

    @qa2(name = "contentOffset")
    public final void setContentOffset(b82 view, ReadableMap value) {
        view.getClass();
        if (value != null) {
            view.scrollTo((int) jo0.c0((float) (value.hasKey("x") ? value.getDouble("x") : 0.0d)), (int) jo0.c0((float) (value.hasKey("y") ? value.getDouble("y") : 0.0d)));
        } else {
            view.scrollTo(0, 0);
        }
    }

    @qa2(name = "decelerationRate")
    public final void setDecelerationRate(b82 view, float decelerationRate) {
        view.getClass();
        view.setDecelerationRate(decelerationRate);
    }

    @qa2(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(b82 view, boolean disableIntervalMomentum) {
        view.getClass();
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @qa2(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(b82 view, Dynamic value) {
        ReadableMap asMap;
        view.getClass();
        value.getClass();
        int i = d82.a[value.getType().ordinal()];
        if (i == 1) {
            view.setFadingEdgeLengthStart(value.asInt());
            view.setFadingEdgeLengthEnd(value.asInt());
        } else if (i == 2 && (asMap = value.asMap()) != null) {
            int i2 = (!asMap.hasKey("start") || asMap.getInt("start") <= 0) ? 0 : asMap.getInt("start");
            int i3 = (!asMap.hasKey("end") || asMap.getInt("end") <= 0) ? 0 : asMap.getInt("end");
            view.setFadingEdgeLengthStart(i2);
            view.setFadingEdgeLengthEnd(i3);
        }
        if (view.getFadingEdgeLengthStart() > 0 || view.getFadingEdgeLengthEnd() > 0) {
            view.setHorizontalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(jo0.c0(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setHorizontalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @qa2(name = "horizontal")
    public final void setHorizontal(b82 view, boolean horizontal) {
    }

    @qa2(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(b82 view, ReadableMap value) {
        view.getClass();
        if (value != null) {
            view.setMaintainVisibleContentPosition$ReactAndroid(new ej1(value.getInt("minIndexForVisible"), value.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(value.getInt("autoscrollToTopThreshold")) : null));
        } else {
            view.setMaintainVisibleContentPosition$ReactAndroid(null);
        }
    }

    @qa2(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(b82 view, boolean value) {
        if (view != null) {
            WeakHashMap weakHashMap = tc3.a;
            view.setNestedScrollingEnabled(value);
        }
    }

    @qa2(name = "overScrollMode")
    public void setOverScrollMode(b82 view, String value) {
        view.getClass();
        view.setOverScrollMode(nb2.j(value));
    }

    @qa2(name = "overflow")
    public final void setOverflow(b82 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @qa2(name = "pagingEnabled")
    public final void setPagingEnabled(b82 view, boolean pagingEnabled) {
        view.getClass();
        view.setPagingEnabled(pagingEnabled);
    }

    @qa2(name = "persistentScrollbar")
    public final void setPersistentScrollbar(b82 view, boolean value) {
        view.getClass();
        view.setScrollbarFadingEnabled(!value);
    }

    @qa2(name = "pointerEvents")
    public final void setPointerEvents(b82 view, String pointerEventsStr) {
        view.getClass();
        ay1.h.getClass();
        view.setPointerEvents(ls1.J(pointerEventsStr));
    }

    @qa2(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(b82 view, boolean removeClippedSubviews) {
        view.getClass();
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @qa2(defaultBoolean = true, name = "scrollEnabled")
    public final void setScrollEnabled(b82 view, boolean value) {
        view.getClass();
        view.setScrollEnabled(value);
    }

    @qa2(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(b82 view, int scrollEventThrottle) {
        view.getClass();
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @qa2(name = "scrollPerfTag")
    public final void setScrollPerfTag(b82 view, String scrollPerfTag) {
        view.getClass();
        view.setScrollPerfTag(scrollPerfTag);
    }

    @qa2(defaultBoolean = true, name = "scrollsChildToFocus")
    public final void setScrollsChildToFocus(b82 view, boolean scrollsChildToFocus) {
        view.getClass();
        view.setScrollsChildToFocus(scrollsChildToFocus);
    }

    @qa2(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(b82 view, boolean sendMomentumEvents) {
        view.getClass();
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @qa2(defaultBoolean = true, name = "showsHorizontalScrollIndicator")
    public final void setShowsHorizontalScrollIndicator(b82 view, boolean value) {
        view.getClass();
        view.setHorizontalScrollBarEnabled(value);
    }

    @qa2(name = "snapToAlignment")
    public final void setSnapToAlignment(b82 view, String alignment) {
        view.getClass();
        view.setSnapToAlignment(nb2.k(alignment));
    }

    @qa2(name = "snapToEnd")
    public final void setSnapToEnd(b82 view, boolean snapToEnd) {
        view.getClass();
        view.setSnapToEnd(snapToEnd);
    }

    @qa2(name = "snapToInterval")
    public final void setSnapToInterval(b82 view, float snapToInterval) {
        view.getClass();
        view.setSnapInterval((int) (snapToInterval * f73.D().density));
    }

    @qa2(name = "snapToOffsets")
    public final void setSnapToOffsets(b82 view, ReadableArray snapToOffsets) {
        view.getClass();
        if (snapToOffsets == null || snapToOffsets.size() == 0) {
            view.setSnapOffsets(null);
            return;
        }
        float f = f73.D().density;
        ArrayList arrayList = new ArrayList();
        int size = snapToOffsets.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Integer.valueOf((int) (snapToOffsets.getDouble(i) * f)));
        }
        view.setSnapOffsets(arrayList);
    }

    @qa2(name = "snapToStart")
    public final void setSnapToStart(b82 view, boolean snapToStart) {
        view.getClass();
        view.setSnapToStart(snapToStart);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(b82 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        view.setStateWrapper(stateWrapper);
        v92 v92Var = ir0.d;
        if (!v92Var.enableViewCulling() && !v92Var.useTraitHiddenOnAndroid()) {
            return null;
        }
        nb2.h(view, stateWrapper);
        return null;
    }
}
