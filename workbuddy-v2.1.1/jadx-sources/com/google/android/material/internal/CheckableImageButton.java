package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import defpackage.bb2;
import defpackage.dp;
import defpackage.h9;
import defpackage.tc3;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class CheckableImageButton extends h9 implements Checkable {
    public static final int[] n = {R.attr.state_checked};
    public boolean k;
    public boolean l;
    public boolean m;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, ai.workbuddy.mobile.R.attr.imageButtonStyle);
        this.l = true;
        this.m = true;
        tc3.p(this, new bb2(4, this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.k;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        return this.k ? View.mergeDrawableStates(super.onCreateDrawableState(i + 1), n) : super.onCreateDrawableState(i);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof dp)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        dp dpVar = (dp) parcelable;
        super.onRestoreInstanceState(dpVar.h);
        setChecked(dpVar.j);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        dp dpVar = new dp(super.onSaveInstanceState());
        dpVar.j = this.k;
        return dpVar;
    }

    public void setCheckable(boolean z) {
        if (this.l != z) {
            this.l = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.l || this.k == z) {
            return;
        }
        this.k = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z) {
        this.m = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.m) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.k);
    }
}
