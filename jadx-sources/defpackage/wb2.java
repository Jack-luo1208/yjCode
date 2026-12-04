package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.runtime.ReactHostImpl;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class wb2 implements vb2 {
    public final SurfaceHandlerBinding a;
    public Context b;
    public final AtomicReference c;
    public final AtomicReference d;

    public wb2(Context context, String str, Bundle bundle) {
        context.getClass();
        str.getClass();
        SurfaceHandlerBinding surfaceHandlerBinding = new SurfaceHandlerBinding(str);
        this.a = surfaceHandlerBinding;
        this.b = context;
        NativeMap nativeMap = null;
        this.c = new AtomicReference(null);
        this.d = new AtomicReference(null);
        if (bundle != null) {
            Object fromBundle = Arguments.fromBundle(bundle);
            fromBundle.getClass();
            nativeMap = (NativeMap) fromBundle;
        }
        surfaceHandlerBinding.setProps(nativeMap);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        surfaceHandlerBinding.setLayoutConstraints(View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE), 0, 0, context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true), wu1.D(context), displayMetrics.density, ir0.d.enableFontScaleChangesUpdatingLayout() ? context.getResources().getConfiguration().fontScale : 1.0f);
    }

    public final ReactHostImpl a() {
        return (ReactHostImpl) this.d.get();
    }

    public final synchronized void b(int i, int i2, int i3, int i4) {
        SurfaceHandlerBinding surfaceHandlerBinding = this.a;
        Context context = this.b;
        context.getClass();
        surfaceHandlerBinding.setLayoutConstraints(i, i2, i3, i4, context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true), wu1.D(this.b), this.b.getResources().getDisplayMetrics().density, ir0.d.enableFontScaleChangesUpdatingLayout() ? this.b.getResources().getConfiguration().fontScale : 1.0f);
    }
}
