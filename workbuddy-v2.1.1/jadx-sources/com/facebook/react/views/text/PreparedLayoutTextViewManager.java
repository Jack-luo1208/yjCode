package com.facebook.react.views.text;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.Spanned;
import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import defpackage.a03;
import defpackage.ay1;
import defpackage.cz1;
import defpackage.df1;
import defpackage.ef1;
import defpackage.f00;
import defpackage.f73;
import defpackage.fu;
import defpackage.hv1;
import defpackage.ij;
import defpackage.ks1;
import defpackage.ls1;
import defpackage.mx2;
import defpackage.n20;
import defpackage.nd1;
import defpackage.ni;
import defpackage.pa3;
import defpackage.pi;
import defpackage.qa2;
import defpackage.qi1;
import defpackage.ra2;
import defpackage.rc2;
import defpackage.rf2;
import defpackage.sc2;
import defpackage.t92;
import defpackage.tc3;
import defpackage.ub2;
import defpackage.uj1;
import defpackage.v23;
import defpackage.vc2;
import defpackage.w82;
import defpackage.wx0;
import defpackage.zc0;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 Y2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00020\u00042\u00020\u0005:\u0001ZB\u0015\b\u0017\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00170!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'H\u0007¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'H\u0007¢\u0006\u0004\b,\u0010*J!\u0010/\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b/\u00100J'\u00104\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\u0006\u00103\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b7\u0010&J'\u00109\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\u0006\u00108\u001a\u000202H\u0007¢\u0006\u0004\b9\u00105J)\u0010:\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u00101\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010<\u001a\u00020'H\u0007¢\u0006\u0004\b=\u0010*J7\u0010B\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020-H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030DH\u0016¢\u0006\u0004\bE\u0010FJ'\u0010J\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00022\u0006\u0010I\u001a\u00020H2\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010L\u001a\u0004\u0018\u00010H2\u0006\u0010G\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u00022\u0006\u00101\u001a\u00020-H\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020-2\u0006\u0010G\u001a\u00020\u0002H\u0016¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020'H\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010V\u001a\u00020\u00112\u0006\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bV\u0010WR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010X¨\u0006["}, d2 = {"Lcom/facebook/react/views/text/PreparedLayoutTextViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/text/PreparedLayoutTextView;", "Lnd1;", "Lwx0;", "Lvc2;", "reactTextViewManagerCallback", "<init>", "(Lvc2;)V", "Lv23;", "reactContext", "view", "prepareToRecycleView", "(Lv23;Lcom/facebook/react/views/text/PreparedLayoutTextView;)Lcom/facebook/react/views/text/PreparedLayoutTextView;", "", "getName", "()Ljava/lang/String;", "", "updateViewAccessibility", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;)V", "context", "createViewInstance", "(Lv23;)Lcom/facebook/react/views/text/PreparedLayoutTextView;", "", "extraData", "updateExtraData", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/Object;)V", "Lub2;", "props", "Lmx2;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Lub2;Lmx2;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "overflow", "setOverflow", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/String;)V", "", "accessible", "setAccessible", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Z)V", "isSelectable", "setSelectable", "", "color", "setSelectionColor", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Ljava/lang/Integer;)V", "index", "", "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;ILjava/lang/Integer;)V", "disabled", "setDisabled", "left", "top", "right", "bottom", "setPadding", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;IIII)V", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "parent", "Landroid/view/View;", "child", "addView", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;Landroid/view/View;I)V", "getChildAt", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;I)Landroid/view/View;", "removeViewAt", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;I)V", "getChildCount", "(Lcom/facebook/react/views/text/PreparedLayoutTextView;)I", "needsCustomLayoutForChildren", "()Z", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "Lvc2;", "Companion", "cz1", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "RCTText")
/* loaded from: classes.dex */
public final class PreparedLayoutTextViewManager extends BaseViewManager<PreparedLayoutTextView, nd1> implements wx0, vc2 {
    public static final cz1 Companion = new cz1();
    public static final String REACT_CLASS = "RCTText";
    private final vc2 reactTextViewManagerCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public PreparedLayoutTextViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PreparedLayoutTextViewManager(vc2 vc2Var) {
        this.reactTextViewManagerCallback = vc2Var;
        setupViewRecycling();
    }

