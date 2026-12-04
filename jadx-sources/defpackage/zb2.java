package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zb2 extends oz2 {
    public boolean d0;
    public Integer e0;
    public Integer f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb2(Context context) {
        super(context);
        context.getClass();
        this.d0 = true;
    }

    private final void setTrackColor(boolean z) {
        Integer num = this.f0;
        if (num == null && this.e0 == null) {
            return;
        }
        if (!z) {
            num = this.e0;
        }
        setTrackColor(num);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{i}), new ColorDrawable(i), null));
    }

    @Override // defpackage.oz2, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.d0 || isChecked() == z) {
            super.setChecked(isChecked());
            return;
        }
        this.d0 = false;
        super.setChecked(z);
        setTrackColor(z);
    }

    public final void setOn(boolean z) {
        if (isChecked() != z) {
            super.setChecked(z);
            setTrackColor(z);
        }
        this.d0 = true;
    }

    public final void setThumbColor(Integer num) {
        Drawable thumbDrawable = super.getThumbDrawable();
        thumbDrawable.getClass();
        if (num == null) {
            thumbDrawable.clearColorFilter();
        } else {
            thumbDrawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
        if (num == null || !(getBackground() instanceof RippleDrawable)) {
            return;
        }
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{num.intValue()});
        Drawable background = getBackground();
        background.getClass();
        ((RippleDrawable) background).setColor(colorStateList);
    }

    public final void setTrackColor(Integer num) {
        Drawable trackDrawable = super.getTrackDrawable();
        trackDrawable.getClass();
        if (num == null) {
            trackDrawable.clearColorFilter();
        } else {
            trackDrawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
    }

    public final void setTrackColorForFalse(Integer num) {
        if (a21.h(num, this.e0)) {
            return;
        }
        this.e0 = num;
        if (isChecked()) {
            return;
        }
        setTrackColor(this.e0);
    }

    public final void setTrackColorForTrue(Integer num) {
        if (a21.h(num, this.f0)) {
            return;
        }
        this.f0 = num;
        if (isChecked()) {
            setTrackColor(this.f0);
        }
    }
}
