package com.google.android.material.divider;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import defpackage.a42;
import defpackage.f00;
import defpackage.pa3;
import defpackage.zk1;
import defpackage.zk2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class MaterialDivider extends View {
    public final zk1 h;
    public int i;
    public int j;
    public int k;
    public int l;

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        super(zk2.K(context, attributeSet, R.attr.materialDividerStyle, R.style.Widget_MaterialComponents_MaterialDivider), attributeSet, R.attr.materialDividerStyle);
        Context context2 = getContext();
        this.h = new zk1();
        TypedArray Y = pa3.Y(context2, attributeSet, a42.v, R.attr.materialDividerStyle, R.style.Widget_MaterialComponents_MaterialDivider, new int[0]);
        this.i = Y.getDimensionPixelSize(3, getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.k = Y.getDimensionPixelOffset(2, 0);
        this.l = Y.getDimensionPixelOffset(1, 0);
        setDividerColor(f00.D(context2, Y, 0).getDefaultColor());
        Y.recycle();
    }

    public int getDividerColor() {
        return this.j;
    }

    public int getDividerInsetEnd() {
        return this.l;
    }

    public int getDividerInsetStart() {
        return this.k;
    }

    public int getDividerThickness() {
        return this.i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        int i;
        super.onDraw(canvas);
        boolean z = getLayoutDirection() == 1;
        int i2 = z ? this.l : this.k;
        if (z) {
            width = getWidth();
            i = this.k;
        } else {
            width = getWidth();
            i = this.l;
        }
        int i3 = width - i;
        int bottom = getBottom() - getTop();
        zk1 zk1Var = this.h;
        zk1Var.setBounds(i2, 0, i3, bottom);
        zk1Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.i;
            if (i3 > 0 && measuredHeight != i3) {
                measuredHeight = i3;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i) {
        if (this.j != i) {
            this.j = i;
            this.h.o(ColorStateList.valueOf(i));
            invalidate();
        }
    }

    public void setDividerColorResource(int i) {
        setDividerColor(getContext().getColor(i));
    }

    public void setDividerInsetEnd(int i) {
        this.l = i;
    }

    public void setDividerInsetEndResource(int i) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerInsetStart(int i) {
        this.k = i;
    }

    public void setDividerInsetStartResource(int i) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i));
    }

    public void setDividerThickness(int i) {
        if (this.i != i) {
            this.i = i;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i));
    }
}
