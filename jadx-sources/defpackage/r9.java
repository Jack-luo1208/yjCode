package defpackage;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class r9 extends m9 {
    public final q9 l;
    public Drawable m;
    public ColorStateList n;
    public PorterDuff.Mode o;
    public boolean p;
    public boolean q;

    public r9(q9 q9Var) {
        super(q9Var);
        this.n = null;
        this.o = null;
        this.p = false;
        this.q = false;
        this.l = q9Var;
    }

    @Override // defpackage.m9
    public final void B(AttributeSet attributeSet, int i) {
        super.B(attributeSet, R.attr.seekBarStyle);
        q9 q9Var = this.l;
        Context context = q9Var.getContext();
        int[] iArr = b42.g;
        rz O = rz.O(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) O.j;
        tc3.o(q9Var, q9Var.getContext(), iArr, attributeSet, (TypedArray) O.j, R.attr.seekBarStyle, 0);
        Drawable E = O.E(0);
        if (E != null) {
            q9Var.setThumb(E);
        }
        Drawable D = O.D(1);
        Drawable drawable = this.m;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.m = D;
        if (D != null) {
            D.setCallback(q9Var);
            D.setLayoutDirection(q9Var.getLayoutDirection());
            if (D.isStateful()) {
                D.setState(q9Var.getDrawableState());
            }
            M();
        }
        q9Var.invalidate();
        if (typedArray.hasValue(3)) {
            this.o = s90.c(typedArray.getInt(3, -1), this.o);
            this.q = true;
        }
        if (typedArray.hasValue(2)) {
            this.n = O.C(2);
            this.p = true;
        }
        O.R();
        M();
    }

    public final void M() {
        Drawable drawable = this.m;
        if (drawable != null) {
            if (this.p || this.q) {
                Drawable mutate = drawable.mutate();
                this.m = mutate;
                if (this.p) {
                    mutate.setTintList(this.n);
                }
                if (this.q) {
                    this.m.setTintMode(this.o);
                }
                if (this.m.isStateful()) {
                    this.m.setState(this.l.getDrawableState());
                }
            }
        }
    }

    public final void N(Canvas canvas) {
        if (this.m != null) {
            int max = this.l.getMax();
            if (max > 1) {
                int intrinsicWidth = this.m.getIntrinsicWidth();
                int intrinsicHeight = this.m.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.m.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.m.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
