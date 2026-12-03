package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.material.chip.Chip;
import com.swmansion.worklets.networking.WorkletsWebSocket;
import defpackage.a23;
import defpackage.a42;
import defpackage.bq1;
import defpackage.c23;
import defpackage.e8;
import defpackage.f00;
import defpackage.gr2;
import defpackage.ij;
import defpackage.kp;
import defpackage.lp;
import defpackage.mg;
import defpackage.mo1;
import defpackage.mp;
import defpackage.n20;
import defpackage.np;
import defpackage.pa3;
import defpackage.rj2;
import defpackage.sk1;
import defpackage.t13;
import defpackage.tc3;
import defpackage.vq2;
import defpackage.w82;
import defpackage.xi;
import defpackage.zk2;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class Chip extends e8 implements gr2, Checkable {
    public static final Rect D = new Rect();
    public static final int[] E = {R.attr.state_selected};
    public static final int[] F = {R.attr.state_checkable};
    public final Rect A;
    public final RectF B;
    public final kp C;
    public np l;
    public InsetDrawable m;
    public RippleDrawable n;
    public View.OnClickListener o;
    public CompoundButton.OnCheckedChangeListener p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public CharSequence x;
    public final mp y;
    public boolean z;

    public Chip(Context context, AttributeSet attributeSet) {
        super(zk2.K(context, attributeSet, ai.workbuddy.mobile.R.attr.chipStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, ai.workbuddy.mobile.R.attr.chipStyle);
        int resourceId;
        int resourceId2;
        int resourceId3;
        this.A = new Rect();
        this.B = new RectF();
        this.C = new kp(0, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", AppStateModule.APP_STATE_BACKGROUND) != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                w82.t("Please set left drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                w82.t("Please set start drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                w82.t("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                w82.t("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                w82.t("Chip does not support multi-line text");
                throw null;
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        np npVar = new np(context2, attributeSet);
        Context context3 = npVar.v0;
        int[] iArr = a42.g;
        TypedArray Y = pa3.Y(context3, attributeSet, iArr, ai.workbuddy.mobile.R.attr.chipStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        npVar.V0 = Y.hasValue(37);
        Context context4 = npVar.v0;
        ColorStateList D2 = f00.D(context4, Y, 24);
        if (npVar.O != D2) {
            npVar.O = D2;
            npVar.onStateChange(npVar.getState());
        }
        ColorStateList D3 = f00.D(context4, Y, 11);
        if (npVar.P != D3) {
            npVar.P = D3;
            npVar.onStateChange(npVar.getState());
        }
        float dimension = Y.getDimension(19, 0.0f);
        if (npVar.Q != dimension) {
            npVar.Q = dimension;
            npVar.invalidateSelf();
            npVar.B();
        }
        if (Y.hasValue(12)) {
            npVar.H(Y.getDimension(12, 0.0f));
        }
        npVar.M(f00.D(context4, Y, 22));
        npVar.N(Y.getDimension(23, 0.0f));
        npVar.X(f00.D(context4, Y, 36));
        String text = Y.getText(5);
        text = text == null ? "" : text;
        boolean equals = TextUtils.equals(npVar.V, text);
        c23 c23Var = npVar.B0;
        if (!equals) {
            npVar.V = text;
            c23Var.e = true;
            npVar.invalidateSelf();
            npVar.B();
        }
        t13 t13Var = (!Y.hasValue(0) || (resourceId3 = Y.getResourceId(0, 0)) == 0) ? null : new t13(context4, resourceId3);
        t13Var.l = Y.getDimension(1, t13Var.l);
        c23Var.b(t13Var, context4);
        int i = Y.getInt(3, 0);
        if (i == 1) {
            npVar.S0 = TextUtils.TruncateAt.START;
        } else if (i == 2) {
            npVar.S0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i == 3) {
            npVar.S0 = TextUtils.TruncateAt.END;
        }
        npVar.L(Y.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            npVar.L(Y.getBoolean(15, false));
        }
        npVar.I(f00.G(context4, Y, 14));
        if (Y.hasValue(17)) {
            npVar.K(f00.D(context4, Y, 17));
        }
        npVar.J(Y.getDimension(16, -1.0f));
        npVar.U(Y.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            npVar.U(Y.getBoolean(26, false));
        }
        npVar.O(f00.G(context4, Y, 25));
        npVar.T(f00.D(context4, Y, 30));
        npVar.Q(Y.getDimension(28, 0.0f));
        npVar.D(Y.getBoolean(6, false));
        npVar.G(Y.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            npVar.G(Y.getBoolean(8, false));
        }
        npVar.E(f00.G(context4, Y, 7));
        if (Y.hasValue(9)) {
            npVar.F(f00.D(context4, Y, 9));
        }
        npVar.l0 = (!Y.hasValue(39) || (resourceId2 = Y.getResourceId(39, 0)) == 0) ? null : mo1.a(context4, resourceId2);
        npVar.m0 = (!Y.hasValue(33) || (resourceId = Y.getResourceId(33, 0)) == 0) ? null : mo1.a(context4, resourceId);
        float dimension2 = Y.getDimension(21, 0.0f);
        if (npVar.n0 != dimension2) {
            npVar.n0 = dimension2;
            npVar.invalidateSelf();
            npVar.B();
        }
        npVar.W(Y.getDimension(35, 0.0f));
        npVar.V(Y.getDimension(34, 0.0f));
        float dimension3 = Y.getDimension(41, 0.0f);
        if (npVar.q0 != dimension3) {
            npVar.q0 = dimension3;
            npVar.invalidateSelf();
            npVar.B();
        }
        float dimension4 = Y.getDimension(40, 0.0f);
        if (npVar.r0 != dimension4) {
            npVar.r0 = dimension4;
            npVar.invalidateSelf();
            npVar.B();
        }
        npVar.R(Y.getDimension(29, 0.0f));
        npVar.P(Y.getDimension(27, 0.0f));
        float dimension5 = Y.getDimension(13, 0.0f);
        if (npVar.u0 != dimension5) {
            npVar.u0 = dimension5;
            npVar.invalidateSelf();
            npVar.B();
        }
        npVar.U0 = Y.getDimensionPixelSize(4, Integer.MAX_VALUE);
        Y.recycle();
        pa3.b(context2, attributeSet, ai.workbuddy.mobile.R.attr.chipStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Chip_Action);
        pa3.e(context2, attributeSet, iArr, ai.workbuddy.mobile.R.attr.chipStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, ai.workbuddy.mobile.R.attr.chipStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Chip_Action);
        this.u = obtainStyledAttributes.getBoolean(32, false);
        TypedValue j0 = pa3.j0(context2, ai.workbuddy.mobile.R.attr.minTouchTargetSize);
        this.w = (int) Math.ceil(obtainStyledAttributes.getDimension(20, (int) ((j0 == null || j0.type != 5) ? context2.getResources().getDimension(ai.workbuddy.mobile.R.dimen.mtrl_min_touch_target_size) : j0.getDimension(context2.getResources().getDisplayMetrics()))));
        obtainStyledAttributes.recycle();
        setChipDrawable(npVar);
        npVar.n(getElevation());
        pa3.b(context2, attributeSet, ai.workbuddy.mobile.R.attr.chipStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Chip_Action);
        pa3.e(context2, attributeSet, iArr, ai.workbuddy.mobile.R.attr.chipStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, ai.workbuddy.mobile.R.attr.chipStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Chip_Action);
        boolean hasValue = obtainStyledAttributes2.hasValue(37);
        obtainStyledAttributes2.recycle();
        this.y = new mp(this, this);
        e();
        if (!hasValue) {
            setOutlineProvider(new lp(this));
        }
        setChecked(this.q);
        setText(npVar.V);
        setEllipsize(npVar.S0);
        h();
        if (!this.l.T0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.u) {
            setMinHeight(this.w);
        }
        this.v = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: jp
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = Chip.this.p;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.B;
        rectF.setEmpty();
        if (d() && this.o != null) {
            np npVar = this.l;
            Rect bounds = npVar.getBounds();
            rectF.setEmpty();
            if (npVar.a0()) {
                float f = npVar.u0 + npVar.t0 + npVar.f0 + npVar.s0 + npVar.r0;
                if (npVar.getLayoutDirection() == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.A;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private t13 getTextAppearance() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.B0.g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.s != z) {
            this.s = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.r != z) {
            this.r = z;
            refreshDrawableState();
        }
    }

    public final void c(int i) {
        this.w = i;
        if (!this.u) {
            InsetDrawable insetDrawable = this.m;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.m = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int max = Math.max(0, i - ((int) this.l.Q));
        int max2 = Math.max(0, i - this.l.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            InsetDrawable insetDrawable2 = this.m;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.m = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i2 = max2 > 0 ? max2 / 2 : 0;
        int i3 = max > 0 ? max / 2 : 0;
        if (this.m != null) {
            Rect rect = new Rect();
            this.m.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                f();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.m = new InsetDrawable((Drawable) this.l, i2, i3, i2, i3);
        f();
    }

    public final boolean d() {
        np npVar = this.l;
        if (npVar == null) {
            return false;
        }
        Drawable drawable = npVar.c0;
        if (drawable == null) {
            drawable = null;
        }
        return drawable != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return !this.z ? super.dispatchHoverEvent(motionEvent) : this.y.l(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.z) {
            return super.dispatchKeyEvent(keyEvent);
        }
        mp mpVar = this.y;
        if (!mpVar.m(keyEvent) || mpVar.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // defpackage.e8, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        np npVar = this.l;
        boolean z = false;
        int i = 0;
        z = false;
        if (npVar != null && np.A(npVar.c0)) {
            np npVar2 = this.l;
            ?? isEnabled = isEnabled();
            int i2 = isEnabled;
            if (this.t) {
                i2 = isEnabled + 1;
            }
            int i3 = i2;
            if (this.s) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.r) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            }
            if (this.t) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.s) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.r) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            z = npVar2.S(iArr);
        }
        if (z) {
            invalidate();
        }
    }

    public final void e() {
        np npVar;
        if (!d() || (npVar = this.l) == null || !npVar.b0 || this.o == null) {
            tc3.p(this, null);
            this.z = false;
        } else {
            tc3.p(this, this.y);
            this.z = true;
        }
    }

    public final void f() {
        this.n = new RippleDrawable(rj2.b(this.l.U), getBackgroundDrawable(), null);
        this.l.getClass();
        setBackground(this.n);
        g();
    }

    public final void g() {
        np npVar;
        if (TextUtils.isEmpty(getText()) || (npVar = this.l) == null) {
            return;
        }
        int x = (int) (npVar.x() + npVar.u0 + npVar.r0);
        np npVar2 = this.l;
        int w = (int) (npVar2.w() + npVar2.n0 + npVar2.q0);
        if (this.m != null) {
            Rect rect = new Rect();
            this.m.getPadding(rect);
            w += rect.left;
            x += rect.right;
        }
        setPaddingRelative(w, getPaddingTop(), x, getPaddingBottom());
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.x)) {
            return this.x;
        }
        np npVar = this.l;
        if (npVar == null || !npVar.h0) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.m;
        return insetDrawable == null ? this.l : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.j0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.k0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.P;
        }
        return null;
    }

    public float getChipCornerRadius() {
        np npVar = this.l;
        if (npVar != null) {
            return Math.max(0.0f, npVar.y());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.l;
    }

    public float getChipEndPadding() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.u0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        np npVar = this.l;
        if (npVar == null || (drawable = npVar.X) == null) {
            return null;
        }
        return drawable;
    }

    public float getChipIconSize() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.Z;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.Y;
        }
        return null;
    }

    public float getChipMinHeight() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.Q;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.n0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.S;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.T;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        np npVar = this.l;
        if (npVar == null || (drawable = npVar.c0) == null) {
            return null;
        }
        return drawable;
    }

    public CharSequence getCloseIconContentDescription() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.g0;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.t0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.f0;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.s0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.e0;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.S0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.z) {
            mp mpVar = this.y;
            if (mpVar.l == 1 || mpVar.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public mo1 getHideMotionSpec() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.m0;
        }
        return null;
    }

    public float getIconEndPadding() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.p0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.o0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.U;
        }
        return null;
    }

    public vq2 getShapeAppearanceModel() {
        return this.l.i.a;
    }

    public mo1 getShowMotionSpec() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.l0;
        }
        return null;
    }

    public float getTextEndPadding() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.r0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        np npVar = this.l;
        if (npVar != null) {
            return npVar.q0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        np npVar = this.l;
        if (npVar != null) {
            paint.drawableState = npVar.getState();
        }
        t13 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.d(getContext(), paint, this.C);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        n20.f0(this, this.l);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, E);
        }
        np npVar = this.l;
        if (npVar != null && npVar.h0) {
            View.mergeDrawableStates(onCreateDrawableState, F);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.z) {
            this.y.r(z, i, rect);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        np npVar = this.l;
        accessibilityNodeInfo.setCheckable(npVar != null && npVar.h0);
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), WorkletsWebSocket.CLOSE_PROTOCOL_ERROR) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.v != i) {
            this.v = i;
            g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L28;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L4a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L45
            goto L50
        L21:
            boolean r0 = r5.r
            if (r0 == 0) goto L50
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L51
        L2c:
            boolean r0 = r5.r
            if (r0 == 0) goto L45
            r5.playSoundEffect(r3)
            android.view.View$OnClickListener r0 = r5.o
            if (r0 == 0) goto L3a
            r0.onClick(r5)
        L3a:
            boolean r0 = r5.z
            if (r0 == 0) goto L43
            mp r0 = r5.y
            r0.x(r2, r2)
        L43:
            r0 = r2
            goto L46
        L45:
            r0 = r3
        L46:
            r5.setCloseIconPressed(r3)
            goto L51
        L4a:
            if (r1 == 0) goto L50
            r5.setCloseIconPressed(r2)
            goto L2a
        L50:
            r0 = r3
        L51:
            if (r0 != 0) goto L5b
            boolean r5 = super.onTouchEvent(r6)
            if (r5 == 0) goto L5a
            goto L5b
        L5a:
            return r3
        L5b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.x = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.n) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // defpackage.e8, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.n) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // defpackage.e8, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.D(z);
        }
    }

    public void setCheckableResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.D(npVar.v0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        np npVar = this.l;
        if (npVar == null) {
            this.q = z;
        } else if (npVar.h0) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.E(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.E(bq1.v(npVar.v0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.F(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.F(ij.r(npVar.v0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.G(npVar.v0.getResources().getBoolean(i));
        }
    }

    public void setCheckedIconVisible(boolean z) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.G(z);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        np npVar = this.l;
        if (npVar == null || npVar.P == colorStateList) {
            return;
        }
        npVar.P = colorStateList;
        npVar.onStateChange(npVar.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList r;
        np npVar = this.l;
        if (npVar == null || npVar.P == (r = ij.r(npVar.v0, i))) {
            return;
        }
        npVar.P = r;
        npVar.onStateChange(npVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.H(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.H(npVar.v0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(np npVar) {
        np npVar2 = this.l;
        if (npVar2 != npVar) {
            if (npVar2 != null) {
                npVar2.R0 = new WeakReference(null);
            }
            this.l = npVar;
            npVar.T0 = false;
            npVar.R0 = new WeakReference(this);
            c(this.w);
        }
    }

    public void setChipEndPadding(float f) {
        np npVar = this.l;
        if (npVar == null || npVar.u0 == f) {
            return;
        }
        npVar.u0 = f;
        npVar.invalidateSelf();
        npVar.B();
    }

    public void setChipEndPaddingResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            float dimension = npVar.v0.getResources().getDimension(i);
            if (npVar.u0 != dimension) {
                npVar.u0 = dimension;
                npVar.invalidateSelf();
                npVar.B();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.I(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.I(bq1.v(npVar.v0, i));
        }
    }

    public void setChipIconSize(float f) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.J(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.J(npVar.v0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.K(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.K(ij.r(npVar.v0, i));
        }
    }

    public void setChipIconVisible(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.L(npVar.v0.getResources().getBoolean(i));
        }
    }

    public void setChipIconVisible(boolean z) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.L(z);
        }
    }

    public void setChipMinHeight(float f) {
        np npVar = this.l;
        if (npVar == null || npVar.Q == f) {
            return;
        }
        npVar.Q = f;
        npVar.invalidateSelf();
        npVar.B();
    }

    public void setChipMinHeightResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            float dimension = npVar.v0.getResources().getDimension(i);
            if (npVar.Q != dimension) {
                npVar.Q = dimension;
                npVar.invalidateSelf();
                npVar.B();
            }
        }
    }

    public void setChipStartPadding(float f) {
        np npVar = this.l;
        if (npVar == null || npVar.n0 == f) {
            return;
        }
        npVar.n0 = f;
        npVar.invalidateSelf();
        npVar.B();
    }

    public void setChipStartPaddingResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            float dimension = npVar.v0.getResources().getDimension(i);
            if (npVar.n0 != dimension) {
                npVar.n0 = dimension;
                npVar.invalidateSelf();
                npVar.B();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.M(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.M(ij.r(npVar.v0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.N(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.N(npVar.v0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.O(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        np npVar = this.l;
        if (npVar == null || npVar.g0 == charSequence) {
            return;
        }
        String str = mg.b;
        mg mgVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? mg.e : mg.d;
        mgVar.getClass();
        xi xiVar = a23.a;
        npVar.g0 = mgVar.c(charSequence);
        npVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.P(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.P(npVar.v0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.O(bq1.v(npVar.v0, i));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.Q(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.Q(npVar.v0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.R(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.R(npVar.v0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.T(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.T(ij.r(npVar.v0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCloseIconVisible(boolean z) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.U(z);
        }
        e();
    }

    @Override // defpackage.e8, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            w82.t("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            w82.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // defpackage.e8, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            w82.t("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            w82.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            w82.t("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            w82.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            w82.t("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            w82.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            w82.t("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            w82.t("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            w82.t("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            w82.t("Please set right drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        np npVar = this.l;
        if (npVar != null) {
            npVar.n(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.l == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            w82.t("Text within a chip are not allowed to scroll.");
            return;
        }
        super.setEllipsize(truncateAt);
        np npVar = this.l;
        if (npVar != null) {
            npVar.S0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.u = z;
        c(this.w);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(mo1 mo1Var) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.m0 = mo1Var;
        }
    }

    public void setHideMotionSpecResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.m0 = mo1.a(npVar.v0, i);
        }
    }

    public void setIconEndPadding(float f) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.V(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.V(npVar.v0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.W(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.W(npVar.v0.getResources().getDimension(i));
        }
    }

    public void setInternalOnCheckedChangeListener(sk1 sk1Var) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.l == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
        } else {
            w82.t("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
        } else {
            w82.t("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        np npVar = this.l;
        if (npVar != null) {
            npVar.U0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
        } else {
            w82.t("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.p = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.o = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.X(colorStateList);
        }
        this.l.getClass();
        f();
    }

    public void setRippleColorResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.X(ij.r(npVar.v0, i));
            this.l.getClass();
            f();
        }
    }

    @Override // defpackage.gr2
    public void setShapeAppearanceModel(vq2 vq2Var) {
        this.l.setShapeAppearanceModel(vq2Var);
    }

    public void setShowMotionSpec(mo1 mo1Var) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.l0 = mo1Var;
        }
    }

    public void setShowMotionSpecResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.l0 = mo1.a(npVar.v0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (z) {
            super.setSingleLine(z);
        } else {
            w82.t("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        np npVar = this.l;
        if (npVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(npVar.T0 ? null : charSequence, bufferType);
        np npVar2 = this.l;
        if (npVar2 == null || TextUtils.equals(npVar2.V, charSequence)) {
            return;
        }
        npVar2.V = charSequence;
        npVar2.B0.e = true;
        npVar2.invalidateSelf();
        npVar2.B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        np npVar = this.l;
        if (npVar != null) {
            Context context = npVar.v0;
            npVar.B0.b(new t13(context, i), context);
        }
        h();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        np npVar = this.l;
        if (npVar != null) {
            Context context2 = npVar.v0;
            npVar.B0.b(new t13(context2, i), context2);
        }
        h();
    }

    public void setTextAppearance(t13 t13Var) {
        np npVar = this.l;
        if (npVar != null) {
            npVar.B0.b(t13Var, npVar.v0);
        }
        h();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        np npVar = this.l;
        if (npVar == null || npVar.r0 == f) {
            return;
        }
        npVar.r0 = f;
        npVar.invalidateSelf();
        npVar.B();
    }

    public void setTextEndPaddingResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            float dimension = npVar.v0.getResources().getDimension(i);
            if (npVar.r0 != dimension) {
                npVar.r0 = dimension;
                npVar.invalidateSelf();
                npVar.B();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        np npVar = this.l;
        if (npVar != null) {
            float applyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            c23 c23Var = npVar.B0;
            t13 t13Var = c23Var.g;
            if (t13Var != null) {
                t13Var.l = applyDimension;
                c23Var.a.setTextSize(applyDimension);
                npVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        np npVar = this.l;
        if (npVar == null || npVar.q0 == f) {
            return;
        }
        npVar.q0 = f;
        npVar.invalidateSelf();
        npVar.B();
    }

    public void setTextStartPaddingResource(int i) {
        np npVar = this.l;
        if (npVar != null) {
            float dimension = npVar.v0.getResources().getDimension(i);
            if (npVar.q0 != dimension) {
                npVar.q0 = dimension;
                npVar.invalidateSelf();
                npVar.B();
            }
        }
    }
}
