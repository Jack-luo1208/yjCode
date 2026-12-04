package com.facebook.react.views.switchview;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import defpackage.a21;
import defpackage.ac2;
import defpackage.bc2;
import defpackage.cc2;
import defpackage.fd3;
import defpackage.jo0;
import defpackage.kj3;
import defpackage.n4;
import defpackage.nd1;
import defpackage.pd3;
import defpackage.qa2;
import defpackage.v23;
import defpackage.zb2;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u0000 D2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001e\u0010\u001bJ!\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b!\u0010 J!\u0010\"\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\"\u0010 J!\u0010#\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b#\u0010 J!\u0010$\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b$\u0010 J\u001f\u0010%\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010\u001bJ\u001f\u0010'\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020.H\u0014¢\u0006\u0004\b/\u00100J_\u0010?\u001a\u00020>2\u0006\u0010\u000f\u001a\u0002012\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u0001022\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002062\u0006\u0010;\u001a\u0002082\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bA\u0010\u001bR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/facebook/react/views/switchview/ReactSwitchManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lzb2;", "Lnd1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "createShadowNodeInstance", "()Lnd1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "Lv23;", "context", "createViewInstance", "(Lv23;)Lzb2;", "view", "", "backgroundColor", "", "setBackgroundColor", "(Lzb2;I)V", "", "value", "setDisabled", "(Lzb2;Z)V", "setEnabled", "setOn", "setValue", "setThumbTintColor", "(Lzb2;Ljava/lang/Integer;)V", "setThumbColor", "setTrackColorForFalse", "setTrackColorForTrue", "setTrackTintColor", "setNativeValue", "reactContext", "addEventEmitters", "(Lv23;Lzb2;)V", "root", "", "extraData", "updateExtraData", "(Lzb2;Ljava/lang/Object;)V", "Lfd3;", "getDelegate", "()Lfd3;", "Landroid/content/Context;", "Lcom/facebook/react/bridge/ReadableMap;", "localData", "props", "state", "", "width", "Lkj3;", "widthMode", "height", "heightMode", "", "attachmentsPositions", "", "measure", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLkj3;FLkj3;[F)J", "setValueInternal", "delegate", "Lfd3;", "Companion", "cc2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReactSwitchManager extends BaseViewManager<zb2, nd1> implements pd3 {
    public static final cc2 Companion = new cc2();
    private static final CompoundButton.OnCheckedChangeListener ON_CHECKED_CHANGE_LISTENER = new bc2();
    public static final String REACT_CLASS = "AndroidSwitch";
    private final fd3 delegate = new n4(this, 3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ON_CHECKED_CHANGE_LISTENER$lambda$2(CompoundButton compoundButton, boolean z) {
        compoundButton.getClass();
        Context context = compoundButton.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        a21.x(reactContext).a(new ac2(a21.C(reactContext), compoundButton.getId(), z));
    }

    private final void setValueInternal(zb2 view, boolean value) {
        view.setOnCheckedChangeListener(null);
        view.setOn(value);
        view.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 reactContext, zb2 view) {
        reactContext.getClass();
        view.getClass();
        view.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public nd1 createShadowNodeInstance() {
        return new nd1();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public zb2 createViewInstance(v23 context) {
        context.getClass();
        zb2 zb2Var = new zb2(context);
        zb2Var.setShowText(false);
        return zb2Var;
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
        context.getClass();
        widthMode.getClass();
        heightMode.getClass();
        zb2 zb2Var = new zb2(context);
        zb2Var.setShowText(false);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        zb2Var.measure(makeMeasureSpec, makeMeasureSpec);
        float b0 = jo0.b0(zb2Var.getMeasuredWidth());
        float b02 = jo0.b0(zb2Var.getMeasuredHeight());
        return (Float.floatToRawIntBits(b0) << 32) | Float.floatToRawIntBits(b02);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setBackgroundColor(zb2 view, int backgroundColor) {
        view.getClass();
        view.setBackgroundColor(backgroundColor);
    }

    public /* bridge */ void setDisabled(View view, boolean z) {
        setDisabled((zb2) view, z);
    }

    @qa2(defaultBoolean = false, name = "disabled")
    public void setDisabled(zb2 view, boolean value) {
        view.getClass();
        view.setEnabled(!value);
    }

    public /* bridge */ void setEnabled(View view, boolean z) {
        setEnabled((zb2) view, z);
    }

    @qa2(defaultBoolean = true, name = "enabled")
    public void setEnabled(zb2 view, boolean value) {
        view.getClass();
        view.setEnabled(value);
    }

    public /* bridge */ void setNativeValue(View view, boolean z) {
        setNativeValue((zb2) view, z);
    }

    public void setNativeValue(zb2 view, boolean value) {
        view.getClass();
        setValueInternal(view, value);
    }

    public /* bridge */ void setOn(View view, boolean z) {
        setOn((zb2) view, z);
    }

    @qa2(name = "on")
    public void setOn(zb2 view, boolean value) {
        view.getClass();
        setValueInternal(view, value);
    }

    public /* bridge */ void setThumbColor(View view, Integer num) {
        setThumbColor((zb2) view, num);
    }

    @qa2(customType = "Color", name = "thumbColor")
    public void setThumbColor(zb2 view, Integer value) {
        view.getClass();
        view.setThumbColor(value);
    }

    public /* bridge */ void setThumbTintColor(View view, Integer num) {
        setThumbTintColor((zb2) view, num);
    }

    @qa2(customType = "Color", name = "thumbTintColor")
    public void setThumbTintColor(zb2 view, Integer value) {
        view.getClass();
        setThumbColor(view, value);
    }

    public /* bridge */ void setTrackColorForFalse(View view, Integer num) {
        setTrackColorForFalse((zb2) view, num);
    }

    @qa2(customType = "Color", name = "trackColorForFalse")
    public void setTrackColorForFalse(zb2 view, Integer value) {
        view.getClass();
        view.setTrackColorForFalse(value);
    }

    public /* bridge */ void setTrackColorForTrue(View view, Integer num) {
        setTrackColorForTrue((zb2) view, num);
    }

    @qa2(customType = "Color", name = "trackColorForTrue")
    public void setTrackColorForTrue(zb2 view, Integer value) {
        view.getClass();
        view.setTrackColorForTrue(value);
    }

    public /* bridge */ void setTrackTintColor(View view, Integer num) {
        setTrackTintColor((zb2) view, num);
    }

    @qa2(customType = "Color", name = "trackTintColor")
    public void setTrackTintColor(zb2 view, Integer value) {
        view.getClass();
        view.setTrackColor(value);
    }

    public /* bridge */ void setValue(View view, boolean z) {
        setValue((zb2) view, z);
    }

    @qa2(name = "value")
    public void setValue(zb2 view, boolean value) {
        view.getClass();
        setValueInternal(view, value);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(zb2 root, Object extraData) {
        root.getClass();
        extraData.getClass();
    }
}
