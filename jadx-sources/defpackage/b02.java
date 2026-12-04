package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.swmansion.worklets.networking.WorkletsWebSocket;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class b02 extends FrameLayout {
    public Integer h;
    public boolean i;
    public boolean j;
    public double k;
    public ProgressBar l;

    private final void setColor(ProgressBar progressBar) {
        Drawable indeterminateDrawable = progressBar.isIndeterminate() ? progressBar.getIndeterminateDrawable() : progressBar.getProgressDrawable();
        if (indeterminateDrawable == null) {
            return;
        }
        Integer num = this.h;
        if (num != null) {
            indeterminateDrawable.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        } else {
            indeterminateDrawable.clearColorFilter();
        }
    }

    public final void a() {
        ProgressBar progressBar = this.l;
        if (progressBar == null) {
            w82.g("setStyle() not called");
            return;
        }
        progressBar.setIndeterminate(this.i);
        setColor(progressBar);
        progressBar.setProgress((int) (this.k * 1000.0d));
        progressBar.setVisibility(this.j ? 0 : 4);
    }

    public final boolean getAnimating$ReactAndroid() {
        return this.j;
    }

    public final Integer getColor$ReactAndroid() {
        return this.h;
    }

    public final boolean getIndeterminate$ReactAndroid() {
        return this.i;
    }

    public final double getProgress$ReactAndroid() {
        return this.k;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        accessibilityNodeInfo.getClass();
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(R.id.react_test_id);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    public final void setAnimating$ReactAndroid(boolean z) {
        this.j = z;
    }

    public final void setColor$ReactAndroid(Integer num) {
        this.h = num;
    }

    public final void setIndeterminate$ReactAndroid(boolean z) {
        this.i = z;
    }

    public final void setProgress$ReactAndroid(double d) {
        this.k = d;
    }

    public final void setStyle$ReactAndroid(String str) {
        ProgressBar progressBar;
        ReactProgressBarViewManager.Companion.getClass();
        int a = pa2.a(str);
        Context context = getContext();
        synchronized (ReactProgressBarViewManager.progressBarCtorLock) {
            progressBar = new ProgressBar(context, null, a);
        }
        progressBar.setMax(WorkletsWebSocket.CLOSE_NORMAL);
        this.l = progressBar;
        removeAllViews();
        addView(this.l, new ViewGroup.LayoutParams(-1, -1));
    }
}
