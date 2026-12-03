package com.facebook.react.modules.deviceinfo;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.fbreact.specs.NativeDeviceInfoSpec;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.views.view.WindowUtilKt;
import defpackage.a21;
import defpackage.ci3;
import defpackage.di3;
import defpackage.ei3;
import defpackage.f73;
import defpackage.is1;
import defpackage.js1;
import defpackage.ks1;
import defpackage.m01;
import defpackage.mc3;
import defpackage.n60;
import defpackage.nj;
import defpackage.t92;
import defpackage.tc3;
import defpackage.tj1;
import defpackage.wh3;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001%B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u0019J\u000f\u0010\u001d\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/facebook/react/modules/deviceinfo/DeviceInfoModule;", "Lcom/facebook/fbreact/specs/NativeDeviceInfoSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Landroid/util/DisplayMetrics;", "displayMetrics", "Lcom/facebook/react/bridge/WritableMap;", "getPhysicalPixelsWritableMap", "(Landroid/util/DisplayMetrics;)Lcom/facebook/react/bridge/WritableMap;", "getWindowDisplayMetrics$ReactAndroid", "()Landroid/util/DisplayMetrics;", "getWindowDisplayMetrics", "getDisplayMetricsWritableMap$ReactAndroid", "()Lcom/facebook/react/bridge/WritableMap;", "getDisplayMetricsWritableMap", "", "", "", "getTypedExportedConstants", "()Ljava/util/Map;", "", "onHostResume", "()V", "onHostPause", "onHostDestroy", "emitUpdateDimensionsEvent", "invalidate", "", "fontScale", "F", "Lcom/facebook/react/bridge/ReadableMap;", "previousDisplayMetrics", "Lcom/facebook/react/bridge/ReadableMap;", "Companion", "n60", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
@t92(name = "DeviceInfo")
/* loaded from: classes.dex */
public final class DeviceInfoModule extends NativeDeviceInfoSpec implements LifecycleEventListener {
    public static final n60 Companion = new n60();
    public static final String NAME = "DeviceInfo";
    private float fontScale;
    private ReadableMap previousDisplayMetrics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.fontScale = reactApplicationContext.getResources().getConfiguration().fontScale;
        f73.H(reactApplicationContext);
        reactApplicationContext.addLifecycleEventListener(this);
    }

    private final WritableMap getPhysicalPixelsWritableMap(DisplayMetrics displayMetrics) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("width", displayMetrics.widthPixels);
        writableNativeMap.putInt("height", displayMetrics.heightPixels);
        writableNativeMap.putDouble("scale", displayMetrics.density);
        writableNativeMap.putDouble("fontScale", this.fontScale);
        writableNativeMap.putDouble("densityDpi", displayMetrics.densityDpi);
        return writableNativeMap;
    }

    public final void emitUpdateDimensionsEvent() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (!reactApplicationContext.hasActiveReactInstance()) {
            ReactSoftExceptionLogger.logSoftException("DeviceInfo", new ReactNoCrashSoftException("No active CatalystInstance, cannot emitUpdateDimensionsEvent"));
            return;
        }
        WritableMap displayMetricsWritableMap$ReactAndroid = getDisplayMetricsWritableMap$ReactAndroid();
        ReadableMap readableMap = this.previousDisplayMetrics;
        if (readableMap == null) {
            this.previousDisplayMetrics = displayMetricsWritableMap$ReactAndroid.copy();
        } else {
            if (a21.h(displayMetricsWritableMap$ReactAndroid, readableMap)) {
                return;
            }
            this.previousDisplayMetrics = displayMetricsWritableMap$ReactAndroid.copy();
            reactApplicationContext.emitDeviceEvent("didUpdateDimensions", displayMetricsWritableMap$ReactAndroid);
        }
    }

    public final WritableMap getDisplayMetricsWritableMap$ReactAndroid() {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("windowPhysicalPixels", getPhysicalPixelsWritableMap(getWindowDisplayMetrics$ReactAndroid()));
        writableNativeMap.putMap("screenPhysicalPixels", getPhysicalPixelsWritableMap(f73.D()));
        return writableNativeMap;
    }

    @Override // com.facebook.fbreact.specs.NativeDeviceInfoSpec
    public Map<String, Object> getTypedExportedConstants() {
        WritableMap displayMetricsWritableMap$ReactAndroid = getDisplayMetricsWritableMap$ReactAndroid();
        this.previousDisplayMetrics = displayMetricsWritableMap$ReactAndroid.copy();
        return tj1.n0(new Pair("Dimensions", displayMetricsWritableMap$ReactAndroid.toHashMap()), new Pair("isEdgeToEdge", Boolean.valueOf(WindowUtilKt.isEdgeToEdgeFeatureFlagOn())));
    }

    public final DisplayMetrics getWindowDisplayMetrics$ReactAndroid() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setTo(getReactApplicationContext().getResources().getDisplayMetrics());
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        if (currentActivity != null) {
            try {
                di3.a.getClass();
                ci3 ci3Var = ci3.a;
                ei3 ei3Var = ci3.b;
                ei3Var.getClass();
                int i = Build.VERSION.SDK_INT;
                nj njVar = (i >= 34 ? js1.v : i >= 30 ? is1.u : ks1.u).c(currentActivity, ei3Var.b).a;
                Rect rect = new Rect(njVar.a, njVar.b, njVar.c, njVar.d);
                if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
                    displayMetrics.widthPixels = rect.width();
                    displayMetrics.heightPixels = rect.height();
                    return displayMetrics;
                }
                View decorView = currentActivity.getWindow().getDecorView();
                WeakHashMap weakHashMap = tc3.a;
                wh3 a = mc3.a(decorView);
                if (a != null) {
                    m01 h = a.a.h(647);
                    h.getClass();
                    displayMetrics.widthPixels = rect.width() - (h.a + h.c);
                    displayMetrics.heightPixels = rect.height() - (h.b + h.d);
                }
            } catch (NoSuchMethodError e) {
                ReactSoftExceptionLogger.logSoftException("DeviceInfo", new ReactNoCrashSoftException("WindowMetrics API is unavailable; falling back to resource display metrics.", e));
                return displayMetrics;
            }
        }
        return displayMetrics;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        getReactApplicationContext().removeLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        Configuration configuration;
        Resources resources = getReactApplicationContext().getResources();
        Float valueOf = (resources == null || (configuration = resources.getConfiguration()) == null) ? null : Float.valueOf(configuration.fontScale);
        if (valueOf == null || a21.f(this.fontScale, valueOf)) {
            return;
        }
        this.fontScale = valueOf.floatValue();
        emitUpdateDimensionsEvent();
    }
}
