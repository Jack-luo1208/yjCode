package com.facebook.react.views.view;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import defpackage.ai3;
import defpackage.bq1;
import defpackage.f73;
import defpackage.gi3;
import defpackage.tc3;
import defpackage.uz1;
import defpackage.xh3;
import defpackage.yh3;
import defpackage.zh3;
import defpackage.zk2;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0006\u0010\n\u001a\u00020\f\u001a\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u0014\u0010\u0010\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0000\u001a\u0014\u0010\u0013\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0007H\u0000\u001a\u0016\u0010\u0015\u001a\u00020\f*\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0000\u001a\f\u0010\u0018\u001a\u00020\f*\u00020\u0011H\u0002\u001a\f\u0010\u0019\u001a\u00020\f*\u00020\u0011H\u0002\u001a\f\u0010\u001a\u001a\u00020\f*\u00020\u0011H\u0000\u001a\f\u0010\u001b\u001a\u00020\f*\u00020\u0011H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"LightNavigationBarColor", "", "getLightNavigationBarColor", "()I", "DarkNavigationBarColor", "getDarkNavigationBarColor", "value", "", "isEdgeToEdgeFeatureFlagOn", "()Z", "setEdgeToEdgeFeatureFlagOn", "(Z)V", "", "updateEdgeToEdgeFeatureFlag", "activity", "Landroid/app/Activity;", "setStatusBarTranslucency", "Landroid/view/Window;", "isTranslucent", "setStatusBarVisibility", "isHidden", "setStatusBarStyle", "style", "", "statusBarHide", "statusBarShow", "enableEdgeToEdge", "disableEdgeToEdge", "ReactAndroid"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WindowUtilKt {
    public static final /* synthetic */ int a = 0;
    private static boolean isEdgeToEdgeFeatureFlagOn;
    private static final int LightNavigationBarColor = Color.argb(230, 255, 255, 255);
    private static final int DarkNavigationBarColor = Color.argb(128, 27, 27, 27);

    public static final void disableEdgeToEdge(Window window) {
        window.getClass();
        zk2.G(window, true);
    }

    public static final void enableEdgeToEdge(Window window) {
        window.getClass();
        boolean z = false;
        zk2.G(window, false);
        uz1 uz1Var = new uz1(window.getDecorView());
        int i = Build.VERSION.SDK_INT;
        f73 ai3Var = i >= 35 ? new ai3(window, uz1Var) : i >= 30 ? new zh3(window, uz1Var) : i >= 26 ? new yh3(window, uz1Var) : new xh3(window, uz1Var);
        Context context = window.getContext();
        context.getClass();
        boolean F = bq1.F(context);
        window.setStatusBarColor(0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            window.setNavigationBarColor(0);
            TypedArray obtainStyledAttributes = window.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enforceNavigationBarContrast});
            obtainStyledAttributes.getClass();
            try {
                boolean z2 = obtainStyledAttributes.getBoolean(0, true);
                obtainStyledAttributes.recycle();
                window.setStatusBarContrastEnforced(false);
                window.setNavigationBarContrastEnforced(z2);
                if (z2) {
                    ai3Var.T(!F);
                }
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            if (i2 >= 26 && !F) {
                z = true;
            }
            window.setNavigationBarColor(z ? LightNavigationBarColor : DarkNavigationBarColor);
            ai3Var.T(z);
        }
        if (i2 >= 28) {
            window.getAttributes().layoutInDisplayCutoutMode = i2 >= 30 ? 3 : 1;
        }
    }

    public static final int getDarkNavigationBarColor() {
        return DarkNavigationBarColor;
    }

    public static final int getLightNavigationBarColor() {
        return LightNavigationBarColor;
    }

    public static final boolean isEdgeToEdgeFeatureFlagOn() {
        return isEdgeToEdgeFeatureFlagOn;
    }

    public static final void setEdgeToEdgeFeatureFlagOn() {
        isEdgeToEdgeFeatureFlagOn = true;
    }

    public static final void setEdgeToEdgeFeatureFlagOn(boolean z) {
        isEdgeToEdgeFeatureFlagOn = z;
    }

    public static final void setStatusBarStyle(Window window, String str) {
        WindowInsetsController insetsController;
        WindowInsetsController insetsController2;
        window.getClass();
        if (Build.VERSION.SDK_INT <= 30) {
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            window.getDecorView().setSystemUiVisibility("dark-content".equals(str) ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        } else {
            if ("dark-content".equals(str)) {
                insetsController2 = window.getInsetsController();
                if (insetsController2 != null) {
                    insetsController2.setSystemBarsAppearance(8, 8);
                    return;
                }
                return;
            }
            insetsController = window.getInsetsController();
            if (insetsController != null) {
                insetsController.setSystemBarsAppearance(0, 8);
            }
        }
    }

    public static final void setStatusBarTranslucency(Window window, boolean z) {
        window.getClass();
        if (z) {
            window.getDecorView().setOnApplyWindowInsetsListener(new gi3());
        } else {
            window.getDecorView().setOnApplyWindowInsetsListener(null);
        }
        View decorView = window.getDecorView();
        WeakHashMap weakHashMap = tc3.a;
        decorView.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets setStatusBarTranslucency$lambda$0(View view, WindowInsets windowInsets) {
        view.getClass();
        windowInsets.getClass();
        WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
        return onApplyWindowInsets.replaceSystemWindowInsets(onApplyWindowInsets.getSystemWindowInsetLeft(), 0, onApplyWindowInsets.getSystemWindowInsetRight(), onApplyWindowInsets.getSystemWindowInsetBottom());
    }

    public static final void setStatusBarVisibility(Window window, boolean z) {
        window.getClass();
        if (z) {
            statusBarHide(window);
        } else {
            statusBarShow(window);
        }
    }

    private static final void statusBarHide(Window window) {
        if (window.getDecorView().isAttachedToWindow()) {
            if (isEdgeToEdgeFeatureFlagOn) {
                uz1 uz1Var = new uz1(window.getDecorView());
                int i = Build.VERSION.SDK_INT;
                f73 ai3Var = i >= 35 ? new ai3(window, uz1Var) : i >= 30 ? new zh3(window, uz1Var) : i >= 26 ? new yh3(window, uz1Var) : new xh3(window, uz1Var);
                ai3Var.X();
                ai3Var.E(1);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                window.getAttributes().layoutInDisplayCutoutMode = 1;
                window.setDecorFitsSystemWindows(false);
            }
            window.addFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            window.clearFlags(2048);
        }
    }

    private static final void statusBarShow(Window window) {
        if (window.getDecorView().isAttachedToWindow()) {
            if (isEdgeToEdgeFeatureFlagOn) {
                uz1 uz1Var = new uz1(window.getDecorView());
                int i = Build.VERSION.SDK_INT;
                f73 ai3Var = i >= 35 ? new ai3(window, uz1Var) : i >= 30 ? new zh3(window, uz1Var) : i >= 26 ? new yh3(window, uz1Var) : new xh3(window, uz1Var);
                ai3Var.X();
                ai3Var.Y(1);
                return;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                window.getAttributes().layoutInDisplayCutoutMode = 0;
                window.setDecorFitsSystemWindows(true);
            }
            window.addFlags(2048);
            window.clearFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        }
    }

    /* JADX WARN: Finally extract failed */
    public static final void updateEdgeToEdgeFeatureFlag(Activity activity) {
        activity.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && activity.getApplicationInfo().targetSdkVersion >= 35) {
            if (i >= 36) {
                isEdgeToEdgeFeatureFlagOn = true;
            } else {
                TypedArray obtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{R.attr.windowOptOutEdgeToEdgeEnforcement});
                obtainStyledAttributes.getClass();
                try {
                    boolean z = !obtainStyledAttributes.getBoolean(0, false);
                    obtainStyledAttributes.recycle();
                    isEdgeToEdgeFeatureFlagOn = z;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
            }
        }
        if (isEdgeToEdgeFeatureFlagOn) {
            Window window = activity.getWindow();
            window.getClass();
            enableEdgeToEdge(window);
        }
    }
}
