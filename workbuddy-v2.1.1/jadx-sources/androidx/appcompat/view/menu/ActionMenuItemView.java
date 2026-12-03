package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import defpackage.b42;
import defpackage.c3;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.lm1;
import defpackage.m83;
import defpackage.na;
import defpackage.u2;
import defpackage.v2;
import defpackage.zm1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ActionMenuItemView extends na implements zm1, View.OnClickListener, c3 {
    public lm1 o;
    public CharSequence p;
    public Drawable q;
    public gm1 r;
    public u2 s;
    public v2 t;
    public boolean u;
    public boolean v;
    public final int w;
    public int x;
    public final int y;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.u = i();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b42.c, 0, 0);
        this.w = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.y = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.x = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.c3
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.zm1
    public final void c(lm1 lm1Var) {
        this.o = lm1Var;
        setIcon(lm1Var.getIcon());
        setTitle(lm1Var.getTitleCondensed());
        setId(lm1Var.a);
        setVisibility(lm1Var.isVisible() ? 0 : 8);
        setEnabled(lm1Var.isEnabled());
        if (lm1Var.hasSubMenu() && this.s == null) {
            this.s = new u2(this);
        }
    }

    @Override // defpackage.c3
    public final boolean e() {
        return !TextUtils.isEmpty(getText()) && this.o.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.zm1
    public lm1 getItemData() {
        return this.o;
    }

    public final boolean i() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void j() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.p);
        if (this.q != null && ((this.o.y & 4) != 4 || (!this.u && !this.v))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.p : null);
        CharSequence charSequence = this.o.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.o.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.o.r;
        if (TextUtils.isEmpty(charSequence2)) {
            m83.Z(this, z3 ? null : this.o.e);
        } else {
            m83.Z(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gm1 gm1Var = this.r;
        if (gm1Var != null) {
            gm1Var.a(this.o);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.u = i();
        j();
    }

    @Override // defpackage.na, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i3 = this.x) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.w;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i2);
        }
        if (!isEmpty || this.q == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.q.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u2 u2Var;
        if (this.o.hasSubMenu() && (u2Var = this.s) != null && u2Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.v != z) {
            this.v = z;
            lm1 lm1Var = this.o;
            if (lm1Var != null) {
                hm1 hm1Var = lm1Var.n;
                hm1Var.k = true;
                hm1Var.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.q = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.y;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        j();
    }

    public void setItemInvoker(gm1 gm1Var) {
        this.r = gm1Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.x = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(v2 v2Var) {
        this.t = v2Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.p = charSequence;
        j();
    }
}
