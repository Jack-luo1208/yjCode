package com.facebook.react.views.swiperefresh;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewGroupManager;
import defpackage.a21;
import defpackage.fd3;
import defpackage.n4;
import defpackage.nz2;
import defpackage.pd3;
import defpackage.qa2;
import defpackage.rk;
import defpackage.t92;
import defpackage.tj1;
import defpackage.v23;
import defpackage.ya;
import defpackage.yb2;
import defpackage.z90;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u0018\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u001e\u0010\u0011J\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u001fH\u0017¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u0011J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b)\u0010(J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*H\u0014¢\u0006\u0004\b+\u0010,R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/facebook/react/views/swiperefresh/SwipeRefreshLayoutManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lyb2;", "<init>", "()V", "Lv23;", "reactContext", "createViewInstance", "(Lv23;)Lyb2;", "", "getName", "()Ljava/lang/String;", "view", "", "value", "", "setEnabled", "(Lyb2;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "setColors", "(Lyb2;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setProgressBackgroundColor", "(Lyb2;Ljava/lang/Integer;)V", "setSize", "(Lyb2;I)V", "(Lyb2;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", "size", "(Lyb2;Lcom/facebook/react/bridge/Dynamic;)V", "setRefreshing", "", "setProgressViewOffset", "(Lyb2;F)V", "setNativeRefreshing", "addEventEmitters", "(Lv23;Lyb2;)V", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "Lfd3;", "getDelegate", "()Lfd3;", "delegate", "Lfd3;", "Companion", "nz2", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = SwipeRefreshLayoutManager.REACT_CLASS)
/* loaded from: classes.dex */
public class SwipeRefreshLayoutManager extends ViewGroupManager<yb2> implements pd3 {
    public static final nz2 Companion = new nz2();
    public static final String REACT_CLASS = "AndroidSwipeRefreshLayout";
    private final fd3 delegate;

    /* JADX WARN: Multi-variable type inference failed */
    public SwipeRefreshLayoutManager() {
        super(null, 1, 0 == true ? 1 : 0);
        this.delegate = new n4(this, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(v23 v23Var, yb2 yb2Var) {
        a21.x(v23Var).a(new z90(a21.D(yb2Var), yb2Var.getId(), 11));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(v23 reactContext, yb2 view) {
        reactContext.getClass();
        view.getClass();
        view.setOnRefreshListener(new rk(reactContext, view));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public yb2 createViewInstance(v23 reactContext) {
        reactContext.getClass();
        return new yb2(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public fd3 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(tj1.o0(new Pair("topRefresh", tj1.o0(new Pair("registrationName", "onRefresh")))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return tj1.o0(new Pair("SIZE", tj1.o0(new Pair("DEFAULT", 1), new Pair("LARGE", 0))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, defpackage.wx0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public /* bridge */ void setColors(View view, ReadableArray readableArray) {
        setColors((yb2) view, readableArray);
    }

    @qa2(customType = "ColorArray", name = "colors")
    public void setColors(yb2 view, ReadableArray value) {
        view.getClass();
        if (value == null) {
            view.setColorSchemeColors(new int[0]);
            return;
        }
        int size = value.size();
        int[] iArr = new int[size];
        int size2 = value.size();
        for (int i = 0; i < size2; i++) {
            if (value.getType(i) == ReadableType.Map) {
                ReadableMap map = value.getMap(i);
                Context context = view.getContext();
                context.getClass();
                iArr[i] = ColorPropConverter.getColor(map, context, 0);
            } else {
                iArr[i] = value.getInt(i);
            }
        }
        view.setColorSchemeColors(Arrays.copyOf(iArr, size));
    }

    public /* bridge */ void setEnabled(View view, boolean z) {
        setEnabled((yb2) view, z);
    }

    @qa2(defaultBoolean = true, name = "enabled")
    public void setEnabled(yb2 view, boolean value) {
        view.getClass();
        view.setEnabled(value);
    }

    public /* bridge */ void setNativeRefreshing(View view, boolean z) {
        setNativeRefreshing((yb2) view, z);
    }

    public void setNativeRefreshing(yb2 view, boolean value) {
        view.getClass();
        setRefreshing(view, value);
    }

    public /* bridge */ void setProgressBackgroundColor(View view, Integer num) {
        setProgressBackgroundColor((yb2) view, num);
    }

    @qa2(customType = "Color", name = "progressBackgroundColor")
    public void setProgressBackgroundColor(yb2 view, Integer value) {
        view.getClass();
        view.setProgressBackgroundColorSchemeColor(value != null ? value.intValue() : 0);
    }

    public /* bridge */ void setProgressViewOffset(View view, float f) {
        setProgressViewOffset((yb2) view, f);
    }

    @qa2(defaultFloat = 0.0f, name = "progressViewOffset")
    public void setProgressViewOffset(yb2 view, float value) {
        view.getClass();
        view.setProgressViewOffset(value);
    }

    public /* bridge */ void setRefreshing(View view, boolean z) {
        setRefreshing((yb2) view, z);
    }

    @qa2(name = "refreshing")
    public void setRefreshing(yb2 view, boolean value) {
        view.getClass();
        view.setRefreshing(value);
    }

    public /* bridge */ void setSize(View view, String str) {
        setSize((yb2) view, str);
    }

    public final void setSize(yb2 view, int value) {
        view.getClass();
        view.setSize(value);
    }

    @qa2(name = "size")
    public final void setSize(yb2 view, Dynamic size) {
        view.getClass();
        size.getClass();
        if (size.isNull()) {
            view.setSize(1);
            return;
        }
        if (size.getType() == ReadableType.Number) {
            view.setSize(size.asInt());
        } else if (size.getType() == ReadableType.String) {
            setSize(view, size.asString());
        } else {
            ya.i("Size must be 'default' or 'large'");
        }
    }

    public void setSize(yb2 view, String value) {
        view.getClass();
        if (value == null || value.equals("default")) {
            view.setSize(1);
        } else if (value.equals("large")) {
            view.setSize(0);
        } else {
            ya.i("Size must be 'default' or 'large', received: ".concat(value));
        }
    }
}
