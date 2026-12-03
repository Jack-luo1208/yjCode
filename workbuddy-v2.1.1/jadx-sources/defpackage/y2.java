package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class y2 extends j9 implements c3 {
    public final /* synthetic */ b3 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(b3 b3Var, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.k = b3Var;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        m83.Z(this, getContentDescription());
        setOnTouchListener(new u2(this, this));
    }

    @Override // defpackage.c3
    public final boolean a() {
        return false;
    }

    @Override // defpackage.c3
    public final boolean e() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.k.n();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
