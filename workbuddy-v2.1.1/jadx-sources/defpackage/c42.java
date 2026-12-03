package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.view.View;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c42 extends ad2 {
    public Bitmap D;
    public boolean E;
    public Paint F;
    public PorterDuffXfermode G;
    public int H;

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        Paint paint = this.F;
        super.dispatchDraw(canvas);
        if (this.E) {
            View childAt = getChildAt(0);
            if (childAt != null) {
                childAt.setVisibility(0);
                Bitmap bitmap2 = this.D;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                if (childAt.getMeasuredWidth() <= 0 || childAt.getMeasuredHeight() <= 0) {
                    bitmap = null;
                } else {
                    bitmap = Bitmap.createBitmap(childAt.getMeasuredWidth(), childAt.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    childAt.draw(new Canvas(bitmap));
                }
                this.D = bitmap;
                childAt.setVisibility(4);
            }
            this.E = false;
        }
        if (this.D != null) {
            setLayerType(this.H, paint);
            paint.setXfermode(this.G);
            canvas.drawBitmap(this.D, 0.0f, 0.0f, paint);
            paint.setXfermode(null);
        }
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        View childAt;
        super.onDescendantInvalidated(view, view2);
        if (!this.E && (childAt = getChildAt(0)) != null && childAt.equals(view)) {
            this.E = true;
        }
        invalidate();
    }

    @Override // defpackage.ad2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            this.E = true;
        }
    }

    public void setRenderingMode(String str) {
        this.H = str.equals("software") ? 1 : 2;
    }
}
