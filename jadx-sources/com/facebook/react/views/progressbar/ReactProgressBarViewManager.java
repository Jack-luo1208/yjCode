package com.facebook.react.views.progressbar;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import defpackage.b02;
import defpackage.fd3;
import defpackage.jo0;
import defpackage.kj3;
import defpackage.n4;
import defpackage.nd1;
import defpackage.pa2;
import defpackage.pd3;
import defpackage.qa2;
import defpackage.t92;
import defpackage.v23;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 D2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u001b\u0010\u0017J!\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0011J!\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u001d\u0010\u0011J\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030 H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0014¢\u0006\u0004\b+\u0010,J_\u0010;\u001a\u00020:2\u0006\u0010\n\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00100\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u00010.2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002022\u0006\u00107\u001a\u0002042\b\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b;\u0010<R2\u0010?\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120>0=8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b?\u0010@\u0012\u0004\bA\u0010\u0005R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/facebook/react/views/progressbar/ReactProgressBarViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lb02;", "Lnd1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "context", "createViewInstance", "(Lv23;)Lb02;", "view", "value", "", "setStyleAttr", "(Lb02;Ljava/lang/String;)V", "", "setColor", "(Lb02;Ljava/lang/Integer;)V", "", "setIndeterminate", "(Lb02;Z)V", "", "setProgress", "(Lb02;D)V", "setAnimating", "setTestID", "setTypeAttr", "createShadowNodeInstance", "()Lnd1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "root", "", "extraData", "updateExtraData", "(Lb02;Ljava/lang/Object;)V", "onAfterUpdateTransaction", "(Lb02;)V", "Lfd3;", "getDelegate", "()Lfd3;", "Landroid/content/Context;", "Lcom/facebook/react/bridge/ReadableMap;", "localData", "props", "state", "", "width", "Lkj3;", "widthMode", "height", "heightMode", "", "attachmentsPositions", "", "measure", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLkj3;FLkj3;[F)J", "Ljava/util/WeakHashMap;", "Landroid/util/Pair;", "measuredStyles", "Ljava/util/WeakHashMap;", "getMeasuredStyles$annotations", "delegate", "Lfd3;", "Companion", "pa2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ReactProgressBarViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ReactProgressBarViewManager extends BaseViewManager<b02, nd1> implements pd3 {
    public static final String DEFAULT_STYLE = "Normal";
    public static final String PROP_ANIMATING = "animating";
    public static final String PROP_ATTR = "typeAttr";
    public static final String PROP_INDETERMINATE = "indeterminate";
    public static final String PROP_PROGRESS = "progress";
    public static final String PROP_STYLE = "styleAttr";
    public static final String REACT_CLASS = "AndroidProgressBar";
    public static final pa2 Companion = new pa2();
    private static final Object progressBarCtorLock = new Object();
    private final WeakHashMap<Integer, Pair<Integer, Integer>> measuredStyles = new WeakHashMap<>();
    private final fd3 delegate = new n4(this, 1);

    private static /* synthetic */ void getMeasuredStyles$annotations() {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public nd1 createShadowNodeInstance() {
        return new nd1();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public b02 createViewInstance(v23 context) {
        context.getClass();
        b02 b02Var = new b02(context);
        b02Var.i = true;
        b02Var.j = true;
        return b02Var;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<nd1> getShadowNodeClass() {
        return nd1.class;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public long measure(Context context, ReadableMap localData, ReadableMap props, ReadableMap state, float width, kj3 widthMode, float height, kj3 heightMode, float[] attachmentsPositions) {
        ProgressBar progressBar;
        context.getClass();
        widthMode.getClass();
        heightMode.getClass();
        pa2 pa2Var = Companion;
        String string = props != null ? props.getString(PROP_STYLE) : null;
        pa2Var.getClass();
        int a = pa2.a(string);
        WeakHashMap<Integer, Pair<Integer, Integer>> weakHashMap = this.measuredStyles;
        Integer valueOf = Integer.valueOf(a);
        Pair<Integer, Integer> pair = weakHashMap.get(valueOf);
        if (pair == null) {
            synchronized (progressBarCtorLock) {
                progressBar = new ProgressBar(context, null, a);
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            progressBar.measure(makeMeasureSpec, makeMeasureSpec);
            pair = Pair.create(Integer.valueOf(progressBar.getMeasuredWidth()), Integer.valueOf(progressBar.getMeasuredHeight()));
            weakHashMap.put(valueOf, pair);
        }
        Pair<Integer, Integer> pair2 = pair;
        float b0 = jo0.b0(((Number) pair2.first).intValue());
        return Float.floatToRawIntBits(jo0.b0(((Number) pair2.second).intValue())) | (Float.floatToRawIntBits(b0) << 32);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(b02 view) {
        view.getClass();
        view.a();
    }

    public /* bridge */ void setAnimating(View view, boolean z) {
        setAnimating((b02) view, z);
    }

    @qa2(name = PROP_ANIMATING)
    public void setAnimating(b02 view, boolean value) {
        view.getClass();
        view.setAnimating$ReactAndroid(value);
    }

    public /* bridge */ void setColor(View view, Integer num) {
        setColor((b02) view, num);
    }

    @qa2(customType = "Color", name = "color")
    public void setColor(b02 view, Integer value) {
        view.getClass();
        view.setColor$ReactAndroid(value);
    }

    public /* bridge */ void setIndeterminate(View view, boolean z) {
        setIndeterminate((b02) view, z);
    }

    @qa2(name = PROP_INDETERMINATE)
    public void setIndeterminate(b02 view, boolean value) {
        view.getClass();
        view.setIndeterminate$ReactAndroid(value);
    }

    public /* bridge */ void setProgress(View view, double d) {
        setProgress((b02) view, d);
    }

    @qa2(name = PROP_PROGRESS)
    public void setProgress(b02 view, double value) {
        view.getClass();
        view.setProgress$ReactAndroid(value);
    }

    public /* bridge */ void setStyleAttr(View view, String str) {
        setStyleAttr((b02) view, str);
    }

    @qa2(name = PROP_STYLE)
    public void setStyleAttr(b02 view, String value) {
        view.getClass();
        view.setStyle$ReactAndroid(value);
    }

    public /* bridge */ void setTestID(View view, String str) {
        setTestID((b02) view, str);
    }

    public void setTestID(b02 view, String value) {
        view.getClass();
        super.setTestId(view, value);
    }

    public /* bridge */ void setTypeAttr(View view, String str) {
        setTypeAttr((b02) view, str);
    }

    @qa2(name = PROP_ATTR)
    public void setTypeAttr(b02 view, String value) {
        view.getClass();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(b02 root, Object extraData) {
        root.getClass();
        extraData.getClass();
    }
}
