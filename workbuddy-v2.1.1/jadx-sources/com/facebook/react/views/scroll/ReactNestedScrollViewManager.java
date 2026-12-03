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
import defpackage.aa2;
import defpackage.ay1;
import defpackage.ba2;
import defpackage.ca2;
import defpackage.cb2;
import defpackage.co2;
import defpackage.db2;
import defpackage.df1;
import defpackage.eb2;
import defpackage.ef1;
import defpackage.ej1;
import defpackage.f00;
import defpackage.f73;
import defpackage.ir0;
import defpackage.jo0;
import defpackage.js1;
import defpackage.ks1;
import defpackage.ls1;
import defpackage.mx2;
import defpackage.nb2;
import defpackage.ni;
import defpackage.pi;
import defpackage.qa2;
import defpackage.qi1;
import defpackage.ra2;
import defpackage.st2;
import defpackage.t92;
import defpackage.tc3;
import defpackage.tj1;
import defpackage.tx2;
import defpackage.ub2;
import defpackage.v23;
import defpackage.v92;
import defpackage.wo0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0011\u0018\u0000 s2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001tB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010 \u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b \u0010\u0017J\u001f\u0010\"\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\"\u0010\u001cJ!\u0010%\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0013H\u0007¢\u0006\u0004\b+\u0010\u0017J\u001f\u0010-\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0013H\u0007¢\u0006\u0004\b-\u0010\u0017J\u001f\u0010/\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u0013H\u0007¢\u0006\u0004\b/\u0010\u0017J\u001f\u00101\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0013H\u0007¢\u0006\u0004\b1\u0010\u0017J!\u00103\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b3\u0010)J\u001f\u00105\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0013H\u0007¢\u0006\u0004\b5\u0010\u0017J\u001f\u00108\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b:\u0010)J!\u0010;\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b;\u0010\u0017J\u001d\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u000206\u0018\u00010<H\u0016¢\u0006\u0004\b=\u0010>J)\u0010B\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u0002062\b\u0010A\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\bB\u0010CJ)\u0010B\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\r2\b\u0010A\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\bB\u0010DJ\u0017\u0010E\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u0002H\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010I\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ)\u0010M\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u0002062\u0006\u0010L\u001a\u00020\u0019H\u0007¢\u0006\u0004\bM\u0010NJ#\u0010P\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bP\u0010)J)\u0010R\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u0002062\u0006\u0010Q\u001a\u00020\u0019H\u0007¢\u0006\u0004\bR\u0010NJ+\u0010S\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010K\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0004\bS\u0010TJ!\u0010V\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010U\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bV\u0010)J\u001f\u0010X\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u00022\u0006\u0010H\u001a\u00020WH\u0016¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\bZ\u0010\u0017J\u001f\u0010\\\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020[H\u0007¢\u0006\u0004\b\\\u0010]J!\u0010_\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010^H\u0007¢\u0006\u0004\b_\u0010`J!\u0010a\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010^H\u0007¢\u0006\u0004\ba\u0010`J)\u0010g\u001a\u0004\u0018\u00010f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010c\u001a\u00020b2\u0006\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\bg\u0010hJ\u001d\u0010i\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020f\u0018\u00010<H\u0016¢\u0006\u0004\bi\u0010>J!\u0010k\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\b\u0010j\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bk\u0010)J\u001f\u0010m\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010l\u001a\u000206H\u0007¢\u0006\u0004\bm\u00109J!\u0010o\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010n\u001a\u00020\u0013H\u0007¢\u0006\u0004\bo\u0010\u0017J\u001f\u0010q\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010p\u001a\u00020\u0013H\u0007¢\u0006\u0004\bq\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010r¨\u0006u"}, d2 = {"Lcom/facebook/react/views/scroll/ReactNestedScrollViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Laa2;", "Lcb2;", "Lwo0;", "fpsListener", "<init>", "(Lwo0;)V", "Lv23;", "reactContext", "view", "prepareToRecycleView", "(Lv23;Laa2;)Laa2;", "", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lv23;)Laa2;", "", "value", "", "setScrollEnabled", "(Laa2;Z)V", "setShowsVerticalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(Laa2;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "scrollsChildToFocus", "setScrollsChildToFocus", "snapToInterval", "setSnapToInterval", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(Laa2;Lcom/facebook/react/bridge/ReadableArray;)V", "alignment", "setSnapToAlignment", "(Laa2;Ljava/lang/String;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "", "color", "setBottomFillColor", "(Laa2;I)V", "setOverScrollMode", "setNestedScrollEnabled", "", "getCommandsMap", "()Ljava/util/Map;", "scrollView", "commandId", "args", "receiveCommand", "(Laa2;ILcom/facebook/react/bridge/ReadableArray;)V", "(Laa2;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(Laa2;)V", "Ldb2;", "data", "scrollTo", "(Laa2;Ldb2;)V", "index", "borderRadius", "setBorderRadius", "(Laa2;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Laa2;ILjava/lang/Integer;)V", "overflow", "setOverflow", "Leb2;", "scrollToEnd", "(Laa2;Leb2;)V", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(Laa2;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(Laa2;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "Lub2;", "props", "Lmx2;", "stateWrapper", "", "updateState", "(Laa2;Lub2;Lmx2;)Ljava/lang/Object;", "getExportedCustomDirectEventTypeConstants", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle", "setScrollEventThrottle", "horizontal", "setHorizontal", "applyFix", "setIsInvertedVirtualizedList", "Lwo0;", "Companion", "ba2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "RCTScrollView")
/* loaded from: classes.dex */
public class ReactNestedScrollViewManager extends ViewGroupManager<aa2> implements cb2 {
    public static final ba2 Companion = new ba2();
    public static final String REACT_CLASS = "RCTScrollView";
    private final wo0 fpsListener;

    /* JADX WARN: Multi-variable type inference failed */
    public ReactNestedScrollViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ReactNestedScrollViewManager(wo0 wo0Var) {
        super(null, 1, null);
        if (ir0.d.enableViewRecyclingForScrollView()) {
            setupViewRecycling();
        }
    }

    public /* synthetic */ ReactNestedScrollViewManager(wo0 wo0Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : wo0Var);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public aa2 createViewInstance(v23 context) {
        context.getClass();
        return new aa2(context);
    }

    @Override // defpackage.cb2
    public void flashScrollIndicators(aa2 scrollView) {
        scrollView.getClass();
        scrollView.q();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return tj1.m0(new Pair("scrollTo", 1), new Pair("scrollToEnd", 2), new Pair("flashScrollIndicators", 3));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        Companion.getClass();
        co2.h.getClass();
        exportedCustomDirectEventTypeConstants.putAll(tj1.n0(new Pair(js1.i(co2.k), st2.r("registrationName", "onScroll")), new Pair(js1.i(co2.i), st2.r("registrationName", "onScrollBeginDrag")), new Pair(js1.i(co2.j), st2.r("registrationName", "onScrollEndDrag")), new Pair(js1.i(co2.l), st2.r("registrationName", "onMomentumScrollBegin")), new Pair(js1.i(co2.m), st2.r("registrationName", "onMomentumScrollEnd"))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTScrollView";
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public aa2 prepareToRecycleView(v23 reactContext, aa2 view) {
        reactContext.getClass();
        view.getClass();
        aa2 aa2Var = (aa2) super.prepareToRecycleView(reactContext, (v23) view);
        if (aa2Var != null) {
            aa2Var.J();
            if (aa2Var.getParent() != null) {
                ViewParent parent = aa2Var.getParent();
                parent.getClass();
                ((ViewGroup) parent).removeView(aa2Var);
            }
        }
        return aa2Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(aa2 scrollView, int commandId, ReadableArray args) {
        scrollView.getClass();
        tx2.R(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(aa2 scrollView, String commandId, ReadableArray args) {
        scrollView.getClass();
        commandId.getClass();
        tx2.S(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // defpackage.cb2
    public void scrollTo(aa2 scrollView, db2 data) {
        scrollView.getClass();
        data.getClass();
        int i = data.b;
        OverScroller overScroller = scrollView.V;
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
    public void scrollToEnd(aa2 scrollView, eb2 data) {
        scrollView.getClass();
        data.getClass();
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on ScrollView without child");
        }
        int paddingBottom = scrollView.getPaddingBottom() + childAt.getHeight();
        OverScroller overScroller = scrollView.V;
        if (overScroller != null && !overScroller.isFinished()) {
            overScroller.abortAnimation();
        }
        if (data.a) {
            scrollView.i(scrollView.getScrollX(), paddingBottom);
        } else {
            scrollView.scrollTo(scrollView.getScrollX(), paddingBottom);
        }
    }

    @ra2(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(aa2 view, int index, Integer color) {
        if (view != null) {
            f00.b0(view, qi1.i, color);
        }
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(aa2 view, int index, float borderRadius) {
        if (view != null) {
            f00.c0(view, (ni) ni.v.get(index), Float.isNaN(borderRadius) ? null : new df1(borderRadius, ef1.h));
        }
    }

    @qa2(name = "borderStyle")
    public final void setBorderStyle(aa2 view, String borderStyle) {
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
    public final void setBorderWidth(aa2 view, int index, float width) {
        if (view != null) {
            f00.e0(view, (qi1) qi1.v.get(index), Float.valueOf(width));
        }
    }

    @qa2(customType = "Color", defaultInt = 0, name = "endFillColor")
    public final void setBottomFillColor(aa2 view, int color) {
        view.getClass();
        view.setEndFillColor(color);
    }

    @qa2(customType = "Point", name = "contentOffset")
    public final void setContentOffset(aa2 view, ReadableMap value) {
        view.getClass();
        view.setContentOffset(value);
    }

    @qa2(name = "decelerationRate")
    public final void setDecelerationRate(aa2 view, float decelerationRate) {
        view.getClass();
        view.setDecelerationRate(decelerationRate);
    }

    @qa2(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(aa2 view, boolean disableIntervalMomentum) {
        view.getClass();
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @qa2(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(aa2 view, Dynamic value) {
        ReadableMap asMap;
        view.getClass();
        value.getClass();
        int i = ca2.a[value.getType().ordinal()];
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
            view.setVerticalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(jo0.c0(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setVerticalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @qa2(name = "horizontal")
    public final void setHorizontal(aa2 view, boolean horizontal) {
    }

    @qa2(name = "isInvertedVirtualizedList")
    public final void setIsInvertedVirtualizedList(aa2 view, boolean applyFix) {
        view.getClass();
        if (applyFix) {
            view.setVerticalScrollbarPosition(1);
        } else {
            view.setVerticalScrollbarPosition(0);
        }
    }

    @qa2(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(aa2 view, ReadableMap value) {
        view.getClass();
        if (value != null) {
            view.setMaintainVisibleContentPosition$ReactAndroid(new ej1(value.getInt("minIndexForVisible"), value.hasKey("autoscrollToTopThreshold") ? Integer.valueOf(value.getInt("autoscrollToTopThreshold")) : null));
        } else {
            view.setMaintainVisibleContentPosition$ReactAndroid(null);
        }
    }

    @qa2(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(aa2 view, boolean value) {
        if (view != null) {
            WeakHashMap weakHashMap = tc3.a;
            view.setNestedScrollingEnabled(value);
        }
    }

    @qa2(name = "overScrollMode")
    public void setOverScrollMode(aa2 view, String value) {
        view.getClass();
        view.setOverScrollMode(nb2.j(value));
    }

    @qa2(name = "overflow")
    public final void setOverflow(aa2 view, String overflow) {
        view.getClass();
        view.setOverflow(overflow);
    }

    @qa2(name = "pagingEnabled")
    public final void setPagingEnabled(aa2 view, boolean pagingEnabled) {
        view.getClass();
        view.setPagingEnabled(pagingEnabled);
    }

    @qa2(name = "persistentScrollbar")
    public final void setPersistentScrollbar(aa2 view, boolean value) {
        view.getClass();
        view.setScrollbarFadingEnabled(!value);
    }

    @qa2(name = "pointerEvents")
    public final void setPointerEvents(aa2 view, String pointerEventsStr) {
        view.getClass();
        ay1.h.getClass();
        view.setPointerEvents(ls1.J(pointerEventsStr));
    }

    @qa2(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(aa2 view, boolean removeClippedSubviews) {
        view.getClass();
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @qa2(defaultBoolean = true, name = "scrollEnabled")
    public final void setScrollEnabled(aa2 view, boolean value) {
        view.getClass();
        view.setScrollEnabled(value);
        view.setFocusable(value);
    }

    @qa2(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(aa2 view, int scrollEventThrottle) {
        view.getClass();
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @qa2(name = "scrollPerfTag")
    public final void setScrollPerfTag(aa2 view, String scrollPerfTag) {
        view.getClass();
        view.setScrollPerfTag(scrollPerfTag);
    }

    @qa2(defaultBoolean = true, name = "scrollsChildToFocus")
    public final void setScrollsChildToFocus(aa2 view, boolean scrollsChildToFocus) {
        view.getClass();
        view.setScrollsChildToFocus(scrollsChildToFocus);
    }

    @qa2(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(aa2 view, boolean sendMomentumEvents) {
        view.getClass();
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @qa2(defaultBoolean = true, name = "showsVerticalScrollIndicator")
    public final void setShowsVerticalScrollIndicator(aa2 view, boolean value) {
        view.getClass();
        view.setVerticalScrollBarEnabled(value);
    }

    @qa2(name = "snapToAlignment")
    public final void setSnapToAlignment(aa2 view, String alignment) {
        view.getClass();
        view.setSnapToAlignment(nb2.k(alignment));
    }

    @qa2(name = "snapToEnd")
    public final void setSnapToEnd(aa2 view, boolean snapToEnd) {
        view.getClass();
        view.setSnapToEnd(snapToEnd);
    }

    @qa2(name = "snapToInterval")
    public final void setSnapToInterval(aa2 view, float snapToInterval) {
        view.getClass();
        view.setSnapInterval((int) (snapToInterval * f73.D().density));
    }

    @qa2(name = "snapToOffsets")
    public final void setSnapToOffsets(aa2 view, ReadableArray snapToOffsets) {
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
    public final void setSnapToStart(aa2 view, boolean snapToStart) {
        view.getClass();
        view.setSnapToStart(snapToStart);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(aa2 view, ub2 props, mx2 stateWrapper) {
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
