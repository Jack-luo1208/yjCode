package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.fd3;
import defpackage.mx2;
import defpackage.n4;
import defpackage.on2;
import defpackage.pd3;
import defpackage.pn2;
import defpackage.sn2;
import defpackage.t92;
import defpackage.tj1;
import defpackage.ub2;
import defpackage.v23;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 p2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001qB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b(\u0010\u001dJ\u001f\u0010+\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020%H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010-\u001a\u00020%H\u0016¢\u0006\u0004\b.\u0010,J\u001f\u00100\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010/\u001a\u00020%H\u0016¢\u0006\u0004\b0\u0010,J\u001f\u00102\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u00101\u001a\u00020%H\u0016¢\u0006\u0004\b2\u0010,J\u001f\u00104\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u00103\u001a\u00020%H\u0016¢\u0006\u0004\b4\u0010,J!\u00106\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b6\u00107J!\u00109\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b9\u00107J\u001f\u0010;\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010:\u001a\u00020\u000fH\u0016¢\u0006\u0004\b;\u0010 J!\u0010=\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b=\u00107J!\u0010?\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010>\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b?\u0010@J!\u0010B\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bB\u0010@J\u001f\u0010D\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010C\u001a\u00020%H\u0016¢\u0006\u0004\bD\u0010,J\u001f\u0010F\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010E\u001a\u00020%H\u0016¢\u0006\u0004\bF\u0010,J!\u0010H\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010G\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bH\u0010@J\u001f\u0010J\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010I\u001a\u00020%H\u0016¢\u0006\u0004\bJ\u0010,J\u001f\u0010L\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010K\u001a\u00020%H\u0016¢\u0006\u0004\bL\u0010,J\u001f\u0010N\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010M\u001a\u00020%H\u0016¢\u0006\u0004\bN\u0010,J!\u0010P\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bP\u00107J!\u0010R\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\bR\u0010,J\u001b\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190SH\u0016¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00020VH\u0014¢\u0006\u0004\bW\u0010XJ#\u0010Y\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bY\u00107J#\u0010Z\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bZ\u00107J!\u0010[\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020\u000fH\u0016¢\u0006\u0004\b[\u0010 J!\u0010\\\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\b\\\u0010,J!\u0010]\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\b]\u0010,J#\u0010^\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b^\u00107J!\u0010_\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020\u000fH\u0016¢\u0006\u0004\b_\u0010 J#\u0010`\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b`\u00107J#\u0010a\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\ba\u0010@J!\u0010b\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\bb\u0010,J#\u0010c\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\bc\u0010@J!\u0010d\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u0006\u0010Q\u001a\u00020%H\u0016¢\u0006\u0004\bd\u0010,J#\u0010e\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\be\u00107J#\u0010f\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bf\u00107J\u001f\u0010h\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00022\u0006\u0010g\u001a\u00020%H\u0016¢\u0006\u0004\bh\u0010,J#\u0010j\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\bj\u0010kJ#\u0010l\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010iH\u0016¢\u0006\u0004\bl\u0010kJ#\u0010m\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010Q\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bm\u00107R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lon2;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lon2;", "parent", "Landroid/view/View;", "child", "", "index", "", "addView", "(Lon2;Landroid/view/View;I)V", "view", "Lub2;", "props", "Lmx2;", "stateWrapper", "", "updateState", "(Lon2;Lub2;Lmx2;)Ljava/lang/Object;", "onDropViewInstance", "(Lon2;)V", "removeAllViews", "removeViewAt", "(Lon2;I)V", "getChildCount", "(Lon2;)I", "getChildAt", "(Lon2;I)Landroid/view/View;", "", "needsCustomLayoutForChildren", "()Z", "onAfterUpdateTransaction", "config", "consumeTopInset", "setConsumeTopInset", "(Lon2;Z)V", "consumeLeftInset", "setConsumeLeftInset", "consumeRightInset", "setConsumeRightInset", "consumeBottomInset", "setConsumeBottomInset", "legacyTopInsetBehavior", "setLegacyTopInsetBehavior", "title", "setTitle", "(Lon2;Ljava/lang/String;)V", "titleFontFamily", "setTitleFontFamily", "titleFontSize", "setTitleFontSize", "titleFontWeight", "setTitleFontWeight", "titleColor", "setTitleColor", "(Lon2;Ljava/lang/Integer;)V", "backgroundColor", "setBackgroundColor", "hideShadow", "setHideShadow", "hideBackButton", "setHideBackButton", "color", "setColor", "hidden", "setHidden", "translucent", "setTranslucent", "backButtonInCustomView", "setBackButtonInCustomView", "direction", "setDirection", "value", "setSynchronousShadowStateUpdatesEnabled", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Lfd3;", "getDelegate", "()Lfd3;", "setBackTitle", "setBackTitleFontFamily", "setBackTitleFontSize", "setBackTitleVisible", "setLargeTitle", "setLargeTitleFontFamily", "setLargeTitleFontSize", "setLargeTitleFontWeight", "setLargeTitleBackgroundColor", "setLargeTitleHideShadow", "setLargeTitleColor", "setDisableBackButtonMenu", "setBackButtonDisplayMode", "setBlurEffect", "topInsetEnabled", "setTopInsetEnabled", "Lcom/facebook/react/bridge/ReadableArray;", "setHeaderLeftBarButtonItems", "(Lon2;Lcom/facebook/react/bridge/ReadableArray;)V", "setHeaderRightBarButtonItems", "setUserInterfaceStyle", "delegate", "Lfd3;", "Companion", "pn2", "react-native-screens_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = ScreenStackHeaderConfigViewManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class ScreenStackHeaderConfigViewManager extends ViewGroupManager<on2> implements pd3 {
    public static final pn2 Companion = new pn2();
    public static final String REACT_CLASS = "RNSScreenStackHeaderConfig";
    private final fd3 delegate;

    public ScreenStackHeaderConfigViewManager() {
        super(null, 1, null);
        this.delegate = new n4(this, 16);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(on2 parent, View child, int index) {
        parent.getClass();
        child.getClass();
        if (!(child instanceof sn2)) {
            throw new JSApplicationCausedNativeException("Config children should be of type RNSScreenStackHeaderSubview");
        }
        parent.n.add(index, (sn2) child);
        parent.b();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public on2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new on2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(on2 parent, int index) {
        parent.getClass();
        Object obj = parent.n.get(index);
        obj.getClass();
        return (sn2) obj;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(on2 parent) {
        parent.getClass();
        return parent.getConfigSubviewsCount();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return tj1.m0(new Pair("topAttached", tj1.m0(new Pair("registrationName", "onAttached"))), new Pair("topDetached", tj1.m0(new Pair("registrationName", "onDetached"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.xx0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(on2 parent) {
        parent.getClass();
        super.onAfterUpdateTransaction((ScreenStackHeaderConfigViewManager) parent);
        parent.d();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(on2 view) {
        view.getClass();
        view.F = true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public void removeAllViews(on2 parent) {
        parent.getClass();
        parent.n.clear();
        parent.b();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(on2 parent, int index) {
        parent.getClass();
        parent.n.remove(index);
        parent.b();
    }

    public /* bridge */ void setBackButtonDisplayMode(View view, String str) {
        setBackButtonDisplayMode((on2) view, str);
    }

    public void setBackButtonDisplayMode(on2 view, String value) {
    }

    public /* bridge */ void setBackButtonInCustomView(View view, boolean z) {
        setBackButtonInCustomView((on2) view, z);
    }

    public void setBackButtonInCustomView(on2 config, boolean backButtonInCustomView) {
        config.getClass();
        config.setBackButtonInCustomView(backButtonInCustomView);
    }

    public /* bridge */ void setBackTitle(View view, String str) {
        setBackTitle((on2) view, str);
    }

    public void setBackTitle(on2 view, String value) {
    }

    public /* bridge */ void setBackTitleFontFamily(View view, String str) {
        setBackTitleFontFamily((on2) view, str);
    }

    public void setBackTitleFontFamily(on2 view, String value) {
    }

    public /* bridge */ void setBackTitleFontSize(View view, int i) {
        setBackTitleFontSize((on2) view, i);
    }

    public void setBackTitleFontSize(on2 view, int value) {
    }

    public /* bridge */ void setBackTitleVisible(View view, boolean z) {
        setBackTitleVisible((on2) view, z);
    }

    public void setBackTitleVisible(on2 view, boolean value) {
    }

    public /* bridge */ void setBackgroundColor(View view, Integer num) {
        setBackgroundColor((on2) view, num);
    }

    public void setBackgroundColor(on2 config, Integer backgroundColor) {
        config.getClass();
        config.setBackgroundColor(backgroundColor);
    }

    public /* bridge */ void setBlurEffect(View view, String str) {
        setBlurEffect((on2) view, str);
    }

    public void setBlurEffect(on2 view, String value) {
    }

    public /* bridge */ void setColor(View view, Integer num) {
        setColor((on2) view, num);
    }

    public void setColor(on2 config, Integer color) {
        config.getClass();
        config.setTintColor(color != null ? color.intValue() : 0);
    }

    public /* bridge */ void setConsumeBottomInset(View view, boolean z) {
        setConsumeBottomInset((on2) view, z);
    }

    public void setConsumeBottomInset(on2 config, boolean consumeBottomInset) {
        config.getClass();
        config.setConsumeBottomInset(consumeBottomInset);
    }

    public /* bridge */ void setConsumeLeftInset(View view, boolean z) {
        setConsumeLeftInset((on2) view, z);
    }

    public void setConsumeLeftInset(on2 config, boolean consumeLeftInset) {
        config.getClass();
        config.setConsumeLeftInset(consumeLeftInset);
    }

    public /* bridge */ void setConsumeRightInset(View view, boolean z) {
        setConsumeRightInset((on2) view, z);
    }

    public void setConsumeRightInset(on2 config, boolean consumeRightInset) {
        config.getClass();
        config.setConsumeRightInset(consumeRightInset);
    }

    public /* bridge */ void setConsumeTopInset(View view, boolean z) {
        setConsumeTopInset((on2) view, z);
    }

    public void setConsumeTopInset(on2 config, boolean consumeTopInset) {
        config.getClass();
        config.setConsumeTopInset(consumeTopInset);
    }

    public /* bridge */ void setDirection(View view, String str) {
        setDirection((on2) view, str);
    }

    public void setDirection(on2 config, String direction) {
        config.getClass();
        config.setDirection(direction);
    }

    public /* bridge */ void setDisableBackButtonMenu(View view, boolean z) {
        setDisableBackButtonMenu((on2) view, z);
    }

    public void setDisableBackButtonMenu(on2 view, boolean value) {
    }

    public /* bridge */ void setHeaderLeftBarButtonItems(View view, ReadableArray readableArray) {
        setHeaderLeftBarButtonItems((on2) view, readableArray);
    }

    public void setHeaderLeftBarButtonItems(on2 view, ReadableArray value) {
    }

    public /* bridge */ void setHeaderRightBarButtonItems(View view, ReadableArray readableArray) {
        setHeaderRightBarButtonItems((on2) view, readableArray);
    }

    public void setHeaderRightBarButtonItems(on2 view, ReadableArray value) {
    }

    public /* bridge */ void setHidden(View view, boolean z) {
        setHidden((on2) view, z);
    }

    public void setHidden(on2 config, boolean hidden) {
        config.getClass();
        config.setHidden(hidden);
    }

    public /* bridge */ void setHideBackButton(View view, boolean z) {
        setHideBackButton((on2) view, z);
    }

    public void setHideBackButton(on2 config, boolean hideBackButton) {
        config.getClass();
        config.setHideBackButton(hideBackButton);
    }

    public /* bridge */ void setHideShadow(View view, boolean z) {
        setHideShadow((on2) view, z);
    }

    public void setHideShadow(on2 config, boolean hideShadow) {
        config.getClass();
        config.setHideShadow(hideShadow);
    }

    public /* bridge */ void setLargeTitle(View view, boolean z) {
        setLargeTitle((on2) view, z);
    }

    public void setLargeTitle(on2 view, boolean value) {
    }

    public /* bridge */ void setLargeTitleBackgroundColor(View view, Integer num) {
        setLargeTitleBackgroundColor((on2) view, num);
    }

    public void setLargeTitleBackgroundColor(on2 view, Integer value) {
    }

    public /* bridge */ void setLargeTitleColor(View view, Integer num) {
        setLargeTitleColor((on2) view, num);
    }

    public void setLargeTitleColor(on2 view, Integer value) {
    }

    public /* bridge */ void setLargeTitleFontFamily(View view, String str) {
        setLargeTitleFontFamily((on2) view, str);
    }

    public void setLargeTitleFontFamily(on2 view, String value) {
    }

    public /* bridge */ void setLargeTitleFontSize(View view, int i) {
        setLargeTitleFontSize((on2) view, i);
    }

    public void setLargeTitleFontSize(on2 view, int value) {
    }

    public /* bridge */ void setLargeTitleFontWeight(View view, String str) {
        setLargeTitleFontWeight((on2) view, str);
    }

    public void setLargeTitleFontWeight(on2 view, String value) {
    }

    public /* bridge */ void setLargeTitleHideShadow(View view, boolean z) {
        setLargeTitleHideShadow((on2) view, z);
    }

    public void setLargeTitleHideShadow(on2 view, boolean value) {
    }

    public /* bridge */ void setLegacyTopInsetBehavior(View view, boolean z) {
        setLegacyTopInsetBehavior((on2) view, z);
    }

    public void setLegacyTopInsetBehavior(on2 config, boolean legacyTopInsetBehavior) {
        config.getClass();
        config.setLegacyTopInsetBehavior(legacyTopInsetBehavior);
    }

    public /* bridge */ void setSynchronousShadowStateUpdatesEnabled(View view, boolean z) {
        setSynchronousShadowStateUpdatesEnabled((on2) view, z);
    }

    public void setSynchronousShadowStateUpdatesEnabled(on2 config, boolean value) {
    }

    public /* bridge */ void setTitle(View view, String str) {
        setTitle((on2) view, str);
    }

    public void setTitle(on2 config, String title) {
        config.getClass();
        config.setTitle(title);
    }

    public /* bridge */ void setTitleColor(View view, Integer num) {
        setTitleColor((on2) view, num);
    }

    public void setTitleColor(on2 config, Integer titleColor) {
        config.getClass();
        if (titleColor != null) {
            config.setTitleColor(titleColor.intValue());
        }
    }

    public /* bridge */ void setTitleFontFamily(View view, String str) {
        setTitleFontFamily((on2) view, str);
    }

    public void setTitleFontFamily(on2 config, String titleFontFamily) {
        config.getClass();
        config.setTitleFontFamily(titleFontFamily);
    }

    public /* bridge */ void setTitleFontSize(View view, int i) {
        setTitleFontSize((on2) view, i);
    }

    public void setTitleFontSize(on2 config, int titleFontSize) {
        config.getClass();
        config.setTitleFontSize(titleFontSize);
    }

    public /* bridge */ void setTitleFontWeight(View view, String str) {
        setTitleFontWeight((on2) view, str);
    }

    public void setTitleFontWeight(on2 config, String titleFontWeight) {
        config.getClass();
        config.setTitleFontWeight(titleFontWeight);
    }

    public /* bridge */ void setTopInsetEnabled(View view, boolean z) {
        setTopInsetEnabled((on2) view, z);
    }

    public void setTopInsetEnabled(on2 config, boolean topInsetEnabled) {
        config.getClass();
    }

    public /* bridge */ void setTranslucent(View view, boolean z) {
        setTranslucent((on2) view, z);
    }

    public void setTranslucent(on2 config, boolean translucent) {
        config.getClass();
        config.setTranslucent(translucent);
    }

    public /* bridge */ void setUserInterfaceStyle(View view, String str) {
        setUserInterfaceStyle((on2) view, str);
    }

    public void setUserInterfaceStyle(on2 view, String value) {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(on2 view, ub2 props, mx2 stateWrapper) {
        view.getClass();
        view.setStateWrapper(stateWrapper);
        return super.updateState((ScreenStackHeaderConfigViewManager) view, props, stateWrapper);
    }
}
