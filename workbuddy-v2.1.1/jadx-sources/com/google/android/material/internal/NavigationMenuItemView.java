package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.bb2;
import defpackage.jn0;
import defpackage.lm1;
import defpackage.m83;
import defpackage.tc3;
import defpackage.ui2;
import defpackage.vf1;
import defpackage.zm1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class NavigationMenuItemView extends jn0 implements zm1 {
    public static final int[] N = {R.attr.state_checked};
    public int C;
    public boolean D;
    public boolean E;
    public final boolean F;
    public final CheckedTextView G;
    public FrameLayout H;
    public lm1 I;
    public ColorStateList J;
    public boolean K;
    public Drawable L;
    public final bb2 M;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = true;
        bb2 bb2Var = new bb2(8, this);
        this.M = bb2Var;
        setOrientation(0);
        LayoutInflater.from(context).inflate(ai.workbuddy.mobile.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(ai.workbuddy.mobile.R.id.design_menu_item_text);
        this.G = checkedTextView;
        tc3.p(checkedTextView, bb2Var);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.H == null) {
                this.H = (FrameLayout) ((ViewStub) findViewById(ai.workbuddy.mobile.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.H.removeAllViews();
            this.H.addView(view);
        }
    }

    @Override // defpackage.zm1
    public final void c(lm1 lm1Var) {
        StateListDrawable stateListDrawable;
        this.I = lm1Var;
        int i = lm1Var.a;
        if (i > 0) {
            setId(i);
        }
        setVisibility(lm1Var.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(ai.workbuddy.mobile.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(N, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            setBackground(stateListDrawable);
        }
        setCheckable(lm1Var.isCheckable());
        setChecked(lm1Var.isChecked());
        setEnabled(lm1Var.isEnabled());
        setTitle(lm1Var.e);
        setIcon(lm1Var.getIcon());
        setActionView(lm1Var.getActionView());
        setContentDescription(lm1Var.q);
        m83.Z(this, lm1Var.r);
        lm1 lm1Var2 = this.I;
        CharSequence charSequence = lm1Var2.e;
        CheckedTextView checkedTextView = this.G;
        if (charSequence == null && lm1Var2.getIcon() == null && this.I.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                vf1 vf1Var = (vf1) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) vf1Var).width = -1;
                this.H.setLayoutParams(vf1Var);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.H;
        if (frameLayout2 != null) {
            vf1 vf1Var2 = (vf1) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) vf1Var2).width = -2;
            this.H.setLayoutParams(vf1Var2);
        }
    }

    @Override // defpackage.zm1
    public lm1 getItemData() {
        return this.I;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        lm1 lm1Var = this.I;
        if (lm1Var != null && lm1Var.isCheckable() && this.I.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, N);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.E != z) {
            this.E = z;
            this.M.h(this.G, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.G;
        checkedTextView.setChecked(z);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z && this.F) ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.K) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.J);
            }
            int i = this.C;
            drawable.setBounds(0, 0, i, i);
        } else if (this.D) {
            if (this.L == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = ui2.a;
                Drawable drawable2 = resources.getDrawable(ai.workbuddy.mobile.R.drawable.navigation_empty_icon, theme);
                this.L = drawable2;
                if (drawable2 != null) {
                    int i2 = this.C;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.L;
        }
        this.G.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.G.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.C = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.J = colorStateList;
        this.K = colorStateList != null;
        lm1 lm1Var = this.I;
        if (lm1Var != null) {
            setIcon(lm1Var.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.G.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.D = z;
    }

    public void setTextAppearance(int i) {
        this.G.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.G.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.G.setText(charSequence);
    }
}
