package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.a23;
import defpackage.a42;
import defpackage.a5;
import defpackage.ba0;
import defpackage.bq1;
import defpackage.c6;
import defpackage.d40;
import defpackage.d9;
import defpackage.eh0;
import defpackage.ej;
import defpackage.ek1;
import defpackage.ex2;
import defpackage.f00;
import defpackage.f23;
import defpackage.g23;
import defpackage.gk2;
import defpackage.h23;
import defpackage.i;
import defpackage.i23;
import defpackage.id0;
import defpackage.ij;
import defpackage.ir0;
import defpackage.jd0;
import defpackage.lz;
import defpackage.mg;
import defpackage.mz;
import defpackage.n20;
import defpackage.na;
import defpackage.nb0;
import defpackage.ot;
import defpackage.p53;
import defpackage.pa3;
import defpackage.ps;
import defpackage.px2;
import defpackage.rz;
import defpackage.s90;
import defpackage.st2;
import defpackage.sx;
import defpackage.tc3;
import defpackage.uq2;
import defpackage.vq2;
import defpackage.w82;
import defpackage.wa2;
import defpackage.wi;
import defpackage.wz0;
import defpackage.xa0;
import defpackage.xi;
import defpackage.xj1;
import defpackage.xk1;
import defpackage.xz0;
import defpackage.ya;
import defpackage.zk1;
import defpackage.zk2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] K0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public boolean A;
    public int A0;
    public na B;
    public int B0;
    public ColorStateList C;
    public boolean C0;
    public int D;
    public final ps D0;
    public eh0 E;
    public boolean E0;
    public eh0 F;
    public boolean F0;
    public ColorStateList G;
    public ValueAnimator G0;
    public ColorStateList H;
    public boolean H0;
    public ColorStateList I;
    public boolean I0;
    public ColorStateList J;
    public boolean J0;
    public boolean K;
    public CharSequence L;
    public boolean M;
    public zk1 N;
    public zk1 O;
    public StateListDrawable P;
    public boolean Q;
    public zk1 R;
    public zk1 S;
    public vq2 T;
    public boolean U;
    public final int V;
    public int W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public final Rect g0;
    public final FrameLayout h;
    public final Rect h0;
    public final ex2 i;
    public final RectF i0;
    public final jd0 j;
    public Typeface j0;
    public final int k;
    public ColorDrawable k0;
    public EditText l;
    public int l0;
    public CharSequence m;
    public final LinkedHashSet m0;
    public int n;
    public ColorDrawable n0;
    public int o;
    public int o0;
    public int p;
    public Drawable p0;
    public int q;
    public ColorStateList q0;
    public final xz0 r;
    public ColorStateList r0;
    public boolean s;
    public int s0;
    public int t;
    public int t0;
    public boolean u;
    public int u0;
    public h23 v;
    public ColorStateList v0;
    public na w;
    public int w0;
    public int x;
    public int x0;
    public int y;
    public int y0;
    public CharSequence z;
    public int z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(zk2.K(context, attributeSet, ai.workbuddy.mobile.R.attr.textInputStyle, ai.workbuddy.mobile.R.style.Widget_Design_TextInputLayout), attributeSet, ai.workbuddy.mobile.R.attr.textInputStyle);
        this.n = -1;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = new xz0(this);
        this.v = new w82(18);
        this.g0 = new Rect();
        this.h0 = new Rect();
        this.i0 = new RectF();
        this.m0 = new LinkedHashSet();
        ps psVar = new ps(this);
        this.D0 = psVar;
        this.J0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.h = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = c6.a;
        psVar.X = linearInterpolator;
        psVar.l(false);
        psVar.W = linearInterpolator;
        psVar.l(false);
        psVar.s(8388659);
        rz Z = pa3.Z(context2, attributeSet, a42.L, ai.workbuddy.mobile.R.attr.textInputStyle, ai.workbuddy.mobile.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 50);
        ex2 ex2Var = new ex2(this, Z);
        this.i = ex2Var;
        TypedArray typedArray = (TypedArray) Z.j;
        this.K = typedArray.getBoolean(48, true);
        setHint(typedArray.getText(4));
        this.F0 = typedArray.getBoolean(47, true);
        this.E0 = typedArray.getBoolean(42, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.T = vq2.c(context2, attributeSet, ai.workbuddy.mobile.R.attr.textInputStyle, ai.workbuddy.mobile.R.style.Widget_Design_TextInputLayout).a();
        this.V = context2.getResources().getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.a0 = typedArray.getDimensionPixelOffset(9, 0);
        this.k = getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.m3_multiline_hint_filled_text_extra_space);
        this.c0 = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.d0 = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.b0 = this.c0;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        uq2 g = this.T.g();
        if (dimension >= 0.0f) {
            g.e = new i(dimension);
        }
        if (dimension2 >= 0.0f) {
            g.f = new i(dimension2);
        }
        if (dimension3 >= 0.0f) {
            g.g = new i(dimension3);
        }
        if (dimension4 >= 0.0f) {
            g.h = new i(dimension4);
        }
        this.T = g.a();
        ColorStateList C = f00.C(context2, Z, 7);
        if (C != null) {
            int defaultColor = C.getDefaultColor();
            this.w0 = defaultColor;
            this.f0 = defaultColor;
            if (C.isStateful()) {
                this.x0 = C.getColorForState(new int[]{-16842910}, -1);
                this.y0 = C.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.z0 = C.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.y0 = this.w0;
                ColorStateList r = ij.r(context2, ai.workbuddy.mobile.R.color.mtrl_filled_background_color);
                this.x0 = r.getColorForState(new int[]{-16842910}, -1);
                this.z0 = r.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f0 = 0;
            this.w0 = 0;
            this.x0 = 0;
            this.y0 = 0;
            this.z0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList C2 = Z.C(1);
            this.r0 = C2;
            this.q0 = C2;
        }
        ColorStateList C3 = f00.C(context2, Z, 14);
        this.u0 = typedArray.getColor(14, 0);
        this.s0 = context2.getColor(ai.workbuddy.mobile.R.color.mtrl_textinput_default_box_stroke_color);
        this.A0 = context2.getColor(ai.workbuddy.mobile.R.color.mtrl_textinput_disabled_color);
        this.t0 = context2.getColor(ai.workbuddy.mobile.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (C3 != null) {
            setBoxStrokeColorStateList(C3);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(f00.C(context2, Z, 15));
        }
        if (typedArray.getResourceId(50, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(50, 0));
        }
        this.I = Z.C(24);
        this.J = Z.C(25);
        int resourceId = typedArray.getResourceId(40, 0);
        CharSequence text = typedArray.getText(35);
        int i = typedArray.getInt(34, 1);
        boolean z = typedArray.getBoolean(36, false);
        int resourceId2 = typedArray.getResourceId(45, 0);
        boolean z2 = typedArray.getBoolean(44, false);
        CharSequence text2 = typedArray.getText(43);
        int resourceId3 = typedArray.getResourceId(58, 0);
        CharSequence text3 = typedArray.getText(57);
        boolean z3 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.y = typedArray.getResourceId(22, 0);
        this.x = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i);
        setCounterOverflowTextAppearance(this.x);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.y);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(41)) {
            setErrorTextColor(Z.C(41));
        }
        if (typedArray.hasValue(46)) {
            setHelperTextColor(Z.C(46));
        }
        if (typedArray.hasValue(51)) {
            setHintTextColor(Z.C(51));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(Z.C(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(Z.C(21));
        }
        if (typedArray.hasValue(59)) {
            setPlaceholderTextColor(Z.C(59));
        }
        jd0 jd0Var = new jd0(this, Z);
        this.j = jd0Var;
        boolean z4 = typedArray.getBoolean(0, true);
        setHintMaxLines(typedArray.getInt(49, 1));
        Z.R();
        setImportantForAccessibility(2);
        if (Build.VERSION.SDK_INT >= 26) {
            setImportantForAutofill(1);
        }
        frameLayout.addView(ex2Var);
        frameLayout.addView(jd0Var);
        addView(frameLayout);
        setEnabled(z4);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.l;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.N;
        }
        int q = ij.q(this.l, ai.workbuddy.mobile.R.attr.colorControlHighlight);
        int i = this.W;
        int[][] iArr = K0;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            zk1 zk1Var = this.N;
            int i2 = this.f0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{ij.B(q, i2, 0.1f), i2}), zk1Var, zk1Var);
        }
        Context context = getContext();
        zk1 zk1Var2 = this.N;
        TypedValue n0 = pa3.n0(context, ai.workbuddy.mobile.R.attr.colorSurface, "TextInputLayout");
        int i3 = n0.resourceId;
        int color = i3 != 0 ? context.getColor(i3) : n0.data;
        zk1 zk1Var3 = new zk1(zk1Var2.i.a);
        int B = ij.B(q, color, 0.1f);
        zk1Var3.o(new ColorStateList(iArr, new int[]{B, 0}));
        zk1Var3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{B, color});
        zk1 zk1Var4 = new zk1(zk1Var2.i.a);
        zk1Var4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, zk1Var3, zk1Var4), zk1Var2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.P == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.P = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.P.addState(new int[0], h(false));
        }
        return this.P;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.O == null) {
            this.O = h(true);
        }
        return this.O;
    }

    public static void m(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                m((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.l != null) {
            ya.i("We already have an EditText, can only have one");
            return;
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.l = editText;
        int i = this.n;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.p);
        }
        int i2 = this.o;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.q);
        }
        this.Q = false;
        k();
        setTextInputAccessibilityDelegate(new g23(this));
        Typeface typeface = this.l.getTypeface();
        ps psVar = this.D0;
        boolean t = psVar.t(typeface);
        boolean z = psVar.z(typeface);
        if (t || z) {
            psVar.l(false);
        }
        psVar.y(this.l.getTextSize());
        float letterSpacing = this.l.getLetterSpacing();
        if (psVar.h0 != letterSpacing) {
            psVar.h0 = letterSpacing;
            psVar.l(false);
        }
        int gravity = this.l.getGravity();
        psVar.s((gravity & (-113)) | 48);
        psVar.x(gravity);
        this.B0 = editText.getMinimumHeight();
        this.l.addTextChangedListener(new f23(this, editText));
        if (this.q0 == null) {
            this.q0 = this.l.getHintTextColors();
        }
        if (this.K) {
            if (TextUtils.isEmpty(this.L)) {
                CharSequence hint = this.l.getHint();
                this.m = hint;
                setHint(hint);
                this.l.setHint((CharSequence) null);
            }
            this.M = true;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            r();
        }
        if (this.w != null) {
            p(this.l.getText());
        }
        t();
        this.r.b();
        this.i.bringToFront();
        jd0 jd0Var = this.j;
        jd0Var.bringToFront();
        Iterator it = this.m0.iterator();
        while (it.hasNext()) {
            ((id0) it.next()).a(this);
        }
        jd0Var.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        w(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.L)) {
            return;
        }
        this.L = charSequence;
        this.D0.B(charSequence);
        if (this.C0) {
            return;
        }
        l();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.A == z) {
            return;
        }
        na naVar = this.B;
        if (!z) {
            if (naVar != null) {
                naVar.setVisibility(8);
            }
            this.B = null;
        } else if (naVar != null) {
            this.h.addView(naVar);
            this.B.setVisibility(0);
        }
        this.A = z;
    }

    public final void a() {
        if (this.l == null || this.W != 1) {
            return;
        }
        if (getHintMaxLines() != 1) {
            EditText editText = this.l;
            editText.setPaddingRelative(editText.getPaddingStart(), (int) (this.D0.g() + this.k), this.l.getPaddingEnd(), getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        } else if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
            EditText editText2 = this.l;
            editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.material_filled_edittext_font_2_0_padding_top), this.l.getPaddingEnd(), getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (f00.S(getContext())) {
            EditText editText3 = this.l;
            editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.material_filled_edittext_font_1_3_padding_top), this.l.getPaddingEnd(), getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.h;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        v();
        setEditText((EditText) view);
    }

    public final void b(float f) {
        ps psVar = this.D0;
        if (psVar.b == f) {
            return;
        }
        if (this.G0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.G0 = valueAnimator;
            valueAnimator.setInterpolator(ij.W(getContext(), ai.workbuddy.mobile.R.attr.motionEasingEmphasizedInterpolator, c6.b));
            this.G0.setDuration(ij.V(getContext(), ai.workbuddy.mobile.R.attr.motionDurationMedium4, 167));
            this.G0.addUpdateListener(new wi(3, this));
        }
        this.G0.setFloatValues(psVar.b, f);
        this.G0.start();
    }

    public final void c() {
        int i;
        int i2;
        zk1 zk1Var = this.N;
        if (zk1Var == null) {
            return;
        }
        vq2 vq2Var = zk1Var.i.a;
        vq2 vq2Var2 = this.T;
        if (vq2Var != vq2Var2) {
            zk1Var.setShapeAppearanceModel(vq2Var2);
        }
        if (this.W == 2 && (i = this.b0) > -1 && (i2 = this.e0) != 0) {
            zk1 zk1Var2 = this.N;
            zk1Var2.i.k = i;
            zk1Var2.invalidateSelf();
            ColorStateList valueOf = ColorStateList.valueOf(i2);
            xk1 xk1Var = zk1Var2.i;
            if (xk1Var.e != valueOf) {
                xk1Var.e = valueOf;
                zk1Var2.onStateChange(zk1Var2.getState());
            }
        }
        int i3 = this.f0;
        if (this.W == 1) {
            i3 = ot.c(this.f0, ij.p(getContext(), ai.workbuddy.mobile.R.attr.colorSurface, 0));
        }
        this.f0 = i3;
        this.N.o(ColorStateList.valueOf(i3));
        zk1 zk1Var3 = this.R;
        if (zk1Var3 != null && this.S != null) {
            if (this.b0 > -1 && this.e0 != 0) {
                zk1Var3.o(this.l.isFocused() ? ColorStateList.valueOf(this.s0) : ColorStateList.valueOf(this.e0));
                this.S.o(ColorStateList.valueOf(this.e0));
            }
            invalidate();
        }
        u();
    }

    public final Rect d(Rect rect) {
        if (this.l == null) {
            throw new IllegalStateException();
        }
        boolean z = getLayoutDirection() == 1;
        int i = rect.bottom;
        Rect rect2 = this.h0;
        rect2.bottom = i;
        int i2 = this.W;
        if (i2 == 1) {
            rect2.left = i(rect.left, z);
            rect2.top = rect.top + this.a0;
            rect2.right = j(rect.right, z);
            return rect2;
        }
        int i3 = rect.left;
        if (i2 != 2) {
            rect2.left = i(i3, z);
            rect2.top = getPaddingTop();
            rect2.right = j(rect.right, z);
            return rect2;
        }
        rect2.left = this.l.getPaddingLeft() + i3;
        rect2.top = rect.top - e();
        rect2.right = rect.right - this.l.getPaddingRight();
        return rect2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.l;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.m != null) {
            boolean z = this.M;
            this.M = false;
            CharSequence hint = editText.getHint();
            this.l.setHint(this.m);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.l.setHint(hint);
                this.M = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.h;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure newChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.l) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.I0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.I0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        zk1 zk1Var;
        super.draw(canvas);
        boolean z = this.K;
        ps psVar = this.D0;
        if (z) {
            psVar.f(canvas);
        }
        if (this.S == null || (zk1Var = this.R) == null) {
            return;
        }
        zk1Var.draw(canvas);
        if (this.l.isFocused()) {
            Rect bounds = this.S.getBounds();
            Rect bounds2 = this.R.getBounds();
            float f = psVar.b;
            int centerX = bounds2.centerX();
            bounds.left = c6.c(centerX, bounds2.left, f);
            bounds.right = c6.c(centerX, bounds2.right, f);
            this.S.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void drawableStateChanged() {
        /*
            r4 = this;
            boolean r0 = r4.H0
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r4.H0 = r0
            super.drawableStateChanged()
            int[] r1 = r4.getDrawableState()
            r2 = 0
            ps r3 = r4.D0
            if (r3 == 0) goto L2f
            r3.S = r1
            android.content.res.ColorStateList r1 = r3.p
            if (r1 == 0) goto L20
            boolean r1 = r1.isStateful()
            if (r1 != 0) goto L2a
        L20:
            android.content.res.ColorStateList r1 = r3.o
            if (r1 == 0) goto L2f
            boolean r1 = r1.isStateful()
            if (r1 == 0) goto L2f
        L2a:
            r3.l(r2)
            r1 = r0
            goto L30
        L2f:
            r1 = r2
        L30:
            android.widget.EditText r3 = r4.l
            if (r3 == 0) goto L45
            boolean r3 = r4.isLaidOut()
            if (r3 == 0) goto L41
            boolean r3 = r4.isEnabled()
            if (r3 == 0) goto L41
            goto L42
        L41:
            r0 = r2
        L42:
            r4.w(r0, r2)
        L45:
            r4.t()
            r4.z()
            if (r1 == 0) goto L50
            r4.invalidate()
        L50:
            r4.H0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.drawableStateChanged():void");
    }

    public final int e() {
        if (this.K) {
            int i = this.W;
            ps psVar = this.D0;
            if (i == 0) {
                return (int) psVar.g();
            }
            if (i == 2) {
                if (getHintMaxLines() == 1) {
                    return (int) (psVar.g() / 2.0f);
                }
                float g = psVar.g();
                TextPaint textPaint = psVar.V;
                textPaint.setTextSize(psVar.n);
                textPaint.setTypeface(psVar.x);
                textPaint.setLetterSpacing(psVar.g0);
                return Math.max(0, (int) (g - ((-textPaint.ascent()) / 2.0f)));
            }
        }
        return 0;
    }

    public final eh0 f() {
        eh0 eh0Var = new eh0();
        eh0Var.j = ij.V(getContext(), ai.workbuddy.mobile.R.attr.motionDurationShort2, 87);
        eh0Var.k = ij.W(getContext(), ai.workbuddy.mobile.R.attr.motionEasingLinearInterpolator, c6.a);
        return eh0Var;
    }

    public final boolean g() {
        return this.K && !TextUtils.isEmpty(this.L) && (this.N instanceof mz);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.l;
        if (editText == null) {
            return super.getBaseline();
        }
        return e() + getPaddingTop() + editText.getBaseline();
    }

    public zk1 getBoxBackground() {
        int i = this.W;
        if (i == 1 || i == 2) {
            return this.N;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f0;
    }

    public int getBoxBackgroundMode() {
        return this.W;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.a0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        int layoutDirection = getLayoutDirection();
        vq2 vq2Var = this.T;
        RectF rectF = this.i0;
        return layoutDirection == 1 ? vq2Var.h.a(rectF) : vq2Var.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        int layoutDirection = getLayoutDirection();
        vq2 vq2Var = this.T;
        RectF rectF = this.i0;
        return layoutDirection == 1 ? vq2Var.g.a(rectF) : vq2Var.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        int layoutDirection = getLayoutDirection();
        vq2 vq2Var = this.T;
        RectF rectF = this.i0;
        return layoutDirection == 1 ? vq2Var.e.a(rectF) : vq2Var.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        int layoutDirection = getLayoutDirection();
        vq2 vq2Var = this.T;
        RectF rectF = this.i0;
        return layoutDirection == 1 ? vq2Var.f.a(rectF) : vq2Var.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.u0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.v0;
    }

    public int getBoxStrokeWidth() {
        return this.c0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.d0;
    }

    public int getCounterMaxLength() {
        return this.t;
    }

    public CharSequence getCounterOverflowDescription() {
        na naVar;
        if (this.s && this.u && (naVar = this.w) != null) {
            return naVar.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.H;
    }

    public ColorStateList getCounterTextColor() {
        return this.G;
    }

    public ColorStateList getCursorColor() {
        return this.I;
    }

    public ColorStateList getCursorErrorColor() {
        return this.J;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.q0;
    }

    public EditText getEditText() {
        return this.l;
    }

    public CharSequence getEndIconContentDescription() {
        return this.j.n.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.j.n.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.j.t;
    }

    public int getEndIconMode() {
        return this.j.p;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.j.u;
    }

    public CheckableImageButton getEndIconView() {
        return this.j.n;
    }

    public CharSequence getError() {
        xz0 xz0Var = this.r;
        if (xz0Var.q) {
            return xz0Var.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.r.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.r.s;
    }

    public int getErrorCurrentTextColors() {
        na naVar = this.r.r;
        if (naVar != null) {
            return naVar.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.j.j.getDrawable();
    }

    public CharSequence getHelperText() {
        xz0 xz0Var = this.r;
        if (xz0Var.x) {
            return xz0Var.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        na naVar = this.r.y;
        if (naVar != null) {
            return naVar.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.K) {
            return this.L;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.D0.g();
    }

    public final int getHintCurrentCollapsedTextColor() {
        ps psVar = this.D0;
        return psVar.h(psVar.p);
    }

    public int getHintMaxLines() {
        return this.D0.o0;
    }

    public ColorStateList getHintTextColor() {
        return this.r0;
    }

    public h23 getLengthCounter() {
        return this.v;
    }

    public int getMaxEms() {
        return this.o;
    }

    public int getMaxWidth() {
        return this.q;
    }

    public int getMinEms() {
        return this.n;
    }

    public int getMinWidth() {
        return this.p;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.j.n.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.j.n.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.A) {
            return this.z;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.D;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.C;
    }

    public CharSequence getPrefixText() {
        return this.i.j;
    }

    public ColorStateList getPrefixTextColor() {
        return this.i.i.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.i.i;
    }

    public vq2 getShapeAppearanceModel() {
        return this.T;
    }

    public CharSequence getStartIconContentDescription() {
        return this.i.k.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.i.k.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.i.n;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.i.o;
    }

    public CharSequence getSuffixText() {
        return this.j.w;
    }

    public ColorStateList getSuffixTextColor() {
        return this.j.x.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.j.x;
    }

    public Typeface getTypeface() {
        return this.j0;
    }

    public final zk1 h(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.l;
        float popupElevation = editText instanceof xj1 ? ((xj1) editText).getPopupElevation() : getResources().getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        gk2 gk2Var = new gk2();
        gk2 gk2Var2 = new gk2();
        gk2 gk2Var3 = new gk2();
        gk2 gk2Var4 = new gk2();
        int i = 0;
        nb0 nb0Var = new nb0(i);
        nb0 nb0Var2 = new nb0(i);
        nb0 nb0Var3 = new nb0(i);
        nb0 nb0Var4 = new nb0(i);
        i iVar = new i(f);
        i iVar2 = new i(f);
        i iVar3 = new i(dimensionPixelOffset);
        i iVar4 = new i(dimensionPixelOffset);
        vq2 vq2Var = new vq2();
        vq2Var.a = gk2Var;
        vq2Var.b = gk2Var2;
        vq2Var.c = gk2Var3;
        vq2Var.d = gk2Var4;
        vq2Var.e = iVar;
        vq2Var.f = iVar2;
        vq2Var.g = iVar4;
        vq2Var.h = iVar3;
        vq2Var.i = nb0Var;
        vq2Var.j = nb0Var2;
        vq2Var.k = nb0Var3;
        vq2Var.l = nb0Var4;
        EditText editText2 = this.l;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof xj1 ? ((xj1) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = zk1.M;
            TypedValue n0 = pa3.n0(context, ai.workbuddy.mobile.R.attr.colorSurface, zk1.class.getSimpleName());
            int i2 = n0.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i2 != 0 ? context.getColor(i2) : n0.data);
        }
        zk1 zk1Var = new zk1();
        zk1Var.l(context);
        zk1Var.o(dropDownBackgroundTintList);
        zk1Var.n(popupElevation);
        zk1Var.setShapeAppearanceModel(vq2Var);
        xk1 xk1Var = zk1Var.i;
        if (xk1Var.h == null) {
            xk1Var.h = new Rect();
        }
        zk1Var.i.h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        zk1Var.invalidateSelf();
        return zk1Var;
    }

    public final int i(int i, boolean z) {
        return ((z || getPrefixText() == null) ? (!z || getSuffixText() == null) ? this.l.getCompoundPaddingLeft() : this.j.c() : this.i.a()) + i;
    }

    public final int j(int i, boolean z) {
        return i - ((z || getSuffixText() == null) ? (!z || getPrefixText() == null) ? this.l.getCompoundPaddingRight() : this.i.a() : this.j.c());
    }

    public final void k() {
        int i = this.W;
        if (i == 0) {
            this.N = null;
            this.R = null;
            this.S = null;
        } else if (i == 1) {
            this.N = new zk1(this.T);
            this.R = new zk1();
            this.S = new zk1();
        } else {
            if (i != 2) {
                ya.i(st2.m(new StringBuilder(), this.W, " is illegal; only @BoxBackgroundMode constants are supported."));
                return;
            }
            if (!this.K || (this.N instanceof mz)) {
                this.N = new zk1(this.T);
            } else {
                vq2 vq2Var = this.T;
                int i2 = mz.P;
                if (vq2Var == null) {
                    vq2Var = new vq2();
                }
                lz lzVar = new lz(vq2Var, new RectF());
                mz mzVar = new mz(lzVar);
                mzVar.O = lzVar;
                this.N = mzVar;
            }
            this.R = null;
            this.S = null;
        }
        u();
        z();
        if (this.W == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.a0 = getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (f00.S(getContext())) {
                this.a0 = getResources().getDimensionPixelSize(ai.workbuddy.mobile.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        a();
        if (this.W != 0) {
            v();
        }
        EditText editText = this.l;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.W;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.l():void");
    }

    public final void n(na naVar, int i) {
        try {
            naVar.setTextAppearance(i);
            if (naVar.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        naVar.setTextAppearance(ai.workbuddy.mobile.R.style.TextAppearance_AppCompat_Caption);
        naVar.setTextColor(getContext().getColor(ai.workbuddy.mobile.R.color.design_error));
    }

    public final boolean o() {
        xz0 xz0Var = this.r;
        return (xz0Var.o != 1 || xz0Var.r == null || TextUtils.isEmpty(xz0Var.p)) ? false : true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.D0.k(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int max;
        jd0 jd0Var = this.j;
        jd0Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.J0 = false;
        if (this.l != null && this.l.getMeasuredHeight() < (max = Math.max(jd0Var.getMeasuredHeight(), this.i.getMeasuredHeight()))) {
            this.l.setMinimumHeight(max);
            z = true;
        }
        boolean s = s();
        if (z || s) {
            this.l.post(new ek1(21, this));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float i5;
        int i6;
        int compoundPaddingTop;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.l;
        if (editText != null) {
            Rect rect = this.g0;
            d40.a(this, editText, rect);
            zk1 zk1Var = this.R;
            if (zk1Var != null) {
                int i7 = rect.bottom;
                zk1Var.setBounds(rect.left, i7 - this.c0, rect.right, i7);
            }
            zk1 zk1Var2 = this.S;
            if (zk1Var2 != null) {
                int i8 = rect.bottom;
                zk1Var2.setBounds(rect.left, i8 - this.d0, rect.right, i8);
            }
            if (this.K) {
                float textSize = this.l.getTextSize();
                ps psVar = this.D0;
                psVar.y(textSize);
                TextPaint textPaint = psVar.V;
                int gravity = this.l.getGravity();
                psVar.s((gravity & (-113)) | 48);
                psVar.x(gravity);
                Rect d = d(rect);
                psVar.o(d.left, d.top, d.right, d.bottom);
                if (this.l == null) {
                    throw new IllegalStateException();
                }
                if (getHintMaxLines() == 1) {
                    textPaint.setTextSize(psVar.m);
                    textPaint.setTypeface(psVar.A);
                    textPaint.setLetterSpacing(psVar.h0);
                    i5 = -textPaint.ascent();
                } else {
                    i5 = psVar.i() * psVar.q;
                }
                int compoundPaddingLeft = this.l.getCompoundPaddingLeft() + rect.left;
                Rect rect2 = this.h0;
                rect2.left = compoundPaddingLeft;
                if (this.W != 1 || this.l.getMinLines() > 1) {
                    if (this.W != 0 || getHintMaxLines() == 1) {
                        i6 = 0;
                    } else {
                        textPaint.setTextSize(psVar.m);
                        textPaint.setTypeface(psVar.A);
                        textPaint.setLetterSpacing(psVar.h0);
                        i6 = (int) ((-textPaint.ascent()) / 2.0f);
                    }
                    compoundPaddingTop = (this.l.getCompoundPaddingTop() + rect.top) - i6;
                } else {
                    compoundPaddingTop = (int) (rect.centerY() - (i5 / 2.0f));
                }
                rect2.top = compoundPaddingTop;
                rect2.right = rect.right - this.l.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.W != 1 || this.l.getMinLines() > 1) ? rect.bottom - this.l.getCompoundPaddingBottom() : (int) (rect2.top + i5);
                rect2.bottom = compoundPaddingBottom;
                psVar.u(true, rect2.left, rect2.top, rect2.right, compoundPaddingBottom);
                psVar.l(false);
                if (!g() || this.C0) {
                    return;
                }
                l();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        EditText editText;
        super.onMeasure(i, i2);
        boolean z = this.J0;
        jd0 jd0Var = this.j;
        if (!z) {
            jd0Var.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.J0 = true;
        }
        if (this.B != null && (editText = this.l) != null) {
            this.B.setGravity(editText.getGravity());
            this.B.setPadding(this.l.getCompoundPaddingLeft(), this.l.getCompoundPaddingTop(), this.l.getCompoundPaddingRight(), this.l.getCompoundPaddingBottom());
        }
        jd0Var.m();
        if (getHintMaxLines() == 1) {
            return;
        }
        int measuredWidth = (this.l.getMeasuredWidth() - this.l.getCompoundPaddingLeft()) - this.l.getCompoundPaddingRight();
        ps psVar = this.D0;
        TextPaint textPaint = psVar.V;
        textPaint.setTextSize(psVar.n);
        textPaint.setTypeface(psVar.x);
        textPaint.setLetterSpacing(psVar.g0);
        float f2 = measuredWidth;
        psVar.t0 = psVar.e(psVar.p0, textPaint, psVar.H, (psVar.n / psVar.m) * f2, psVar.J).getHeight();
        textPaint.setTextSize(psVar.m);
        textPaint.setTypeface(psVar.A);
        textPaint.setLetterSpacing(psVar.h0);
        psVar.u0 = psVar.e(psVar.o0, textPaint, psVar.H, f2, psVar.J).getHeight();
        EditText editText2 = this.l;
        Rect rect = this.g0;
        d40.a(this, editText2, rect);
        Rect d = d(rect);
        psVar.o(d.left, d.top, d.right, d.bottom);
        v();
        a();
        if (this.l == null) {
            return;
        }
        int i3 = psVar.u0;
        if (i3 != -1) {
            f = i3;
        } else {
            TextPaint textPaint2 = psVar.V;
            textPaint2.setTextSize(psVar.m);
            textPaint2.setTypeface(psVar.A);
            textPaint2.setLetterSpacing(psVar.h0);
            f = -textPaint2.ascent();
        }
        if (this.z != null) {
            TextPaint textPaint3 = new TextPaint(129);
            textPaint3.set(this.B.getPaint());
            textPaint3.setTextSize(this.B.getTextSize());
            textPaint3.setTypeface(this.B.getTypeface());
            textPaint3.setLetterSpacing(this.B.getLetterSpacing());
            px2 px2Var = new px2(this.z, textPaint3, measuredWidth);
            px2Var.k = getLayoutDirection() == 1;
            px2Var.j = true;
            float lineSpacingExtra = this.B.getLineSpacingExtra();
            float lineSpacingMultiplier = this.B.getLineSpacingMultiplier();
            px2Var.g = lineSpacingExtra;
            px2Var.h = lineSpacingMultiplier;
            px2Var.m = new ej(14, this);
            r3 = (this.W == 1 ? psVar.g() + this.a0 + this.k : 0.0f) + px2Var.a().getHeight();
        }
        float max = Math.max(f, r3);
        if (this.l.getMeasuredHeight() < max) {
            this.l.setMinimumHeight(Math.round(max));
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof i23)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i23 i23Var = (i23) parcelable;
        super.onRestoreInstanceState(i23Var.h);
        setError(i23Var.j);
        if (i23Var.k) {
            post(new a5(23, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.U) {
            sx sxVar = this.T.e;
            RectF rectF = this.i0;
            float a = sxVar.a(rectF);
            float a2 = this.T.f.a(rectF);
            float a3 = this.T.h.a(rectF);
            float a4 = this.T.g.a(rectF);
            vq2 vq2Var = this.T;
            ir0 ir0Var = vq2Var.a;
            ir0 ir0Var2 = vq2Var.b;
            ir0 ir0Var3 = vq2Var.d;
            ir0 ir0Var4 = vq2Var.c;
            nb0 nb0Var = new nb0(0);
            nb0 nb0Var2 = new nb0(0);
            nb0 nb0Var3 = new nb0(0);
            nb0 nb0Var4 = new nb0(0);
            i iVar = new i(a2);
            i iVar2 = new i(a);
            i iVar3 = new i(a4);
            i iVar4 = new i(a3);
            vq2 vq2Var2 = new vq2();
            vq2Var2.a = ir0Var2;
            vq2Var2.b = ir0Var;
            vq2Var2.c = ir0Var3;
            vq2Var2.d = ir0Var4;
            vq2Var2.e = iVar;
            vq2Var2.f = iVar2;
            vq2Var2.g = iVar4;
            vq2Var2.h = iVar3;
            vq2Var2.i = nb0Var;
            vq2Var2.j = nb0Var2;
            vq2Var2.k = nb0Var3;
            vq2Var2.l = nb0Var4;
            this.U = z;
            setShapeAppearanceModel(vq2Var2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        i23 i23Var = new i23(super.onSaveInstanceState());
        if (o()) {
            i23Var.j = getError();
        }
        jd0 jd0Var = this.j;
        i23Var.k = jd0Var.p != 0 && jd0Var.n.k;
        return i23Var;
    }

    public final void p(Editable editable) {
        ((w82) this.v).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.u;
        int i = this.t;
        if (i == -1) {
            this.w.setText(String.valueOf(length));
            this.w.setContentDescription(null);
            this.u = false;
        } else {
            this.u = length > i;
            Context context = getContext();
            this.w.setContentDescription(context.getString(this.u ? ai.workbuddy.mobile.R.string.character_counter_overflowed_content_description : ai.workbuddy.mobile.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.t)));
            if (z != this.u) {
                q();
            }
            String str = mg.b;
            mg mgVar = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? mg.e : mg.d;
            na naVar = this.w;
            String string = getContext().getString(ai.workbuddy.mobile.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.t));
            mgVar.getClass();
            xi xiVar = a23.a;
            naVar.setText(string != null ? mgVar.c(string).toString() : null);
        }
        if (this.l == null || z == this.u) {
            return;
        }
        w(false, false);
        z();
        t();
    }

    public final void q() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        na naVar = this.w;
        if (naVar != null) {
            n(naVar, this.u ? this.x : this.y);
            if (!this.u && (colorStateList2 = this.G) != null) {
                this.w.setTextColor(colorStateList2);
            }
            if (!this.u || (colorStateList = this.H) == null) {
                return;
            }
            this.w.setTextColor(colorStateList);
        }
    }

    public final void r() {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.I;
        if (colorStateList2 == null) {
            Context context = getContext();
            TypedValue j0 = pa3.j0(context, ai.workbuddy.mobile.R.attr.colorControlActivated);
            if (j0 != null) {
                int i = j0.resourceId;
                if (i != 0) {
                    colorStateList2 = ij.r(context, i);
                } else {
                    int i2 = j0.data;
                    if (i2 != 0) {
                        colorStateList2 = ColorStateList.valueOf(i2);
                    }
                }
            }
            colorStateList2 = null;
        }
        EditText editText = this.l;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable == null) {
                return;
            }
            textCursorDrawable2 = this.l.getTextCursorDrawable();
            Drawable mutate = textCursorDrawable2.mutate();
            if ((o() || (this.w != null && this.u)) && (colorStateList = this.J) != null) {
                colorStateList2 = colorStateList;
            }
            mutate.setTintList(colorStateList2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.s():boolean");
    }

    public void setBoxBackgroundColor(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.w0 = i;
            this.y0 = i;
            this.z0 = i;
            c();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(getContext().getColor(i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.w0 = defaultColor;
        this.f0 = defaultColor;
        this.x0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.y0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.z0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        c();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.W) {
            return;
        }
        this.W = i;
        if (this.l != null) {
            k();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.a0 = i;
    }

    public void setBoxCornerFamily(int i) {
        uq2 g = this.T.g();
        sx sxVar = this.T.e;
        g.a = n20.n(i);
        g.e = sxVar;
        sx sxVar2 = this.T.f;
        g.b = n20.n(i);
        g.f = sxVar2;
        sx sxVar3 = this.T.h;
        g.d = n20.n(i);
        g.h = sxVar3;
        sx sxVar4 = this.T.g;
        g.c = n20.n(i);
        g.g = sxVar4;
        this.T = g.a();
        c();
    }

    public void setBoxStrokeColor(int i) {
        if (this.u0 != i) {
            this.u0 = i;
            z();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.s0 = colorStateList.getDefaultColor();
            this.A0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.t0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.u0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.u0 != colorStateList.getDefaultColor()) {
            this.u0 = colorStateList.getDefaultColor();
        }
        z();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.v0 != colorStateList) {
            this.v0 = colorStateList;
            z();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.c0 = i;
        z();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.d0 = i;
        z();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.s != z) {
            xz0 xz0Var = this.r;
            if (z) {
                na naVar = new na(getContext(), null);
                this.w = naVar;
                naVar.setId(ai.workbuddy.mobile.R.id.textinput_counter);
                Typeface typeface = this.j0;
                if (typeface != null) {
                    this.w.setTypeface(typeface);
                }
                this.w.setMaxLines(1);
                xz0Var.a(this.w, 2);
                ((ViewGroup.MarginLayoutParams) this.w.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(ai.workbuddy.mobile.R.dimen.mtrl_textinput_counter_margin_start));
                q();
                if (this.w != null) {
                    EditText editText = this.l;
                    p(editText != null ? editText.getText() : null);
                }
            } else {
                xz0Var.g(this.w, 2);
                this.w = null;
            }
            this.s = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.t != i) {
            if (i > 0) {
                this.t = i;
            } else {
                this.t = -1;
            }
            if (!this.s || this.w == null) {
                return;
            }
            EditText editText = this.l;
            p(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.x != i) {
            this.x = i;
            q();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            q();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.y != i) {
            this.y = i;
            q();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.G != colorStateList) {
            this.G = colorStateList;
            q();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.I != colorStateList) {
            this.I = colorStateList;
            r();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            if (o() || (this.w != null && this.u)) {
                r();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.q0 = colorStateList;
        this.r0 = colorStateList;
        if (this.l != null) {
            w(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        m(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.j.n.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.j.n.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        jd0 jd0Var = this.j;
        CharSequence text = i != 0 ? jd0Var.getResources().getText(i) : null;
        CheckableImageButton checkableImageButton = jd0Var.n;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.j.n;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i) {
        jd0 jd0Var = this.j;
        Drawable v = i != 0 ? bq1.v(jd0Var.getContext(), i) : null;
        TextInputLayout textInputLayout = jd0Var.h;
        CheckableImageButton checkableImageButton = jd0Var.n;
        checkableImageButton.setImageDrawable(v);
        if (v != null) {
            wa2.b(textInputLayout, checkableImageButton, jd0Var.r, jd0Var.s);
            wa2.W(textInputLayout, checkableImageButton, jd0Var.r);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        jd0 jd0Var = this.j;
        TextInputLayout textInputLayout = jd0Var.h;
        CheckableImageButton checkableImageButton = jd0Var.n;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            wa2.b(textInputLayout, checkableImageButton, jd0Var.r, jd0Var.s);
            wa2.W(textInputLayout, checkableImageButton, jd0Var.r);
        }
    }

    public void setEndIconMinSize(int i) {
        jd0 jd0Var = this.j;
        if (i < 0) {
            jd0Var.getClass();
            ya.i("endIconSize cannot be less than 0");
        } else if (i != jd0Var.t) {
            jd0Var.t = i;
            CheckableImageButton checkableImageButton = jd0Var.n;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = jd0Var.j;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.j.g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        jd0 jd0Var = this.j;
        CheckableImageButton checkableImageButton = jd0Var.n;
        View.OnLongClickListener onLongClickListener = jd0Var.v;
        checkableImageButton.setOnClickListener(onClickListener);
        wa2.c0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        jd0 jd0Var = this.j;
        jd0Var.v = onLongClickListener;
        CheckableImageButton checkableImageButton = jd0Var.n;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        wa2.c0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        jd0 jd0Var = this.j;
        jd0Var.u = scaleType;
        jd0Var.n.setScaleType(scaleType);
        jd0Var.j.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        jd0 jd0Var = this.j;
        if (jd0Var.r != colorStateList) {
            jd0Var.r = colorStateList;
            wa2.b(jd0Var.h, jd0Var.n, colorStateList, jd0Var.s);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        jd0 jd0Var = this.j;
        if (jd0Var.s != mode) {
            jd0Var.s = mode;
            wa2.b(jd0Var.h, jd0Var.n, jd0Var.r, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.j.h(z);
    }

    public void setError(CharSequence charSequence) {
        xz0 xz0Var = this.r;
        if (!xz0Var.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            xz0Var.f();
            return;
        }
        xz0Var.c();
        xz0Var.p = charSequence;
        xz0Var.r.setText(charSequence);
        int i = xz0Var.n;
        if (i != 1) {
            xz0Var.o = 1;
        }
        xz0Var.i(i, xz0Var.o, xz0Var.h(xz0Var.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        xz0 xz0Var = this.r;
        xz0Var.t = i;
        na naVar = xz0Var.r;
        if (naVar != null) {
            naVar.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        xz0 xz0Var = this.r;
        xz0Var.s = charSequence;
        na naVar = xz0Var.r;
        if (naVar != null) {
            naVar.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        xz0 xz0Var = this.r;
        TextInputLayout textInputLayout = xz0Var.h;
        if (xz0Var.q == z) {
            return;
        }
        xz0Var.c();
        if (z) {
            na naVar = new na(xz0Var.g, null);
            xz0Var.r = naVar;
            naVar.setId(ai.workbuddy.mobile.R.id.textinput_error);
            xz0Var.r.setTextAlignment(5);
            Typeface typeface = xz0Var.B;
            if (typeface != null) {
                xz0Var.r.setTypeface(typeface);
            }
            int i = xz0Var.u;
            xz0Var.u = i;
            na naVar2 = xz0Var.r;
            if (naVar2 != null) {
                xz0Var.h.n(naVar2, i);
            }
            ColorStateList colorStateList = xz0Var.v;
            xz0Var.v = colorStateList;
            na naVar3 = xz0Var.r;
            if (naVar3 != null && colorStateList != null) {
                naVar3.setTextColor(colorStateList);
            }
            CharSequence charSequence = xz0Var.s;
            xz0Var.s = charSequence;
            na naVar4 = xz0Var.r;
            if (naVar4 != null) {
                naVar4.setContentDescription(charSequence);
            }
            int i2 = xz0Var.t;
            xz0Var.t = i2;
            na naVar5 = xz0Var.r;
            if (naVar5 != null) {
                naVar5.setAccessibilityLiveRegion(i2);
            }
            xz0Var.r.setVisibility(4);
            xz0Var.a(xz0Var.r, 0);
        } else {
            xz0Var.f();
            xz0Var.g(xz0Var.r, 0);
            xz0Var.r = null;
            textInputLayout.t();
            textInputLayout.z();
        }
        xz0Var.q = z;
    }

    public void setErrorIconDrawable(int i) {
        jd0 jd0Var = this.j;
        jd0Var.i(i != 0 ? bq1.v(jd0Var.getContext(), i) : null);
        wa2.W(jd0Var.h, jd0Var.j, jd0Var.k);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.j.i(drawable);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        jd0 jd0Var = this.j;
        CheckableImageButton checkableImageButton = jd0Var.j;
        View.OnLongClickListener onLongClickListener = jd0Var.m;
        checkableImageButton.setOnClickListener(onClickListener);
        wa2.c0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        jd0 jd0Var = this.j;
        jd0Var.m = onLongClickListener;
        CheckableImageButton checkableImageButton = jd0Var.j;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        wa2.c0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        jd0 jd0Var = this.j;
        if (jd0Var.k != colorStateList) {
            jd0Var.k = colorStateList;
            wa2.b(jd0Var.h, jd0Var.j, colorStateList, jd0Var.l);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        jd0 jd0Var = this.j;
        if (jd0Var.l != mode) {
            jd0Var.l = mode;
            wa2.b(jd0Var.h, jd0Var.j, jd0Var.k, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        xz0 xz0Var = this.r;
        xz0Var.u = i;
        na naVar = xz0Var.r;
        if (naVar != null) {
            xz0Var.h.n(naVar, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        xz0 xz0Var = this.r;
        xz0Var.v = colorStateList;
        na naVar = xz0Var.r;
        if (naVar == null || colorStateList == null) {
            return;
        }
        naVar.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.E0 != z) {
            this.E0 = z;
            w(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        xz0 xz0Var = this.r;
        if (isEmpty) {
            if (xz0Var.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!xz0Var.x) {
            setHelperTextEnabled(true);
        }
        xz0Var.c();
        xz0Var.w = charSequence;
        xz0Var.y.setText(charSequence);
        int i = xz0Var.n;
        if (i != 2) {
            xz0Var.o = 2;
        }
        xz0Var.i(i, xz0Var.o, xz0Var.h(xz0Var.y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        xz0 xz0Var = this.r;
        xz0Var.A = colorStateList;
        na naVar = xz0Var.y;
        if (naVar == null || colorStateList == null) {
            return;
        }
        naVar.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        xz0 xz0Var = this.r;
        TextInputLayout textInputLayout = xz0Var.h;
        if (xz0Var.x == z) {
            return;
        }
        xz0Var.c();
        if (z) {
            na naVar = new na(xz0Var.g, null);
            xz0Var.y = naVar;
            naVar.setId(ai.workbuddy.mobile.R.id.textinput_helper_text);
            xz0Var.y.setTextAlignment(5);
            Typeface typeface = xz0Var.B;
            if (typeface != null) {
                xz0Var.y.setTypeface(typeface);
            }
            xz0Var.y.setVisibility(4);
            xz0Var.y.setAccessibilityLiveRegion(1);
            int i = xz0Var.z;
            xz0Var.z = i;
            na naVar2 = xz0Var.y;
            if (naVar2 != null) {
                naVar2.setTextAppearance(i);
            }
            ColorStateList colorStateList = xz0Var.A;
            xz0Var.A = colorStateList;
            na naVar3 = xz0Var.y;
            if (naVar3 != null && colorStateList != null) {
                naVar3.setTextColor(colorStateList);
            }
            xz0Var.a(xz0Var.y, 1);
            xz0Var.y.setAccessibilityDelegate(new wz0(xz0Var));
        } else {
            xz0Var.c();
            int i2 = xz0Var.n;
            if (i2 == 2) {
                xz0Var.o = 0;
            }
            xz0Var.i(i2, xz0Var.o, xz0Var.h(xz0Var.y, ""));
            xz0Var.g(xz0Var.y, 1);
            xz0Var.y = null;
            textInputLayout.t();
            textInputLayout.z();
        }
        xz0Var.x = z;
    }

    public void setHelperTextTextAppearance(int i) {
        xz0 xz0Var = this.r;
        xz0Var.z = i;
        na naVar = xz0Var.y;
        if (naVar != null) {
            naVar.setTextAppearance(i);
        }
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.K) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.F0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.K) {
            this.K = z;
            if (z) {
                CharSequence hint = this.l.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.L)) {
                        setHint(hint);
                    }
                    this.l.setHint((CharSequence) null);
                }
                this.M = true;
            } else {
                this.M = false;
                if (!TextUtils.isEmpty(this.L) && TextUtils.isEmpty(this.l.getHint())) {
                    this.l.setHint(this.L);
                }
                setHintInternal(null);
            }
            if (this.l != null) {
                v();
            }
        }
    }

    public void setHintMaxLines(int i) {
        ps psVar = this.D0;
        if (i != psVar.p0) {
            psVar.p0 = i;
            psVar.l(false);
        }
        psVar.v(i);
        requestLayout();
    }

    public void setHintTextAppearance(int i) {
        ps psVar = this.D0;
        psVar.q(i);
        this.r0 = psVar.p;
        if (this.l != null) {
            w(false, false);
            v();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.r0 != colorStateList) {
            if (this.q0 == null) {
                this.D0.r(colorStateList);
            }
            this.r0 = colorStateList;
            if (this.l != null) {
                w(false, false);
            }
        }
    }

    public void setLengthCounter(h23 h23Var) {
        this.v = h23Var;
    }

    public void setMaxEms(int i) {
        this.o = i;
        EditText editText = this.l;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.q = i;
        EditText editText = this.l;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.n = i;
        EditText editText = this.l;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.p = i;
        EditText editText = this.l;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        jd0 jd0Var = this.j;
        jd0Var.n.setContentDescription(i != 0 ? jd0Var.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.j.n.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        jd0 jd0Var = this.j;
        jd0Var.n.setImageDrawable(i != 0 ? bq1.v(jd0Var.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.j.n.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        jd0 jd0Var = this.j;
        if (z && jd0Var.p != 1) {
            jd0Var.g(1);
        } else if (z) {
            jd0Var.getClass();
        } else {
            jd0Var.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        jd0 jd0Var = this.j;
        jd0Var.r = colorStateList;
        wa2.b(jd0Var.h, jd0Var.n, colorStateList, jd0Var.s);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        jd0 jd0Var = this.j;
        jd0Var.s = mode;
        wa2.b(jd0Var.h, jd0Var.n, jd0Var.r, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.B == null) {
            na naVar = new na(getContext(), null);
            this.B = naVar;
            naVar.setId(ai.workbuddy.mobile.R.id.textinput_placeholder);
            this.B.setImportantForAccessibility(1);
            this.B.setAccessibilityLiveRegion(1);
            eh0 f = f();
            this.E = f;
            f.i = 67L;
            this.F = f();
            setPlaceholderTextAppearance(this.D);
            setPlaceholderTextColor(this.C);
            tc3.p(this.B, new ba0(6));
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.A) {
                setPlaceholderTextEnabled(true);
            }
            this.z = charSequence;
        }
        EditText editText = this.l;
        x(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.D = i;
        na naVar = this.B;
        if (naVar != null) {
            naVar.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            na naVar = this.B;
            if (naVar == null || colorStateList == null) {
                return;
            }
            naVar.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        ex2 ex2Var = this.i;
        ex2Var.getClass();
        ex2Var.j = TextUtils.isEmpty(charSequence) ? null : charSequence;
        ex2Var.i.setText(charSequence);
        ex2Var.e();
    }

    public void setPrefixTextAppearance(int i) {
        this.i.i.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.i.i.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(vq2 vq2Var) {
        zk1 zk1Var = this.N;
        if (zk1Var == null || zk1Var.i.a == vq2Var) {
            return;
        }
        this.T = vq2Var;
        c();
    }

    public void setStartIconCheckable(boolean z) {
        this.i.k.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.i.k;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? bq1.v(getContext(), i) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.i.b(drawable);
    }

    public void setStartIconMinSize(int i) {
        ex2 ex2Var = this.i;
        if (i < 0) {
            ex2Var.getClass();
            ya.i("startIconSize cannot be less than 0");
        } else if (i != ex2Var.n) {
            ex2Var.n = i;
            CheckableImageButton checkableImageButton = ex2Var.k;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        ex2 ex2Var = this.i;
        CheckableImageButton checkableImageButton = ex2Var.k;
        View.OnLongClickListener onLongClickListener = ex2Var.p;
        checkableImageButton.setOnClickListener(onClickListener);
        wa2.c0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ex2 ex2Var = this.i;
        ex2Var.p = onLongClickListener;
        CheckableImageButton checkableImageButton = ex2Var.k;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        wa2.c0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        ex2 ex2Var = this.i;
        ex2Var.o = scaleType;
        ex2Var.k.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        ex2 ex2Var = this.i;
        if (ex2Var.l != colorStateList) {
            ex2Var.l = colorStateList;
            wa2.b(ex2Var.h, ex2Var.k, colorStateList, ex2Var.m);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        ex2 ex2Var = this.i;
        if (ex2Var.m != mode) {
            ex2Var.m = mode;
            wa2.b(ex2Var.h, ex2Var.k, ex2Var.l, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.i.c(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        jd0 jd0Var = this.j;
        jd0Var.getClass();
        jd0Var.w = TextUtils.isEmpty(charSequence) ? null : charSequence;
        jd0Var.x.setText(charSequence);
        jd0Var.n();
    }

    public void setSuffixTextAppearance(int i) {
        this.j.x.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.j.x.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(g23 g23Var) {
        EditText editText = this.l;
        if (editText != null) {
            tc3.p(editText, g23Var);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.j0) {
            this.j0 = typeface;
            ps psVar = this.D0;
            boolean t = psVar.t(typeface);
            boolean z = psVar.z(typeface);
            if (t || z) {
                psVar.l(false);
            }
            xz0 xz0Var = this.r;
            if (typeface != xz0Var.B) {
                xz0Var.B = typeface;
                na naVar = xz0Var.r;
                if (naVar != null) {
                    naVar.setTypeface(typeface);
                }
                na naVar2 = xz0Var.y;
                if (naVar2 != null) {
                    naVar2.setTypeface(typeface);
                }
            }
            na naVar3 = this.w;
            if (naVar3 != null) {
                naVar3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        Drawable background;
        na naVar;
        EditText editText = this.l;
        if (editText == null || this.W != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = s90.a;
        Drawable mutate = background.mutate();
        if (o()) {
            mutate.setColorFilter(d9.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.u && (naVar = this.w) != null) {
            mutate.setColorFilter(d9.c(naVar.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            mutate.clearColorFilter();
            this.l.refreshDrawableState();
        }
    }

    public final void u() {
        EditText editText = this.l;
        if (editText == null || this.N == null) {
            return;
        }
        if ((this.Q || editText.getBackground() == null) && this.W != 0) {
            this.l.setBackground(getEditTextBoxBackground());
            this.Q = true;
        }
    }

    public final void v() {
        if (this.W != 1) {
            FrameLayout frameLayout = this.h;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int e = e();
            if (e != layoutParams.topMargin) {
                layoutParams.topMargin = e;
                frameLayout.requestLayout();
            }
        }
    }

    public final void w(boolean z, boolean z2) {
        ColorStateList colorStateList;
        na naVar;
        boolean isEnabled = isEnabled();
        EditText editText = this.l;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.l;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.q0;
        ps psVar = this.D0;
        if (colorStateList2 != null) {
            psVar.n(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.q0;
            int i = this.A0;
            if (colorStateList3 != null) {
                i = colorStateList3.getColorForState(new int[]{-16842910}, i);
            }
            psVar.n(ColorStateList.valueOf(i));
        } else if (o()) {
            na naVar2 = this.r.r;
            psVar.n(naVar2 != null ? naVar2.getTextColors() : null);
        } else if (this.u && (naVar = this.w) != null) {
            psVar.n(naVar.getTextColors());
        } else if (z4 && (colorStateList = this.r0) != null) {
            psVar.r(colorStateList);
        }
        jd0 jd0Var = this.j;
        ex2 ex2Var = this.i;
        if (z3 || !this.E0 || (isEnabled() && z4)) {
            if (z2 || this.C0) {
                ValueAnimator valueAnimator = this.G0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.G0.cancel();
                }
                if (z && this.F0) {
                    b(1.0f);
                } else {
                    psVar.A(1.0f);
                }
                this.C0 = false;
                if (g()) {
                    l();
                }
                EditText editText3 = this.l;
                x(editText3 != null ? editText3.getText() : null);
                ex2Var.q = false;
                ex2Var.e();
                jd0Var.y = false;
                jd0Var.n();
                return;
            }
            return;
        }
        if (z2 || !this.C0) {
            ValueAnimator valueAnimator2 = this.G0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.G0.cancel();
            }
            if (z && this.F0) {
                b(0.0f);
            } else {
                psVar.A(0.0f);
            }
            if (g() && !((mz) this.N).O.r.isEmpty() && g()) {
                ((mz) this.N).u(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.C0 = true;
            na naVar3 = this.B;
            if (naVar3 != null && this.A) {
                naVar3.setText((CharSequence) null);
                p53.a(this.h, this.F);
                this.B.setVisibility(4);
            }
            ex2Var.q = true;
            ex2Var.e();
            jd0Var.y = true;
            jd0Var.n();
        }
    }

    public final void x(Editable editable) {
        ((w82) this.v).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.h;
        if (length != 0 || this.C0) {
            na naVar = this.B;
            if (naVar == null || !this.A) {
                return;
            }
            naVar.setText((CharSequence) null);
            p53.a(frameLayout, this.F);
            this.B.setVisibility(4);
            return;
        }
        if (this.B == null || !this.A || TextUtils.isEmpty(this.z)) {
            return;
        }
        this.B.setText(this.z);
        p53.a(frameLayout, this.E);
        this.B.setVisibility(0);
        this.B.bringToFront();
    }

    public final void y(boolean z, boolean z2) {
        int defaultColor = this.v0.getDefaultColor();
        int colorForState = this.v0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.v0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.e0 = colorForState2;
        } else if (z2) {
            this.e0 = colorForState;
        } else {
            this.e0 = defaultColor;
        }
    }

    public final void z() {
        na naVar;
        EditText editText;
        EditText editText2;
        if (this.N == null || this.W == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.l) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.l) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.e0 = this.A0;
        } else if (o()) {
            if (this.v0 != null) {
                y(z2, z);
            } else {
                this.e0 = getErrorCurrentTextColors();
            }
        } else if (!this.u || (naVar = this.w) == null) {
            if (z2) {
                this.e0 = this.u0;
            } else if (z) {
                this.e0 = this.t0;
            } else {
                this.e0 = this.s0;
            }
        } else if (this.v0 != null) {
            y(z2, z);
        } else {
            this.e0 = naVar.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            r();
        }
        jd0 jd0Var = this.j;
        TextInputLayout textInputLayout = jd0Var.h;
        CheckableImageButton checkableImageButton = jd0Var.n;
        TextInputLayout textInputLayout2 = jd0Var.h;
        jd0Var.l();
        wa2.W(textInputLayout2, jd0Var.j, jd0Var.k);
        wa2.W(textInputLayout2, checkableImageButton, jd0Var.r);
        if (jd0Var.b() instanceof xa0) {
            if (!textInputLayout.o() || checkableImageButton.getDrawable() == null) {
                wa2.b(textInputLayout, checkableImageButton, jd0Var.r, jd0Var.s);
            } else {
                Drawable mutate = checkableImageButton.getDrawable().mutate();
                mutate.setTint(textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(mutate);
            }
        }
        ex2 ex2Var = this.i;
        wa2.W(ex2Var.h, ex2Var.k, ex2Var.l);
        if (this.W == 2) {
            int i = this.b0;
            if (z2 && isEnabled()) {
                this.b0 = this.d0;
            } else {
                this.b0 = this.c0;
            }
            if (this.b0 != i && g() && !this.C0) {
                if (g()) {
                    ((mz) this.N).u(0.0f, 0.0f, 0.0f, 0.0f);
                }
                l();
            }
        }
        if (this.W == 1) {
            if (!isEnabled()) {
                this.f0 = this.x0;
            } else if (z && !z2) {
                this.f0 = this.z0;
            } else if (z2) {
                this.f0 = this.y0;
            } else {
                this.f0 = this.w0;
            }
        }
        c();
    }
}
