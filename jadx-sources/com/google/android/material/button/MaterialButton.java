package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import defpackage.a21;
import defpackage.a42;
import defpackage.bq1;
import defpackage.c8;
import defpackage.ej;
import defpackage.ek1;
import defpackage.f00;
import defpackage.fk1;
import defpackage.gk1;
import defpackage.gr2;
import defpackage.hk1;
import defpackage.i;
import defpackage.ij;
import defpackage.ik1;
import defpackage.jk1;
import defpackage.jx2;
import defpackage.lx2;
import defpackage.n20;
import defpackage.oc0;
import defpackage.ou2;
import defpackage.pa3;
import defpackage.pu2;
import defpackage.rj2;
import defpackage.st2;
import defpackage.uq2;
import defpackage.vq2;
import defpackage.w82;
import defpackage.ya;
import defpackage.zk1;
import defpackage.zk2;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class MaterialButton extends c8 implements Checkable, gr2 {
    public static final int[] M = {R.attr.state_checkable};
    public static final int[] N = {R.attr.state_checked};
    public static final fk1 O = new fk1();
    public int A;
    public int B;
    public LinearLayout.LayoutParams C;
    public boolean D;
    public int E;
    public boolean F;
    public int G;
    public lx2 H;
    public int I;
    public float J;
    public float K;
    public ou2 L;
    public final jk1 k;
    public final LinkedHashSet l;
    public gk1 m;
    public PorterDuff.Mode n;
    public ColorStateList o;
    public Drawable p;
    public String q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public float z;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(zk2.L(context, attributeSet, ai.workbuddy.mobile.R.attr.materialButtonStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Button, new int[]{ai.workbuddy.mobile.R.attr.materialSizeOverlay}), attributeSet, ai.workbuddy.mobile.R.attr.materialButtonStyle);
        this.l = new LinkedHashSet();
        this.v = false;
        this.w = false;
        this.y = -1;
        this.z = -1.0f;
        this.A = -1;
        this.B = -1;
        this.G = -1;
        Context context2 = getContext();
        TypedArray Y = pa3.Y(context2, attributeSet, a42.p, ai.workbuddy.mobile.R.attr.materialButtonStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.u = Y.getDimensionPixelSize(13, 0);
        int i = Y.getInt(16, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.n = a21.U(i, mode);
        this.o = f00.D(getContext(), Y, 15);
        this.p = f00.G(getContext(), Y, 11);
        this.x = Y.getInteger(12, 1);
        this.r = Y.getDimensionPixelSize(14, 0);
        jx2 b = jx2.b(context2, Y, 19);
        vq2 c = b != null ? b.c() : vq2.c(context2, attributeSet, ai.workbuddy.mobile.R.attr.materialButtonStyle, ai.workbuddy.mobile.R.style.Widget_MaterialComponents_Button).a();
        boolean z = Y.getBoolean(17, false);
        jk1 jk1Var = new jk1(this, c);
        this.k = jk1Var;
        jk1Var.f = Y.getDimensionPixelOffset(2, 0);
        jk1Var.g = Y.getDimensionPixelOffset(3, 0);
        jk1Var.h = Y.getDimensionPixelOffset(4, 0);
        jk1Var.i = Y.getDimensionPixelOffset(5, 0);
        if (Y.hasValue(9)) {
            int dimensionPixelSize = Y.getDimensionPixelSize(9, -1);
            jk1Var.j = dimensionPixelSize;
            float f = dimensionPixelSize;
            uq2 g = jk1Var.b.g();
            g.e = new i(f);
            g.f = new i(f);
            g.g = new i(f);
            g.h = new i(f);
            jk1Var.b = g.a();
            jk1Var.c = null;
            jk1Var.d();
            jk1Var.s = true;
        }
        jk1Var.k = Y.getDimensionPixelSize(22, 0);
        jk1Var.l = a21.U(Y.getInt(8, -1), mode);
        jk1Var.m = f00.D(getContext(), Y, 7);
        jk1Var.n = f00.D(getContext(), Y, 21);
        jk1Var.o = f00.D(getContext(), Y, 18);
        jk1Var.t = Y.getBoolean(6, false);
        jk1Var.w = Y.getDimensionPixelSize(10, 0);
        jk1Var.u = Y.getBoolean(23, true);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (Y.hasValue(0)) {
            jk1Var.r = true;
            setSupportBackgroundTintList(jk1Var.m);
            setSupportBackgroundTintMode(jk1Var.l);
        } else {
            jk1Var.c();
        }
        setPaddingRelative(paddingStart + jk1Var.f, paddingTop + jk1Var.h, paddingEnd + jk1Var.g, paddingBottom + jk1Var.i);
        setCheckedInternal(Y.getBoolean(1, false));
        if (b != null) {
            jk1Var.d = d();
            if (jk1Var.c != null) {
                jk1Var.d();
            }
            jk1Var.c = b;
            jk1Var.d();
        }
        setOpticalCenterEnabled(z);
        Y.recycle();
        setCompoundDrawablePadding(this.u);
        h(this.p != null);
    }

    public static /* synthetic */ void a(MaterialButton materialButton) {
        materialButton.E = materialButton.getOpticalCenterShift();
        materialButton.j();
        materialButton.invalidate();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.J;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        zk1 a;
        if (this.D && this.F && (a = this.k.a(false)) != null) {
            return (int) (a.i() * 0.11f);
        }
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            f = Math.max(f, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(f);
    }

    private void setCheckedInternal(boolean z) {
        jk1 jk1Var = this.k;
        if (jk1Var == null || !jk1Var.t || this.v == z) {
            return;
        }
        this.v = z;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z2 = this.v;
            if (!materialButtonToggleGroup.s) {
                materialButtonToggleGroup.f(getId(), z2);
            }
        }
        if (this.w) {
            return;
        }
        this.w = true;
        Iterator it = this.l.iterator();
        if (it.hasNext()) {
            throw st2.d(it);
        }
        this.w = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayedWidthIncrease(float f) {
        MaterialButton materialButton;
        MaterialButton materialButton2;
        if (this.J != f) {
            this.J = f;
            j();
            invalidate();
            if (getParent() instanceof ik1) {
                ik1 ik1Var = (ik1) getParent();
                int i = (int) this.J;
                int indexOfChild = ik1Var.indexOfChild(this);
                if (indexOfChild < 0) {
                    return;
                }
                int i2 = indexOfChild - 1;
                while (true) {
                    materialButton = null;
                    if (i2 < 0) {
                        materialButton2 = null;
                        break;
                    } else {
                        if (ik1Var.c(i2)) {
                            materialButton2 = (MaterialButton) ik1Var.getChildAt(i2);
                            break;
                        }
                        i2--;
                    }
                }
                int childCount = ik1Var.getChildCount();
                while (true) {
                    indexOfChild++;
                    if (indexOfChild >= childCount) {
                        break;
                    } else if (ik1Var.c(indexOfChild)) {
                        materialButton = (MaterialButton) ik1Var.getChildAt(indexOfChild);
                        break;
                    }
                }
                if (materialButton2 == null && materialButton == null) {
                    return;
                }
                if (materialButton2 == null) {
                    materialButton.setDisplayedWidthDecrease(i);
                }
                if (materialButton == null) {
                    materialButton2.setDisplayedWidthDecrease(i);
                }
                if (materialButton2 == null || materialButton == null) {
                    return;
                }
                materialButton2.setDisplayedWidthDecrease(i / 2);
                materialButton.setDisplayedWidthDecrease((i + 1) / 2);
            }
        }
    }

    public final pu2 d() {
        Context context = getContext();
        TypedValue j0 = pa3.j0(context, ai.workbuddy.mobile.R.attr.motionSpringFastSpatial);
        int[] iArr = a42.y;
        TypedArray obtainStyledAttributes = j0 == null ? context.obtainStyledAttributes(null, iArr, 0, ai.workbuddy.mobile.R.style.Motion_Material3_Spring_Standard_Fast_Spatial) : context.obtainStyledAttributes(j0.resourceId, iArr);
        pu2 pu2Var = new pu2();
        try {
            float f = obtainStyledAttributes.getFloat(1, Float.MIN_VALUE);
            if (f == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f2 = obtainStyledAttributes.getFloat(0, Float.MIN_VALUE);
            if (f2 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            pu2Var.b(f);
            pu2Var.a(f2);
            return pu2Var;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public final boolean e() {
        jk1 jk1Var = this.k;
        return (jk1Var == null || jk1Var.r) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0071, code lost:
    
        if (r1 == 2) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(boolean r9) {
        /*
            r8 = this;
            lx2 r0 = r8.H
            if (r0 != 0) goto L6
            goto L85
        L6:
            ou2 r0 = r8.L
            if (r0 != 0) goto L19
            ou2 r0 = new ou2
            fk1 r1 = com.google.android.material.button.MaterialButton.O
            r0.<init>(r8, r1)
            r8.L = r0
            pu2 r1 = r8.d()
            r0.m = r1
        L19:
            boolean r0 = r8.F
            if (r0 == 0) goto L85
            int r0 = r8.I
            lx2 r1 = r8.H
            int[] r2 = r8.getDrawableState()
            int[][] r3 = r1.c
            r4 = 0
            r5 = r4
        L29:
            int r6 = r1.a
            r7 = -1
            if (r5 >= r6) goto L3a
            r6 = r3[r5]
            boolean r6 = android.util.StateSet.stateSetMatches(r6, r2)
            if (r6 == 0) goto L37
            goto L3b
        L37:
            int r5 = r5 + 1
            goto L29
        L3a:
            r5 = r7
        L3b:
            if (r5 >= 0) goto L54
            int[] r2 = android.util.StateSet.WILD_CARD
            int[][] r3 = r1.c
            r5 = r4
        L42:
            int r6 = r1.a
            if (r5 >= r6) goto L53
            r6 = r3[r5]
            boolean r6 = android.util.StateSet.stateSetMatches(r6, r2)
            if (r6 == 0) goto L50
            r7 = r5
            goto L53
        L50:
            int r5 = r5 + 1
            goto L42
        L53:
            r5 = r7
        L54:
            if (r5 >= 0) goto L59
            uz1 r1 = r1.b
            goto L5d
        L59:
            uz1[] r1 = r1.d
            r1 = r1[r5]
        L5d:
            java.lang.Object r1 = r1.i
            kx2 r1 = (defpackage.kx2) r1
            int r2 = r8.getWidth()
            float r3 = r1.b
            int r1 = r1.a
            r5 = 1
            if (r1 != r5) goto L70
            float r1 = (float) r2
            float r3 = r3 * r1
        L6e:
            int r4 = (int) r3
            goto L74
        L70:
            r2 = 2
            if (r1 != r2) goto L74
            goto L6e
        L74:
            int r0 = java.lang.Math.min(r0, r4)
            ou2 r1 = r8.L
            float r0 = (float) r0
            r1.a(r0)
            if (r9 == 0) goto L85
            ou2 r8 = r8.L
            r8.d()
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButton.f(boolean):void");
    }

    public final void g() {
        int i = this.x;
        if (i == 1 || i == 2) {
            setCompoundDrawablesRelative(this.p, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.p, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.p, null, null);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.q)) {
            return this.q;
        }
        jk1 jk1Var = this.k;
        return ((jk1Var == null || !jk1Var.t) ? Button.class : CompoundButton.class).getName();
    }

    public int getAllowedWidthDecrease() {
        return this.G;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (e()) {
            return this.k.j;
        }
        return 0;
    }

    public pu2 getCornerSpringForce() {
        return this.k.d;
    }

    public Drawable getIcon() {
        return this.p;
    }

    public int getIconGravity() {
        return this.x;
    }

    public int getIconPadding() {
        return this.u;
    }

    public int getIconSize() {
        return this.r;
    }

    public ColorStateList getIconTint() {
        return this.o;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.n;
    }

    public int getInsetBottom() {
        return this.k.i;
    }

    public int getInsetTop() {
        return this.k.h;
    }

    public ColorStateList getRippleColor() {
        if (e()) {
            return this.k.o;
        }
        return null;
    }

    public vq2 getShapeAppearanceModel() {
        if (e()) {
            return this.k.b;
        }
        w82.r("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public jx2 getStateListShapeAppearanceModel() {
        if (e()) {
            return this.k.c;
        }
        w82.r("Attempted to get StateListShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (e()) {
            return this.k.n;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (e()) {
            return this.k.k;
        }
        return 0;
    }

    @Override // defpackage.c8
    public ColorStateList getSupportBackgroundTintList() {
        return e() ? this.k.m : super.getSupportBackgroundTintList();
    }

    @Override // defpackage.c8
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return e() ? this.k.l : super.getSupportBackgroundTintMode();
    }

    public final void h(boolean z) {
        Drawable drawable = this.p;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.p = mutate;
            mutate.setTintList(this.o);
            PorterDuff.Mode mode = this.n;
            if (mode != null) {
                this.p.setTintMode(mode);
            }
            int i = this.r;
            if (i == 0) {
                i = this.p.getIntrinsicWidth();
            }
            int i2 = this.r;
            if (i2 == 0) {
                i2 = this.p.getIntrinsicHeight();
            }
            Drawable drawable2 = this.p;
            int i3 = this.s;
            int i4 = this.t;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
            this.p.setVisible(true, z);
        }
        if (z) {
            g();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i5 = this.x;
        if (((i5 == 1 || i5 == 2) && drawable3 != this.p) || (((i5 == 3 || i5 == 4) && drawable5 != this.p) || ((i5 == 16 || i5 == 32) && drawable4 != this.p))) {
            g();
        }
    }

    public final void i(int i, int i2) {
        if (this.p == null || getLayout() == null) {
            return;
        }
        int i3 = this.x;
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.s = 0;
                if (i3 == 16) {
                    this.t = 0;
                    h(false);
                    return;
                }
                int i4 = this.r;
                if (i4 == 0) {
                    i4 = this.p.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - i4) - this.u) - getPaddingBottom()) / 2);
                if (this.t != max) {
                    this.t = max;
                    h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.t = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i5 = this.x;
        if (i5 == 1 || i5 == 3 || ((i5 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i5 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.s = 0;
            h(false);
            return;
        }
        int i6 = this.r;
        if (i6 == 0) {
            i6 = this.p.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i - getTextLayoutWidth()) - getPaddingEnd()) - i6) - this.u) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.x == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.s != textLayoutWidth) {
            this.s = textLayoutWidth;
            h(false);
        }
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.v;
    }

    public final void j() {
        int i = (int) (this.J - this.K);
        int i2 = (i / 2) + this.E;
        getLayoutParams().width = (int) (this.z + i);
        setPaddingRelative(this.A + i2, getPaddingTop(), (this.B + i) - i2, getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (e()) {
            n20.f0(this, this.k.a(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        jk1 jk1Var = this.k;
        if (jk1Var != null && jk1Var.t) {
            View.mergeDrawableStates(onCreateDrawableState, M);
        }
        if (this.v) {
            View.mergeDrawableStates(onCreateDrawableState, N);
        }
        return onCreateDrawableState;
    }

    @Override // defpackage.c8, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.v);
    }

    @Override // defpackage.c8, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        jk1 jk1Var = this.k;
        accessibilityNodeInfo.setCheckable(jk1Var != null && jk1Var.t);
        accessibilityNodeInfo.setChecked(this.v);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // defpackage.c8, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        i(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.y != i6) {
            this.y = i6;
            this.z = -1.0f;
        }
        if (this.z == -1.0f) {
            this.z = getMeasuredWidth();
            if (this.C == null && (getParent() instanceof ik1) && ((ik1) getParent()).getButtonSizeChange() != null) {
                this.C = (LinearLayout.LayoutParams) getLayoutParams();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.C);
                layoutParams.width = (int) this.z;
                setLayoutParams(layoutParams);
            }
        }
        boolean z2 = false;
        if (this.G == -1) {
            if (this.p == null) {
                i5 = 0;
            } else {
                int iconPadding = getIconPadding();
                int i7 = this.r;
                if (i7 == 0) {
                    i7 = this.p.getIntrinsicWidth();
                }
                i5 = iconPadding + i7;
            }
            this.G = (getMeasuredWidth() - getTextLayoutWidth()) - i5;
        }
        if (this.A == -1) {
            this.A = getPaddingStart();
        }
        if (this.B == -1) {
            this.B = getPaddingEnd();
        }
        if ((getParent() instanceof ik1) && ((ik1) getParent()).getOrientation() == 0) {
            z2 = true;
        }
        this.F = z2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof hk1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        hk1 hk1Var = (hk1) parcelable;
        super.onRestoreInstanceState(hk1Var.h);
        setChecked(hk1Var.j);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        hk1 hk1Var = new hk1(super.onSaveInstanceState());
        hk1Var.j = this.v;
        return hk1Var;
    }

    @Override // defpackage.c8, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (isEnabled() && this.k.u) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.p != null) {
            if (this.p.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.q = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!e()) {
            super.setBackgroundColor(i);
            return;
        }
        jk1 jk1Var = this.k;
        if (jk1Var.a(false) != null) {
            jk1Var.a(false).setTint(i);
        }
    }

    @Override // defpackage.c8, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!e()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        jk1 jk1Var = this.k;
        jk1Var.r = true;
        MaterialButton materialButton = jk1Var.a;
        materialButton.setSupportBackgroundTintList(jk1Var.m);
        materialButton.setSupportBackgroundTintMode(jk1Var.l);
        super.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.c8, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? bq1.v(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (e()) {
            this.k.t = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedInternal(z);
    }

    public void setCornerRadius(int i) {
        if (e()) {
            jk1 jk1Var = this.k;
            if (jk1Var.s && jk1Var.j == i) {
                return;
            }
            jk1Var.j = i;
            jk1Var.s = true;
            float f = i;
            uq2 g = jk1Var.b.g();
            g.e = new i(f);
            g.f = new i(f);
            g.g = new i(f);
            g.h = new i(f);
            jk1Var.b = g.a();
            jk1Var.c = null;
            jk1Var.d();
        }
    }

    public void setCornerRadiusResource(int i) {
        if (e()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCornerSpringForce(pu2 pu2Var) {
        jk1 jk1Var = this.k;
        jk1Var.d = pu2Var;
        if (jk1Var.c != null) {
            jk1Var.d();
        }
    }

    public void setDisplayedWidthDecrease(int i) {
        this.K = Math.min(i, this.G);
        j();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (e()) {
            this.k.a(false).n(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.p != drawable) {
            this.p = drawable;
            h(true);
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.x != i) {
            this.x = i;
            i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.u != i) {
            this.u = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? bq1.v(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            ya.i("iconSize cannot be less than 0");
        } else if (this.r != i) {
            this.r = i;
            h(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.o != colorStateList) {
            this.o = colorStateList;
            h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.n != mode) {
            this.n = mode;
            h(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(ij.r(getContext(), i));
    }

    public void setInsetBottom(int i) {
        jk1 jk1Var = this.k;
        jk1Var.b(jk1Var.h, i);
    }

    public void setInsetTop(int i) {
        jk1 jk1Var = this.k;
        jk1Var.b(i, jk1Var.i);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(gk1 gk1Var) {
        this.m = gk1Var;
    }

    public void setOpticalCenterEnabled(boolean z) {
        if (this.D != z) {
            this.D = z;
            int i = 0;
            jk1 jk1Var = this.k;
            if (z) {
                ej ejVar = new ej(8, this);
                jk1Var.e = ejVar;
                zk1 a = jk1Var.a(false);
                if (a != null) {
                    a.L = ejVar;
                }
            } else {
                jk1Var.e = null;
                zk1 a2 = jk1Var.a(false);
                if (a2 != null) {
                    a2.L = null;
                }
            }
            post(new ek1(i, this));
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        gk1 gk1Var = this.m;
        if (gk1Var != null) {
            ((MaterialButtonToggleGroup) ((oc0) gk1Var).i).invalidate();
        }
        super.setPressed(z);
        f(false);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (e()) {
            jk1 jk1Var = this.k;
            MaterialButton materialButton = jk1Var.a;
            if (jk1Var.o != colorStateList) {
                jk1Var.o = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(rj2.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (e()) {
            setRippleColor(ij.r(getContext(), i));
        }
    }

    @Override // defpackage.gr2
    public void setShapeAppearanceModel(vq2 vq2Var) {
        if (!e()) {
            w82.r("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
            return;
        }
        jk1 jk1Var = this.k;
        jk1Var.b = vq2Var;
        jk1Var.c = null;
        jk1Var.d();
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (e()) {
            jk1 jk1Var = this.k;
            jk1Var.q = z;
            jk1Var.e();
        }
    }

    public void setSizeChange(lx2 lx2Var) {
        if (this.H != lx2Var) {
            this.H = lx2Var;
            f(true);
        }
    }

    public void setStateListShapeAppearanceModel(jx2 jx2Var) {
        if (!e()) {
            w82.r("Attempted to set StateListShapeAppearanceModel on a MaterialButton which has an overwritten background.");
            return;
        }
        jk1 jk1Var = this.k;
        if (jk1Var.d == null && jx2Var.d()) {
            jk1Var.d = d();
            if (jk1Var.c != null) {
                jk1Var.d();
            }
        }
        jk1Var.c = jx2Var;
        jk1Var.d();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (e()) {
            jk1 jk1Var = this.k;
            if (jk1Var.n != colorStateList) {
                jk1Var.n = colorStateList;
                jk1Var.e();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (e()) {
            setStrokeColor(ij.r(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (e()) {
            jk1 jk1Var = this.k;
            if (jk1Var.k != i) {
                jk1Var.k = i;
                jk1Var.e();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (e()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // defpackage.c8
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!e()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        jk1 jk1Var = this.k;
        if (jk1Var.m != colorStateList) {
            jk1Var.m = colorStateList;
            if (jk1Var.a(false) != null) {
                jk1Var.a(false).setTintList(jk1Var.m);
            }
        }
    }

    @Override // defpackage.c8
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!e()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        jk1 jk1Var = this.k;
        if (jk1Var.l != mode) {
            jk1Var.l = mode;
            if (jk1Var.a(false) == null || jk1Var.l == null) {
                return;
            }
            jk1Var.a(false).setTintMode(jk1Var.l);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.k.u = z;
    }

    @Override // android.widget.TextView
    public void setWidth(int i) {
        this.z = -1.0f;
        super.setWidth(i);
    }

    public void setWidthChangeMax(int i) {
        if (this.I != i) {
            this.I = i;
            f(true);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.v);
    }
}