    public /* synthetic */ PreparedLayoutTextViewManager(vc2 vc2Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : vc2Var);
    }

    @Override // defpackage.wx0
    public void addView(PreparedLayoutTextView parent, View child, int index) {
        parent.getClass();
        child.getClass();
        parent.addView(child, index);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public PreparedLayoutTextView createViewInstance(v23 context) {
        context.getClass();
        PreparedLayoutTextView preparedLayoutTextView = new PreparedLayoutTextView(context);
        preparedLayoutTextView.h = zc0.h;
        preparedLayoutTextView.overflow = hv1.i;
        preparedLayoutTextView.setWillNotDraw(false);
        return preparedLayoutTextView;
    }

    @Override // defpackage.wx0
    public View getChildAt(PreparedLayoutTextView parent, int index) {
        parent.getClass();
        return parent.getChildAt(index);
    }

    @Override // defpackage.wx0
    public int getChildCount(PreparedLayoutTextView parent) {
        parent.getClass();
        return parent.getChildCount();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topTextLayout", uj1.k0(new Pair("registrationName", "onTextLayout")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTText";
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends nd1> getShadowNodeClass() {
        return nd1.class;
    }

    @Override // defpackage.xx0
    public boolean needsCustomLayoutForChildren() {
        return false;
    }

    @Override // defpackage.vc2
    public void onPostProcessSpannable(Spannable text) {
        text.getClass();
        vc2 vc2Var = this.reactTextViewManagerCallback;
        if (vc2Var != null) {
            vc2Var.onPostProcessSpannable(text);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public PreparedLayoutTextView prepareToRecycleView(v23 reactContext, PreparedLayoutTextView view) {
        reactContext.getClass();
        view.getClass();
        PreparedLayoutTextView preparedLayoutTextView = (PreparedLayoutTextView) super.prepareToRecycleView(reactContext, (v23) view);
        if (preparedLayoutTextView != null) {
            if (preparedLayoutTextView.getBackground() instanceof fu) {
                Drawable background = preparedLayoutTextView.getBackground();
                background.getClass();
                preparedLayoutTextView.setBackground(((fu) background).i);
            }
            preparedLayoutTextView.setOverflow(hv1.i);
            preparedLayoutTextView.h = zc0.h;
            preparedLayoutTextView.i = null;
            preparedLayoutTextView.selectionColor = null;
            preparedLayoutTextView.setPreparedLayout(null);
        }
        return preparedLayoutTextView;
    }

    @Override // defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // defpackage.wx0
    public void removeViewAt(PreparedLayoutTextView parent, int index) {
        parent.getClass();
        parent.removeViewAt(index);
    }

    @qa2(name = "accessible")
    public final void setAccessible(PreparedLayoutTextView view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @ra2(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public final void setBorderColor(PreparedLayoutTextView view, int index, Integer color) {
        view.getClass();
        f00.b0(view, qi1.values()[index], color);
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(PreparedLayoutTextView view, int index, float borderRadius) {
        view.getClass();
        f00.c0(view, ni.values()[index], Float.isNaN(borderRadius) ? null : new df1(borderRadius, ef1.h));
    }

    @qa2(name = "borderStyle")
    public final void setBorderStyle(PreparedLayoutTextView view, String borderStyle) {
        pi k;
        view.getClass();
        if (borderStyle == null) {
            k = null;
        } else {
            pi.h.getClass();
            k = ks1.k(borderStyle);
        }
        f00.d0(view, k);
    }

    @ra2(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public final void setBorderWidth(PreparedLayoutTextView view, int index, float width) {
        view.getClass();
        f00.e0(view, qi1.values()[index], Float.valueOf(width));
    }

    @qa2(defaultBoolean = false, name = "disabled")
    public final void setDisabled(PreparedLayoutTextView view, boolean disabled) {
        view.getClass();
        view.setEnabled(!disabled);
    }

    @qa2(name = "overflow")
    public final void setOverflow(PreparedLayoutTextView view, String overflow) {
        view.getClass();
        view.setOverflow(ls1.D(hv1.h, overflow));
        n20.e0(view, ay1.l, view.getOverflow());
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(PreparedLayoutTextView view, int left, int top, int right, int bottom) {
        view.getClass();
        view.setPadding(left, top, right, bottom);
    }

    @qa2(defaultBoolean = false, name = "selectable")
    public final void setSelectable(PreparedLayoutTextView view, boolean isSelectable) {
        view.getClass();
        if (isSelectable) {
            w82.r("selectable Text should use SelectableTextViewManager instead of PreparedLayoutViewManager");
        }
    }

    @qa2(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(PreparedLayoutTextView view, Integer color) {
        view.getClass();
        if (color != null) {
            view.setSelectionColor(color);
            return;
        }
        Context context = view.getContext();
        context.getClass();
        view.setSelectionColor(Integer.valueOf(ij.s(context)));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(PreparedLayoutTextView view, Object extraData) {
        view.getClass();
        extraData.getClass();
        a03 a03Var = new a03("PreparedLayoutTextViewManager.updateExtraData");
        try {
            PreparedLayout preparedLayout = (PreparedLayout) extraData;
            Layout layout = preparedLayout.a;
            view.setPreparedLayout(preparedLayout);
            if (layout.getText() instanceof Spanned) {
                CharSequence text = layout.getText();
                text.getClass();
                rc2 rc2Var = new rc2((Spanned) text);
                if (rc2Var.a.size() <= 0) {
                    rc2Var = null;
                }
                view.setTag(R.id.accessibility_links, rc2Var);
                int i = sc2.y;
                tc3.p(view, new sc2(view.getImportantForAccessibility(), view, view.isFocusable()));
            }
            pa3.g(a03Var, null);
        } finally {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(PreparedLayoutTextView view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        props.getClass();
        stateWrapper.getClass();
        rf2 rf2Var = stateWrapper instanceof rf2 ? (rf2) stateWrapper : null;
        if (rf2Var != null) {
            return rf2Var.getStateDataReference();
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void updateViewAccessibility(PreparedLayoutTextView view) {
        view.getClass();
        int i = sc2.y;
        f73.V(view.getImportantForAccessibility(), view, view.isFocusable());
    }
}
