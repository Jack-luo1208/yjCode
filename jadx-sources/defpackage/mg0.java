package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class mg0 extends LinearLayout {
    private final xa appContext;
    private final qq2 shadowNodeProxy;
    private final boolean shouldUseAndroidLayout;
    private mx2 stateWrapper;

    public mg0(Context context, xa xaVar) {
        super(context);
        this.appContext = xaVar;
        qq2 qq2Var = new qq2();
        new WeakReference(this);
        this.shadowNodeProxy = qq2Var;
    }

    public void clipToPaddingBox(Canvas canvas) {
        canvas.getClass();
        if (getClipToPadding()) {
            f00.o(this, canvas, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        clipToPaddingBox(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void forceLayout() {
        super.forceLayout();
        if (getShouldUseAndroidLayout() && isAttachedToWindow() && isLaidOut()) {
            post(new lg0(this, 1));
        }
    }

    public final xa getAppContext() {
        return this.appContext;
    }

    public final qq2 getShadowNodeProxy() {
        return this.shadowNodeProxy;
    }

    public boolean getShouldUseAndroidLayout() {
        return this.shouldUseAndroidLayout;
    }

    public final mx2 getStateWrapper() {
        return this.stateWrapper;
    }

    public final void measureAndLayout() {
        measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        layout(getLeft(), getTop(), getRight(), getBottom());
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (getShouldUseAndroidLayout()) {
            post(new lg0(this, 0));
        }
    }

    public final void setStateWrapper(mx2 mx2Var) {
        this.stateWrapper = mx2Var;
    }
}
