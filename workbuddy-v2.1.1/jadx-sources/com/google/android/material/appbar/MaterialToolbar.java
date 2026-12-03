package com.google.android.material.appbar;

import ai.workbuddy.mobile.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import defpackage.a42;
import defpackage.f00;
import defpackage.hl1;
import defpackage.n20;
import defpackage.pa3;
import defpackage.zk1;
import defpackage.zk2;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {
    public static final ImageView.ScaleType[] j0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public Integer e0;
    public boolean f0;
    public boolean g0;
    public ImageView.ScaleType h0;
    public Boolean i0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(zk2.K(context, attributeSet, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar), attributeSet, 0);
        Context context2 = getContext();
        TypedArray Y = pa3.Y(context2, attributeSet, a42.B, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (Y.hasValue(2)) {
            setNavigationIconTint(Y.getColor(2, -1));
        }
        this.f0 = Y.getBoolean(4, false);
        this.g0 = Y.getBoolean(3, false);
        int i = Y.getInt(1, -1);
        if (i >= 0) {
            ImageView.ScaleType[] scaleTypeArr = j0;
            if (i < scaleTypeArr.length) {
                this.h0 = scaleTypeArr[i];
            }
        }
        if (Y.hasValue(0)) {
            this.i0 = Boolean.valueOf(Y.getBoolean(0, false));
        }
        Y.recycle();
        Drawable background = getBackground();
        ColorStateList valueOf = background == null ? ColorStateList.valueOf(0) : f00.E(background);
        if (valueOf != null) {
            zk1 zk1Var = new zk1();
            zk1Var.o(valueOf);
            zk1Var.l(context2);
            zk1Var.n(getElevation());
            setBackground(zk1Var);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.h0;
    }

    public Integer getNavigationIconTint() {
        return this.e0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof zk1) {
            n20.f0(this, (zk1) background);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        hl1 hl1Var = f00.l;
        int i5 = 0;
        ImageView imageView2 = null;
        if (this.f0 || this.g0) {
            ArrayList M = f00.M(this, getTitle());
            TextView textView = M.isEmpty() ? null : (TextView) Collections.min(M, hl1Var);
            ArrayList M2 = f00.M(this, getSubtitle());
            TextView textView2 = M2.isEmpty() ? null : (TextView) Collections.max(M2, hl1Var);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i6 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i7 = 0; i7 < getChildCount(); i7++) {
                    View childAt = getChildAt(i7);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i6 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i6 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f0 && textView != null) {
                    w(textView, pair);
                }
                if (this.g0 && textView2 != null) {
                    w(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i5 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i5);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
                i5++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.i0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.h0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof zk1) {
            ((zk1) background).n(f);
        }
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.i0;
        if (bool == null || bool.booleanValue() != z) {
            this.i0 = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.h0 != scaleType) {
            this.h0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.e0 != null) {
            drawable = drawable.mutate();
            drawable.setTint(this.e0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i) {
        this.e0 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.g0 != z) {
            this.g0 = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.f0 != z) {
            this.f0 = z;
            requestLayout();
        }
    }

    public final void w(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i += max;
            i2 -= max;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i, textView.getTop(), i2, textView.getBottom());
    }
}
